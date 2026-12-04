package com.juniors.pollos.service;

import com.juniors.pollos.dto.response.ParametroResponse;

public interface ParametroService {
    ParametroResponse obtenerPorClave(String clave);
}