package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.ReclamoRequest;
import com.juniors.pollos.dto.response.ReclamoResponse;
import com.juniors.pollos.entity.LibroReclamaciones;
import com.juniors.pollos.entity.LibroReclamaciones.*;
import com.juniors.pollos.entity.Sede;
import com.juniors.pollos.exception.BusinessException;
import com.juniors.pollos.exception.ResourceNotFoundException;
import com.juniors.pollos.repository.LibroReclamacionesRepository;
import com.juniors.pollos.repository.SedeRepository;
import com.juniors.pollos.service.LibroReclamacionesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LibroReclamacionesServiceImpl implements LibroReclamacionesService {

    private final LibroReclamacionesRepository reclamoRepo;
    private final SedeRepository sedeRepo;

    @Override
    @Transactional
    public ReclamoResponse registrarReclamo(ReclamoRequest req) {
        if (req.getIdSede() == null) {
            throw new BusinessException("Debes seleccionar la sede donde ocurrió el incidente.");
        }
        if (req.getNombresApellidos() == null || req.getNombresApellidos().trim().isEmpty()) {
            throw new BusinessException("El nombre completo es obligatorio.");
        }
        if (req.getDetalle() == null || req.getDetalle().trim().isEmpty()) {
            throw new BusinessException("Debes describir el detalle de tu reclamo o queja.");
        }

        Sede sede = sedeRepo.findById(req.getIdSede())
                .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con ID: " + req.getIdSede()));

        int siguienteNumero = reclamoRepo.findTopByOrderByIdReclamoDesc()
                .map(ultimo -> ultimo.getIdReclamo() + 1)
                .orElse(1);
        String codigoGenerado = String.format("LR-%d-%04d", Year.now().getValue(), siguienteNumero);

        LibroReclamaciones nuevo = LibroReclamaciones.builder()
                .codigoReclamo(codigoGenerado)
                .sede(sede)
                .nombresApellidos(req.getNombresApellidos().trim())
                .tipoDocumento(TipoDocumento.valueOf(req.getTipoDocumento().trim().toUpperCase()))
                .numeroDocumento(req.getNumeroDocumento().trim())
                .telefono(req.getTelefono().trim())
                .correo(req.getCorreo().trim())
                .domicilio(req.getDomicilio().trim())
                .tipoBien(TipoBien.valueOf(req.getTipoBien().trim().toUpperCase()))
                .montoReclamado(req.getMontoReclamado())
                .descripcionBien(req.getDescripcionBien().trim())
                .tipoRegistro(TipoRegistro.valueOf(req.getTipoRegistro().trim().toUpperCase()))
                .detalle(req.getDetalle().trim())
                .pedidoConsumidor(req.getPedidoConsumidor().trim())
                .build();

        return mapToResponse(reclamoRepo.save(nuevo));
    }

    @Override
    @Transactional(readOnly = true)
    public ReclamoResponse buscarPorCodigo(String codigoReclamo) {
        LibroReclamaciones reclamo = reclamoRepo.findByCodigoReclamo(codigoReclamo.trim().toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("No existe un reclamo con código: " + codigoReclamo));
        return mapToResponse(reclamo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReclamoResponse> listarTodos() {
        return reclamoRepo.findAllByOrderByFechaRegistroDesc().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public ReclamoResponse responderReclamo(Integer idReclamo, String respuesta) {
        if (respuesta == null || respuesta.trim().isEmpty()) {
            throw new BusinessException("La respuesta de la empresa no puede estar vacía.");
        }
        LibroReclamaciones reclamo = reclamoRepo.findById(idReclamo)
                .orElseThrow(() -> new ResourceNotFoundException("Reclamo no encontrado con ID: " + idReclamo));

        reclamo.setRespuestaEmpresa(respuesta.trim());
        reclamo.setEstado(EstadoReclamo.ATENDIDO);
        reclamo.setFechaRespuesta(LocalDateTime.now());

        return mapToResponse(reclamoRepo.save(reclamo));
    }

    private ReclamoResponse mapToResponse(LibroReclamaciones r) {
        return ReclamoResponse.builder()
                .idReclamo(r.getIdReclamo())
                .codigoReclamo(r.getCodigoReclamo())
                .idSede(r.getSede().getIdSede())
                .nombreSede(r.getSede().getNombre())
                .nombresApellidos(r.getNombresApellidos())
                .tipoDocumento(r.getTipoDocumento().name())
                .numeroDocumento(r.getNumeroDocumento())
                .telefono(r.getTelefono())
                .correo(r.getCorreo())
                .domicilio(r.getDomicilio())
                .tipoBien(r.getTipoBien().name())
                .montoReclamado(r.getMontoReclamado())
                .descripcionBien(r.getDescripcionBien())
                .tipoRegistro(r.getTipoRegistro().name())
                .detalle(r.getDetalle())
                .pedidoConsumidor(r.getPedidoConsumidor())
                .estado(r.getEstado().name())
                .respuestaEmpresa(r.getRespuestaEmpresa())
                .fechaRegistro(r.getFechaRegistro())
                .fechaRespuesta(r.getFechaRespuesta())
                .build();
    }
}