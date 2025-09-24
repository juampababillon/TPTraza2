package Entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder


public class ArticuloManufacturado extends Articulo{
    private String descripcion;
    private Integer tiempoEstimadoMinutos;
    private String preparacion;
    private UnidadMedida unidadMedida;

    @Builder.Default
    private Set<ArticuloManufacturadoDetalle> articuloManufacturadoDetalle = new HashSet<>();
}
