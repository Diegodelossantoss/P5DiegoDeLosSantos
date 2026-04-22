const CARRITO_ID_KEY = 'carritoId';

async function cargarCarrito() {
    const id = localStorage.getItem(CARRITO_ID_KEY);
    const tbody = document.getElementById('lineas-carrito');
    const totalEl = document.getElementById('total-carrito');

    if (!id) {
        tbody.innerHTML = '<tr><td colspan="5">El carrito está vacío.</td></tr>';
        totalEl.textContent = '0,00 €';
        return;
    }

    const resp = await fetch(`/api/carrito/${id}`);
    if (!resp.ok) {
        localStorage.clear();
        tbody.innerHTML = '<tr><td colspan="5">El carrito está vacío.</td></tr>';
        totalEl.textContent = '0,00 €';
        return;
    }

    const carrito = await resp.json();
    const lineas = carrito.lineas;

    if (!lineas || lineas.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5">El carrito está vacío.</td></tr>';
        totalEl.textContent = '0,00 €';
        return;
    }

    tbody.innerHTML = '';
    lineas.forEach(linea => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${linea.nombreProducto}</td>
            <td>${linea.numUnidades}</td>
            <td>${linea.precioUnitario.toFixed(2)} €</td>
            <td>${linea.costeLinea.toFixed(2)} €</td>
            <td><button onclick="borrarLinea(${linea.idLinea})">🗑️ Eliminar</button></td>
        `;
        tbody.appendChild(tr);
    });

    totalEl.textContent = carrito.totalPrecio.toFixed(2) + ' €';
}

async function borrarLinea(idLinea) {
    await fetch(`/api/carrito/linea/${idLinea}`, { method: 'DELETE' });
    cargarCarrito();
}

document.addEventListener('DOMContentLoaded', cargarCarrito);