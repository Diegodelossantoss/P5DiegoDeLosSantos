const CARRITO_ID_KEY = 'carritoId';

async function obtenerOCrearCarrito() {
    let id = localStorage.getItem(CARRITO_ID_KEY);
    if (id) {
        const check = await fetch(`/api/carrito/${id}`);
        if (!check.ok) {
            localStorage.clear();
            id = null;
        }
    }

    if (!id) {
        const resp = await fetch('/api/carrito', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ totalPrecio: 0 })
        });
        const carrito = await resp.json();
        localStorage.setItem(CARRITO_ID_KEY, carrito.idCarrito);
        return carrito.idCarrito;
    }

    return parseInt(id);
}

async function añadirAlCarrito(nombre, precio) {
    try {
        const idCarrito = await obtenerOCrearCarrito();
        await fetch(`/api/carrito/${idCarrito}/linea`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                nombreProducto: nombre,
                precioUnitario: precio,
                numUnidades: 1
            })
        });
        mostrarMensaje(`✅ "${nombre}" añadido al carrito`);
    } catch (e) {
        mostrarMensaje('❌ Error al añadir al carrito');
    }
}

function mostrarMensaje(texto) {
    const div = document.getElementById('mensaje');
    div.textContent = texto;
    setTimeout(() => div.textContent = '', 3000);
}