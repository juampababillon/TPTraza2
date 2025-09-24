package Entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class ArticuloManufacturadoDetalle {
    @EqualsAndHashCode.Include
    private Long id;
    private Integer cantidad;
    private ArticuloInsumo articuloInsumo;
}
