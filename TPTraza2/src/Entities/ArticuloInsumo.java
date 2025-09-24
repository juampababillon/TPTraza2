package Entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Setter
@Getter
@ToString


public class ArticuloInsumo extends Articulo {
    private Double precioCompra;
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer stockMaximo;
    private Boolean esParaElaborar;
    private UnidadMedida unidadMedida;
    // no se porque el profe esto no lo pone y yo que me estoy ayudando con la ia, me dice que is lo ponga. No termino de entender para que sirve eso si a veces va y a veces no
}

