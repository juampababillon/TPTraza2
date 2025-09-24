package Entities;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Set;
import java.util.HashSet;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@SuperBuilder

public abstract class Articulo {
    @EqualsAndHashCode.Include
    protected Long id;
    protected String denominacion;
    protected Double precioVenta;
    protected Categoria categoria;
    protected Set<Imagen> imagenes = new HashSet<>();

    public Articulo(long id, String denominacion, Double precioVenta, Categoria categoria){
        this.id = id;
        this.denominacion = denominacion;
        this.categoria = categoria;
        this.precioVenta = precioVenta;
        this.imagenes = new HashSet<>();
    }

    public void agregarImagen(Imagen imagen){
        this.imagenes.add(imagen);
    }

    public void eliminarImagen(Imagen imagen){
        this.imagenes.remove(imagen);
    }
}
