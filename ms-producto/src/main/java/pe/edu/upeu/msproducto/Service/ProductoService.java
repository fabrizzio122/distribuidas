package pe.edu.upeu.msproducto.Service;

import pe.edu.upeu.msproducto.Entity.Producto;
<<<<<<< HEAD
import pe.edu.upeu.msproducto.dto.ProductoDto;
=======
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();

<<<<<<< HEAD
    ProductoDto buscarPorId(Integer id);
=======
    Optional<Producto> buscarPorId(Integer id);
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7

    Producto guardar(Producto producto);

    Producto actualizar(Producto producto);

    void borrarPorId(Integer id);
}
