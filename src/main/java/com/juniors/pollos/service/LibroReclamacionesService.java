package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.ReclamoRequest;
import com.juniors.pollos.dto.response.ReclamoResponse;
import java.util.List;

public interface LibroReclamacionesService {
    ReclamoResponse registrarReclamo(ReclamoRequest request);
    ReclamoResponse buscarPorCodigo(String codigoReclamo);
    List<ReclamoResponse> listarTodos();
    ReclamoResponse responderReclamo(Integer idReclamo, String respuesta);
}