// ===================== MENU MOVIL =====================
document.addEventListener("DOMContentLoaded", () => {
    const toggle = document.querySelector(".menu-toggle");
    const links = document.querySelector(".nav-links");

    if (toggle && links) {
        toggle.addEventListener("click", () => {
            links.classList.toggle("abierto");
        });
    }

    // Si estamos en la pagina de registro, activamos su logica
    if (document.getElementById("form-registro")) {
        inicializarFormularioRegistro();
        cargarUsuarios();
    }
});

// ===================== REGISTRO (sin base de datos) =====================
// Los datos se envian al backend Java (Spring Boot), que los guarda
// en una simple lista en memoria (ver RegistroController.java).
function inicializarFormularioRegistro() {
    const form = document.getElementById("form-registro");
    const mensaje = document.getElementById("mensaje-estado");

    form.addEventListener("submit", async (evento) => {
        evento.preventDefault();

        const datos = {
            nombre: document.getElementById("nombre").value.trim(),
            email: document.getElementById("email").value.trim(),
            grupoFavorito: document.getElementById("grupoFavorito").value
        };

        try {
            const respuesta = await fetch("/api/registro", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(datos)
            });

            const resultado = await respuesta.json();

            mensaje.textContent = resultado.mensaje;
            mensaje.className = resultado.ok ? "ok" : "error";

            if (resultado.ok) {
                form.reset();
                cargarUsuarios();
            }
        } catch (error) {
            mensaje.textContent = "No se pudo conectar con el servidor.";
            mensaje.className = "error";
        }
    });
}

async function cargarUsuarios() {
    const cuerpoTabla = document.getElementById("cuerpo-tabla-usuarios");
    if (!cuerpoTabla) return;

    try {
        const respuesta = await fetch("/api/usuarios");
        const usuarios = await respuesta.json();

        cuerpoTabla.innerHTML = "";

        if (usuarios.length === 0) {
            cuerpoTabla.innerHTML = `<tr><td colspan="3">Todavia no hay usuarios registrados.</td></tr>`;
            return;
        }

        usuarios.forEach((usuario) => {
            const fila = document.createElement("tr");
            fila.innerHTML = `
                <td>${usuario.nombre}</td>
                <td>${usuario.email}</td>
                <td>${usuario.grupoFavorito || "-"}</td>
            `;
            cuerpoTabla.appendChild(fila);
        });
    } catch (error) {
        cuerpoTabla.innerHTML = `<tr><td colspan="3">Error al cargar usuarios.</td></tr>`;
    }
}
