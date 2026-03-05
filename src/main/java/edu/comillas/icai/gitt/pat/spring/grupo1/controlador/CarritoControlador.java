package edu.comillas.icai.gitt.pat.spring.grupo1.controlador;

import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.Carrito;
import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.LineaCarrito;
import edu.comillas.icai.gitt.pat.spring.grupo1.servicio.CarritoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
public class CarritoControlador {

    private final CarritoServicio carritoServicio;

    public CarritoControlador(CarritoServicio carritoServicio) {
        this.carritoServicio = carritoServicio;
    }

    @GetMapping
    public List<Carrito> getCarritos() {
        return carritoServicio.getCarritos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrito creaCarrito(@RequestBody Carrito carrito) {
        return carritoServicio.creaCarrito(carrito);
    }

    @GetMapping("/{idCarrito}")
    public ResponseEntity<Carrito> getCarrito(@PathVariable int idCarrito) {
        return carritoServicio.getCarrito(idCarrito)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{idCarrito}")
    public ResponseEntity<Void> borrarCarrito(@PathVariable int idCarrito) {
        if (!carritoServicio.borrarCarrito(idCarrito)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{idCarrito}/linea")
    public ResponseEntity<LineaCarrito> añadirLinea(@PathVariable int idCarrito, @RequestBody LineaCarrito linea) {
        return carritoServicio.añadirLinea(idCarrito, linea)
                .map(l -> ResponseEntity.status(HttpStatus.CREATED).body(l))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/linea/{idLinea}")
    public ResponseEntity<Void> borrarLinea(@PathVariable int idLinea) {
        if (!carritoServicio.borrarLinea(idLinea)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}