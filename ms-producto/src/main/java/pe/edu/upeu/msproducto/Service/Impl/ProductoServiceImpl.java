package pe.edu.upeu.msproducto.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upeu.msproducto.Entity.Producto;
import pe.edu.upeu.msproducto.Respository.ProductoRepository;
import pe.edu.upeu.msproducto.Service.ProductoService;
<<<<<<< HEAD
import pe.edu.upeu.msproducto.dto.CatagoriaDto;
import pe.edu.upeu.msproducto.dto.ProductoDto;
import pe.edu.upeu.msproducto.feign.CatalogoFeign;
=======
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {
    @Autowired
    private ProductoRepository productoRepository;
<<<<<<< HEAD
    @Autowired
    private CatalogoFeign catalogoFeign;
=======
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
<<<<<<< HEAD
    public ProductoDto buscarPorId(Integer id) {
        Producto producto = productoRepository.findById(id).get();
        CatagoriaDto catagoriaDto = catalogoFeign.buscarPorId(producto.getIdCategoria());
        ProductoDto productoDto = new ProductoDto();
        productoDto.setId(producto.getId());
        productoDto.setNombre(producto.getNombre());
        productoDto.setDescripcion(producto.getDescripcion());
        productoDto.setCatagoria(catagoriaDto);
        return productoDto;
=======
    public Optional<Producto> buscarPorId(Integer id) {
        return productoRepository.findById(id);
>>>>>>> 80ad551192e8dc673bb0fa29332ada36758575f7
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public void borrarPorId(Integer id) {
        productoRepository.deleteById(id);
    }
}
