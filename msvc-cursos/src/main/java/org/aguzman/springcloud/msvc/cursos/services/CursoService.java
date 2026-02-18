package org.aguzman.springcloud.msvc.cursos.services;

import java.util.List;
import java.util.Optional;

import org.aguzman.springcloud.msvc.cursos.models.Usuario;
import org.aguzman.springcloud.msvc.cursos.models.entity.Curso;

public interface CursoService {

	List<Curso> listar();
	Optional<Curso> porId(Long id);
	Optional<Curso> porIdConUsuarios(Long id);
	Curso guardar(Curso curso);
	void eliminar(Long id);
	void eliminarCursoUsuarioPorId(Long id);
	
	Optional<Usuario> asignaUsuario(Usuario usuario, Long cursoId);
	Optional<Usuario> creaUsuario(Usuario usuario, Long cursoId);
	Optional<Usuario> desasignarUsuario(Usuario usuario, Long cursoId);
	
}
