package com.evrisoftware.comida.core.Producto;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public List<Producto> findByLocal(Long localId) {
        return productoRepository.findByLocalId(localId);
    }

    public Producto findById(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto not found"));
    }

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto update(Long id, Producto productoDetails) {
        Producto producto = findById(id);
        producto.setName(productoDetails.getName());
        producto.setDescription(productoDetails.getDescription());
        producto.setPrice(productoDetails.getPrice());
        producto.setLocal(productoDetails.getLocal());
        return productoRepository.save(producto);
    }

    public void delete(Long id) {
        productoRepository.deleteById(id);
    }
}
