package org.aguzman.springcloud.msvc.usuarios.repositories;

import java.util.Optional;

import org.aguzman.springcloud.msvc.usuarios.models.entitys.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
	Optional<Usuario> findByEmail(String email);
	boolean existsByEmail(String email);
}
