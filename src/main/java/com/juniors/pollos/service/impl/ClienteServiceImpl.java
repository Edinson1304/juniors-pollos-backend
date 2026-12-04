package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.ClienteRequestDTO;
import com.juniors.pollos.dto.response.ClienteResponseDTO;
import com.juniors.pollos.entity.Cliente;
import com.juniors.pollos.entity.enums.ProveedorAuth;
import com.juniors.pollos.repository.ClienteRepository;
import com.juniors.pollos.service.ClienteService;
import com.juniors.pollos.util.ImageUploadUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepo;
    private final ImageUploadUtil imageUploadUtil;

    @Override
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public ClienteResponseDTO obtenerPorId(Integer id) {
        Cliente cli = clienteRepo.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return mapToResponse(cli);
    }

    @Override
    public ClienteResponseDTO crear(ClienteRequestDTO request, MultipartFile imagen) {
        String urlImagen = imageUploadUtil.guardarImagen(imagen, "clientes");

        Cliente nuevo = Cliente.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .telefono(request.getTelefono())
                .gmail(request.getGmail())
                .direccion(request.getDireccion())
                .password(request.getPassword())
                .proveedorAuth(request.getProveedorAuth() != null ? request.getProveedorAuth() : ProveedorAuth.LOCAL)
                .googleId(request.getGoogleId())
                .imagenUrl(urlImagen)
                .build();

        return mapToResponse(clienteRepo.save(nuevo));
    }

    @Override
    public ClienteResponseDTO actualizar(Integer id, ClienteRequestDTO request, MultipartFile imagen) {
        Cliente existente = clienteRepo.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        existente.setNombres(request.getNombres());
        existente.setApellidos(request.getApellidos());
        existente.setTelefono(request.getTelefono());
        existente.setGmail(request.getGmail());
        existente.setDireccion(request.getDireccion());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            existente.setPassword(request.getPassword());
        }
        if (imagen != null && !imagen.isEmpty()) {
            existente.setImagenUrl(imageUploadUtil.guardarImagen(imagen, "clientes"));
        }

        return mapToResponse(clienteRepo.save(existente));
    }

    @Override
    public void eliminar(Integer id) {
        clienteRepo.deleteById(id);
    }

    private ClienteResponseDTO mapToResponse(Cliente c) {
        return ClienteResponseDTO.builder()
                .idCliente(c.getIdCliente())
                .nombres(c.getNombres())
                .apellidos(c.getApellidos())
                .telefono(c.getTelefono())
                .gmail(c.getGmail())
                .direccion(c.getDireccion())
                .proveedorAuth(c.getProveedorAuth())
                .imagenUrl(c.getImagenUrl())
                .build();
    }
}