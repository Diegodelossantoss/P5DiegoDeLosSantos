document.getElementById('formulario-contacto').addEventListener('submit', function(e) {
    e.preventDefault();
    document.getElementById('formulario-contacto').style.display = 'none';
    document.getElementById('mensaje-exito').style.display = 'block';
});