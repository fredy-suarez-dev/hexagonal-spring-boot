package com.hexagonal.controlador;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hexagonal.dominio.Usuario;
import com.hexagonal.dominio.UsuarioService;


@RestController
public class UsuarioController {

	private final UsuarioService usuarioService;

    // Spring inyecta automáticamente el servicio aquí
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Ruta de la API: http://localhost:8080/usuario?nombre=Ana
    @GetMapping("/usuario")
    public Usuario obtenerUsuario(@RequestParam String nombre) {
        // En este punto, para la API, simplemente retornaremos un texto confirmando la acción
        // En un caso real, retornarías el objeto Usuario completo mapeado a JSON
        //usuarioService.mostrarUsuario(nombre); 
        //return "Petición HTTP recibida. Revisa la consola de Eclipse para ver el log de: " + nombre;
    	
    	// Buscaremos el usuario usando la misma lógica que creaste en el Service
        // En lugar de imprimir un texto plano, retornamos la instancia real de Usuario
        return usuarioService.buscarYRetornarUsuario(nombre);
    }
    
    /**
     * 2. REGISTRAR USUARIOS NUEVOS DINÁMICAMENTE
     * URL: http://localhost:8081/usuario/crear?nombre=Carlos
     */
    @GetMapping("/usuario/crear")
    public String crearNuevoUsuario(@RequestParam String nombre) {
        usuarioService.crearUsuario(nombre);
        return "¡Usuario '" + nombre + "' registrado con éxito dinámicamente!";
    }
}
