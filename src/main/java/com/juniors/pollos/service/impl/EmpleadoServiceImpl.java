package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.EmpleadoRequestDTO;
import com.juniors.pollos.dto.response.EmpleadoResponseDTO;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.repository.*;
import com.juniors.pollos.service.EmpleadoService;
import com.juniors.pollos.util.ImageUploadUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepo;
    private final RolRepository rolRepo;
    private final SedeRepository sedeRepo;
    private final ImageUploadUtil imageUploadUtil;

    @Override
    public List<EmpleadoResponseDTO> listarTodos() {
        return empleadoRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public EmpleadoResponseDTO obtenerPorId(Integer id) {
        Empleado emp = empleadoRepo.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        return mapToResponse(emp);
    }

    @Override
    public EmpleadoResponseDTO crear(EmpleadoRequestDTO request, MultipartFile imagen) {
        Rol rol = rolRepo.findById(request.getIdRol()).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        Sede sede = sedeRepo.findById(request.getIdSede()).orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new RuntimeException("La contraseña es obligatoria al registrar un empleado");
        }

        String urlImagen = imageUploadUtil.guardarImagen(imagen, "empleados");

        Empleado nuevo = Empleado.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .dni(request.getDni())
                .correo(request.getCorreo())
                .password(request.getPassword())
                .activo(request.getActivo() != null ? request.getActivo() : true)
                .imagenUrl(urlImagen)
                .rol(rol)
                .sede(sede)
                .build();

        return mapToResponse(empleadoRepo.save(nuevo));
    }

    @Override
    public EmpleadoResponseDTO actualizar(Integer id, EmpleadoRequestDTO request, MultipartFile imagen) {
        Empleado existente = empleadoRepo.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        Rol rol = rolRepo.findById(request.getIdRol()).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        Sede sede = sedeRepo.findById(request.getIdSede()).orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        existente.setNombres(request.getNombres());
        existente.setApellidos(request.getApellidos());
        existente.setDni(request.getDni());
        existente.setCorreo(request.getCorreo());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            existente.setPassword(request.getPassword());
        }
        if (request.getActivo() != null) existente.setActivo(request.getActivo());
        existente.setRol(rol);
        existente.setSede(sede);

        if (imagen != null && !imagen.isEmpty()) {
            existente.setImagenUrl(imageUploadUtil.guardarImagen(imagen, "empleados"));
        }

        return mapToResponse(empleadoRepo.save(existente));
    }

    @Override
    public void eliminarLogico(Integer id) {
        Empleado existente = empleadoRepo.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        existente.setActivo(false);
        empleadoRepo.save(existente);
    }

    private EmpleadoResponseDTO mapToResponse(Empleado e) {
        return EmpleadoResponseDTO.builder()
                .idEmpleado(e.getIdEmpleado())
                .nombres(e.getNombres())
                .apellidos(e.getApellidos())
                .dni(e.getDni())
                .correo(e.getCorreo())
                .activo(e.getActivo())
                .imagenUrl(e.getImagenUrl())
                .idRol(e.getRol().getIdRol())
                .nombreRol(e.getRol().getNombreRol())
                .idSede(e.getSede().getIdSede())
                .nombreSede(e.getSede().getNombre())
                .build();
    }
}