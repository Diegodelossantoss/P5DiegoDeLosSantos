package edu.comillas.icai.gitt.pat.spring.grupo1.servicio;

import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.Carrito;
import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.LineaCarrito;
import edu.comillas.icai.gitt.pat.spring.grupo1.repositorio.CarritoRepositorio;
import edu.comillas.icai.gitt.pat.spring.grupo1.repositorio.LineaCarritoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoServicio {

    private final CarritoRepositorio carritoRepositorio;
    private final LineaCarritoRepositorio lineaCarritoRepositorio;

    public CarritoServicio(CarritoRepositorio carritoRepositorio, LineaCarritoRepositorio lineaCarritoRepositorio) {
        this.carritoRepositorio = carritoRepositorio;
        this.lineaCarritoRepositorio = lineaCarritoRepositorio;
    }

    public List<Carrito> getCarritos() {
        return carritoRepositorio.findAll();
    }

    public Optional<Carrito> getCarrito(int idCarrito) {
        return carritoRepositorio.findById(idCarrito);
    }

    public Carrito creaCarrito(Carrito carrito) {
        return carritoRepositorio.save(carrito);
    }

    public boolean borrarCarrito(int idCarrito) {
        if (!carritoRepositorio.existsById(idCarrito)) return false;
        carritoRepositorio.deleteById(idCarrito);
        return true;
    }

    public Optional<LineaCarrito> añadirLinea(int idCarrito, LineaCarrito linea) {
        Optional<Carrito> carrito = carritoRepositorio.findById(idCarrito);
        if (carrito.isEmpty()) return Optional.empty();

        linea.setCarrito(carrito.get());
        linea.setCosteLinea(linea.getPrecioUnitario() * linea.getNumUnidades());

        LineaCarrito guardada = lineaCarritoRepositorio.save(linea);

        // Actualizar total del carrito
        Carrito c = carrito.get();
        c.setTotalPrecio(c.getTotalPrecio() + guardada.getCosteLinea());
        carritoRepositorio.save(c);

        return Optional.of(guardada);
    }

    public boolean borrarLinea(int idLinea) {
        Optional<LineaCarrito> linea = lineaCarritoRepositorio.findById(idLinea);
        if (linea.isEmpty()) return false;

        // Actualizar total del carrito
        Carrito c = linea.get().getCarrito();
        c.setTotalPrecio(c.getTotalPrecio() - linea.get().getCosteLinea());
        carritoRepositorio.save(c);

        lineaCarritoRepositorio.deleteById(idLinea);
        return true;
    }
}