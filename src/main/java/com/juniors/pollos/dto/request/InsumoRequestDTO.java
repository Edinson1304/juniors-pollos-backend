package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InsumoRequestDTO {
    @NotBlank(message = "El nombre del insumo es obligatorio")
    private String nombre;
    @NotBlank(message = "La unidad de medida es obligatoria (Kg, Unidades, Litros)")
    private String unidadMedida;
}