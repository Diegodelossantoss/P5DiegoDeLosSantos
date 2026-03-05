package edu.comillas.icai.gitt.pat.spring.grupo1.controlador;

import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.Carrito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/carrito")
public class CarritoControlador {

    private final Map<Integer, Carrito> carritos = new HashMap<>();

    @GetMapping
    public Collection<Carrito> getCarritos() {
        return carritos.values();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrito creaCarrito(@RequestBody Carrito carrito) {
        carritos.put(carrito.getIdCarrito(), carrito);
        return carrito;
    }

    @GetMapping("/{idCarrito}")
    public ResponseEntity<Carrito> getCarrito(@PathVariable int idCarrito) {
        Carrito carrito = carritos.get(idCarrito);
        if (carrito == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(carrito);
    }

    @DeleteMapping("/{idCarrito}")
    public ResponseEntity<Void> borrarCarrito(@PathVariable int idCarrito) {
        if (!carritos.containsKey(idCarrito)) return ResponseEntity.notFound().build();
        carritos.remove(idCarrito);
        return ResponseEntity.noContent().build();
    }
}