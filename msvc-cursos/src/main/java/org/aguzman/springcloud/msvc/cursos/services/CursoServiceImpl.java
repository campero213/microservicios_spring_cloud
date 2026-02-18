package org.aguzman.springcloud.msvc.cursos.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.aguzman.springcloud.msvc.cursos.clients.UsuarioClientRest;
import org.aguzman.springcloud.msvc.cursos.models.Usuario;
import org.aguzman.springcloud.msvc.cursos.models.entity.Curso;
import org.aguzman.springcloud.msvc.cursos.models.entity.CursoUsuario;
import org.aguzman.springcloud.msvc.cursos.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CursoServiceImpl implements CursoService {

	@Autowired
	CursoRepository repository;
	
	@Autowired
	UsuarioClientRest client;
	
	@Override
	@Transactional(readOnly = true)
	public List<Curso> listar() {
		return (List<Curso>) repository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Curso> porId(Long log) {
		return repository.findById(log);
	}

	@Override
	@Transactional
	public Curso guardar(@RequestBody Curso curso) {
		return repository.save(curso);
	}

	@Override
	@Transactional
	public void eliminar(Long id) {
		repository.deleteById(id);
	}

	@Override
	@Transactional
	public Optional<Usuario> asignaUsuario(Usuario usuario, Long cursoId) {
		Optional<Curso> o = repository.findById(cursoId);
		if(o.isPresent()) {
			Usuario usuarioMsvc = client.detalle(usuario.getId());
			Curso curso = o.get();
			CursoUsuario cursoUsuario = new CursoUsuario();
			cursoUsuario.setUsuarioId(usuarioMsvc.getId());
			curso.addCursoUsuario(cursoUsuario);
			repository.save(curso);
			return Optional.of(usuarioMsvc);
		}
		return Optional.empty();
	}

	@Override
	@Transactional
	public Optional<Usuario> creaUsuario(Usuario usuario, Long cursoId) {
		Optional<Curso> o = repository.findById(cursoId);
		if(o.isPresent()) {
			Usuario usuarioNuevo = client.alta(usuario);
			Curso curso = o.get();
			CursoUsuario cursoUsuario = new CursoUsuario();
			cursoUsuario.setUsuarioId(usuarioNuevo.getId());
			curso.addCursoUsuario(cursoUsuario);
			repository.save(curso);
			return Optional.of(usuarioNuevo);
		}
		return Optional.empty();
	}

	@Override
	@Transactional
	public Optional<Usuario> desasignarUsuario(Usuario usuario, Long cursoId) {
		Optional<Curso> o = repository.findById(cursoId);
		if(o.isPresent()) {
			Usuario usuarioNuevo = client.detalle(usuario.getId());
			Curso curso = o.get();
			CursoUsuario cursoUsuario = new CursoUsuario();
			cursoUsuario.setUsuarioId(usuarioNuevo.getId());
			curso.removeCursoUsuario(cursoUsuario);
			repository.save(curso);
			return Optional.of(usuarioNuevo);
		}
		return Optional.empty();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Curso> porIdConUsuarios(Long id) {
		Optional<Curso> o = repository.findById(id);
		if(o.isPresent()) {
			Curso curso = o.get();
			if(!curso.getCursoUsuarios().isEmpty()) {
				List<Long> ids = curso.getCursoUsuarios().stream().map(cu -> cu.getUsuarioId()).collect(Collectors.toList());
				//List<Long> ids = curso.getCursoUsuarios().stream().map(CursoUsuario::getUsuarioId).toList();
				List<Usuario> usuarios = client.alumnosPorCurso(ids);
				curso.setUsuarios(usuarios);
			}
			return Optional.of(curso);
		}
		return Optional.empty();
	}

	@Override
    @Transactional
    public void eliminarCursoUsuarioPorId(Long id) {
        repository.eliminarCursoUsuarioPorId(id);
    }
}
