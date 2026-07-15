package com.kpop.web;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Controlador "Java Web" encargado del registro de fans.
 *
 * IMPORTANTE: aqui NO se usa ninguna base de datos.
 * En vez de guardar en MySQL/PostgreSQL/etc., los usuarios se
 * almacenan en una simple lista en memoria (ArrayList). Esto es
 * suficiente para un proyecto academico, pero hay que tener en
 * cuenta que la lista se vacia cada vez que el servidor se reinicia.
 */
@RestController
@RequestMapping("/api")
public class RegistroController {

    // "Base de datos" temporal en memoria
    private final List<Usuario> usuarios = Collections.synchronizedList(new ArrayList<>());

    @PostMapping("/registro")
    public Map<String, Object> registrar(@RequestBody Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()
                || usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            return Map.of(
                    "ok", false,
                    "mensaje", "Nombre y correo son obligatorios."
            );
        }

        usuarios.add(usuario);

        return Map.of(
                "ok", true,
                "mensaje", "¡Gracias por unirte, " + usuario.getNombre() + "!",
                "total", usuarios.size()
        );
    }

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarios;
    }
}
