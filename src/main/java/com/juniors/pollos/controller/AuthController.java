package com.juniors.pollos.controller;

import com.juniors.pollos.entity.Cliente;
import com.juniors.pollos.entity.Empleado;
import com.juniors.pollos.entity.enums.ProveedorAuth;
import com.juniors.pollos.repository.ClienteRepository;
import com.juniors.pollos.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;

    private static final Pattern EMAIL_REGEX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PASS_REGEX = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{6,}$");

    @PostMapping("/registro")
    public ResponseEntity<?> registrarCliente(@RequestBody Map<String, String> payload) {
        String gmail = payload.get("gmail") != null ? payload.get("gmail").trim().toLowerCase() : "";
        String password = payload.get("password") != null ? payload.get("password") : "";
        String nombres = payload.get("nombres") != null ? payload.get("nombres").trim() : "";
        String apellidos = payload.get("apellidos") != null ? payload.get("apellidos").trim() : "";
        String telefono = payload.get("telefono") != null ? payload.get("telefono").trim() : "";
        String direccion = payload.get("direccion") != null ? payload.get("direccion").trim() : "";

        if (nombres.length() < 2 || apellidos.length() < 2) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ingresa tus nombres y apellidos reales (mínimo 2 letras)."));
        }
        if (!EMAIL_REGEX.matcher(gmail).matches()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ingresa un correo electrónico válido."));
        }
        if (!telefono.isEmpty() && !telefono.matches("^9\\d{8}$")) {
            return ResponseEntity.badRequest().body(Map.of("error", "El celular debe tener 9 dígitos y empezar con 9."));
        }
        if (!PASS_REGEX.matcher(password).matches()) {
            return ResponseEntity.badRequest().body(Map.of("error", "La contraseña debe tener al menos 6 caracteres, incluyendo letras y números."));
        }

        // Verificar que no exista ni en clientes ni en empleados
        if (clienteRepository.existsByGmail(gmail) || empleadoRepository.findByCorreo(gmail).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Este correo ya está registrado. Inicia sesión o recupera tu contraseña."));
        }

        Cliente nuevo = Cliente.builder()
                .nombres(nombres)
                .apellidos(apellidos)
                .gmail(gmail)
                .telefono(telefono.isEmpty() ? null : telefono)
                .direccion(direccion.isEmpty() ? null : direccion)
                .password(password)
                .proveedorAuth(ProveedorAuth.LOCAL)
                .build();

        Cliente guardado = clienteRepository.save(nuevo);
        return ResponseEntity.ok(construirRespuestaCliente(guardado));
    }

    @PostMapping("/login")
    @Transactional(readOnly = true)
    public ResponseEntity<?> iniciarSesion(@RequestBody Map<String, String> payload) {
        String correo = payload.get("correo");
        String password = payload.get("password");

        if (correo == null || correo.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ingresa tu correo y contraseña."));
        }

        String correoLimpio = correo.trim().toLowerCase();

        // 1. Verificar si es Empleado
        Optional<Empleado> empOpt = empleadoRepository.findByCorreo(correoLimpio);
        if (empOpt.isPresent()) {
            Empleado emp = empOpt.get();
            if (Boolean.FALSE.equals(emp.getActivo())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "Tu cuenta de colaborador está inactiva."));
            }
            if (!password.equals(emp.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Contraseña incorrecta."));
            }

            Map<String, Object> resp = new HashMap<>();
            resp.put("tipo", "EMPLEADO");
            resp.put("token", "dev-jwt-emp-" + emp.getIdEmpleado());
            resp.put("idEmpleado", emp.getIdEmpleado());
            resp.put("nombres", emp.getNombres());
            resp.put("apellidos", emp.getApellidos());
            resp.put("correo", emp.getCorreo());
            resp.put("rol", emp.getRol().getNombreRol());
            resp.put("idSede", emp.getSede().getIdSede());
            resp.put("imagenUrl", emp.getImagenUrl());
            return ResponseEntity.ok(resp);
        }

        // 2. Verificar si es Cliente
        Optional<Cliente> cliOpt = clienteRepository.findByGmail(correoLimpio);
        if (cliOpt.isPresent()) {
            Cliente cli = cliOpt.get();
            if (cli.getPassword() == null || !password.equals(cli.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Contraseña incorrecta."));
            }
            return ResponseEntity.ok(construirRespuestaCliente(cli));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "No encontramos ninguna cuenta registrada con ese correo."));
    }

    // Paso 1 de recuperación: comprobar si el correo existe
    @PostMapping("/verificar-correo")
    public ResponseEntity<?> verificarCorreo(@RequestBody Map<String, String> payload) {
        String correo = payload.get("correo") != null ? payload.get("correo").trim().toLowerCase() : "";
        if (!EMAIL_REGEX.matcher(correo).matches()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ingresa un correo válido."));
        }
        Optional<Cliente> cliOpt = clienteRepository.findByGmail(correo);
        if (cliOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No existe ninguna cuenta de cliente con ese correo."));
        }
        return ResponseEntity.ok(Map.of(
                "mensaje", "Correo verificado. Ingresa tu nueva contraseña.",
                "nombres", cliOpt.get().getNombres()
        ));
    }

    // Paso 2 de recuperación: actualizar contraseña
    @PostMapping("/recuperar-password")
    public ResponseEntity<?> recuperarPassword(@RequestBody Map<String, String> payload) {
        String correo = payload.get("correo") != null ? payload.get("correo").trim().toLowerCase() : "";
        String nuevaPassword = payload.get("nuevaPassword") != null ? payload.get("nuevaPassword") : "";

        if (!PASS_REGEX.matcher(nuevaPassword).matches()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "La nueva contraseña debe tener mínimo 6 caracteres, con letras y números."));
        }

        Optional<Cliente> cliOpt = clienteRepository.findByGmail(correo);
        if (cliOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No encontramos una cuenta asociada a ese correo."));
        }

        Cliente cli = cliOpt.get();
        cli.setPassword(nuevaPassword);
        clienteRepository.save(cli);

        return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada correctamente. Ya puedes iniciar sesión."));
    }

    private Map<String, Object> construirRespuestaCliente(Cliente cli) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("tipo", "CLIENTE");
        resp.put("token", "dev-jwt-cli-" + cli.getIdCliente());
        resp.put("idCliente", cli.getIdCliente());
        resp.put("nombres", cli.getNombres());
        resp.put("apellidos", cli.getApellidos());
        resp.put("gmail", cli.getGmail());
        resp.put("telefono", cli.getTelefono());
        resp.put("direccion", cli.getDireccion());
        resp.put("imagenUrl", cli.getImagenUrl());
        return resp;
    }
}