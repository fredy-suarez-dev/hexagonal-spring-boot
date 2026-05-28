package com.hexagonal.adaptador;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.hexagonal.dominio.Usuario;
import com.hexagonal.dominio.UsuarioRepository;


@Repository
public class SqlUsuarioAdapter implements UsuarioRepository {
	
	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(SqlUsuarioAdapter.class);
    private List<Usuario> baseDeDatosSimulada = new ArrayList<>();

	@Override
	public void guardar(Usuario usuario) {
		// TODO Auto-generated method stub
		logger.info("Ejecutando: INSERT INTO usuarios... (Spring Boot)");
        baseDeDatosSimulada.add(usuario);
        logger.info("Guardado en SQL: {}", usuario.getNombre());

	}

	@Override
	public Usuario buscarPorNombre(String nombre) {
		// TODO Auto-generated method stub
		return baseDeDatosSimulada.stream()
                .filter(u -> u.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);
	}

}
