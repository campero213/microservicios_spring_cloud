package org.aguzman.springcloud.msvc.usuarios.services;

import java.util.List;
import java.util.Optional;

import org.aguzman.springcloud.msvc.usuarios.models.entitys.Usuario;

public interface UsuarioService {
	List<Usuario> lisatarTodos();
	Optional<Usuario> porId(Long id);
	Usuario guardar(Usuario usuario);
	void eliminar(Long id);
	List<Usuario> lisPorId(Iterable<Long> ids);
	
	Optional<Usuario> porEmil(String email);
	boolean existPorEmail(String email);
	
}
