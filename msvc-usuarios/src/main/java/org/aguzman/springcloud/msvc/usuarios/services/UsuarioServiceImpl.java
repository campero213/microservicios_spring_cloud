package org.aguzman.springcloud.msvc.usuarios.services;

import java.util.List;
import java.util.Optional;

import org.aguzman.springcloud.msvc.usuarios.clients.CursoClienteRest;
import org.aguzman.springcloud.msvc.usuarios.models.entitys.Usuario;
import org.aguzman.springcloud.msvc.usuarios.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UsuarioRepository repository;
	
	@Autowired
	CursoClienteRest client;
	
	@Override
	@Transactional(readOnly = true)
	public List<Usuario> lisatarTodos() {
		return (List<Usuario>) repository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Usuario> porId(Long id) {
		return repository.findById(id);
	}

	@Override
	@Transactional
	public Usuario guardar(Usuario usuario) {
		return repository.save(usuario);
	}

	@Override
	@Transactional
	public void eliminar(Long id) {
		repository.deleteById(id);
		client.eliminaCursoUsuarioPorId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Usuario> porEmil(String email) {
		return repository.findByEmail(email);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existPorEmail(String email) {
		return repository.existsByEmail(email);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Usuario> lisPorId(Iterable<Long> ids) {
		return (List<Usuario>) repository.findAllById(ids);
	}
}
