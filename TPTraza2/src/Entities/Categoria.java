package Entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@Builder

public class Categoria {

    @EqualsAndHashCode.Include
    private Long id;
    private String denominacion;
    private Boolean esInsumo;
}
