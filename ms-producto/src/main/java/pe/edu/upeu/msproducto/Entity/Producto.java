package pe.edu.upeu.msproducto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String descripcion;
<<<<<<< HEAD
    private Integer idCategoria;
=======
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7
}
