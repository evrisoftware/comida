package com.evrisoftware.comida.core.Carrito;

import com.evrisoftware.comida.core.Security.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;

    @GetMapping
    public ResponseEntity<Carrito> getCarrito(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(carritoService.findByUser(user));
    }

    @PostMapping("/add")
    public ResponseEntity<Carrito> addItem(@AuthenticationPrincipal User user, @RequestBody AddItemRequest request) {
        return ResponseEntity.ok(carritoService.addItem(user, request.productoId(), request.quantity()));
    }

    @DeleteMapping("/remove/{productoId}")
    public ResponseEntity<Carrito> removeItem(@AuthenticationPrincipal User user, @PathVariable Long productoId) {
        return ResponseEntity.ok(carritoService.removeItem(user, productoId));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCarrito(@AuthenticationPrincipal User user) {
        carritoService.clearCarrito(user);
        return ResponseEntity.noContent().build();
    }

    public record AddItemRequest(Long productoId, Integer quantity) {}
}
