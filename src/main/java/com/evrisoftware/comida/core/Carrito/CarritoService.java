package com.evrisoftware.comida.core.Carrito;

import com.evrisoftware.comida.core.Producto.Producto;
import com.evrisoftware.comida.core.Producto.ProductoRepository;
import com.evrisoftware.comida.core.Security.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public Carrito findByUser(User user) {
        return carritoRepository.findByUserId(user.getId())
                .orElseGet(() -> carritoRepository.save(Carrito.builder().user(user).items(new ArrayList<>()).build()));
    }

    @Transactional
    public Carrito addItem(User user, Long productoId, Integer quantity) {
        Carrito carrito = findByUser(user);
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto not found"));

        Optional<CarritoItem> existingItem = carrito.getItems().stream()
                .filter(item -> item.getProducto().getId().equals(productoId))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
        } else {
            CarritoItem newItem = CarritoItem.builder()
                    .carrito(carrito)
                    .producto(producto)
                    .quantity(quantity)
                    .build();
            carrito.getItems().add(newItem);
        }

        return carritoRepository.save(carrito);
    }

    @Transactional
    public Carrito removeItem(User user, Long productoId) {
        Carrito carrito = findByUser(user);
        carrito.getItems().removeIf(item -> item.getProducto().getId().equals(productoId));
        return carritoRepository.save(carrito);
    }

    @Transactional
    public void clearCarrito(User user) {
        Carrito carrito = findByUser(user);
        carrito.getItems().clear();
        carritoRepository.save(carrito);
    }
}
