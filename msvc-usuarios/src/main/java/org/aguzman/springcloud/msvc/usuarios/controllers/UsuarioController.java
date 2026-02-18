package org.aguzman.springcloud.msvc.usuarios.controllers;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;

import org.aguzman.springcloud.msvc.usuarios.models.entitys.Usuario;
import org.aguzman.springcloud.msvc.usuarios.services.UsuarioService;
import org.aguzman.springcloud.msvc.usuarios.services.UsuarioServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

	@Autowired
	private UsuarioService service;

	@GetMapping("/")
	public List<Usuario> listar() {
		return service.lisatarTodos();
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> detalle(@PathVariable Long id) {
		Optional<Usuario> us = service.porId(id);
		if (us.isPresent())
			return ResponseEntity.ok(us.get());
		return ResponseEntity.notFound().build();
	}

	@PostMapping
	public ResponseEntity<?> alta(@Valid @RequestBody Usuario usuario, BindingResult result) {
		if (result.hasErrors()) {
			return validar(result);
		}
		if (!usuario.getEmail().isEmpty() && service.existPorEmail(usuario.getEmail())) {
			return ResponseEntity.badRequest()
					.body(Collections.singletonMap("Mensaje", "Ya existe un usuario con ese correo electrónico"));
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(usuario));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> modifica(@RequestBody Usuario usuario, BindingResult result, @PathVariable Long id) {
		if (result.hasErrors()) {
			return validar(result);
		}
		Optional<Usuario> usOption = service.porId(id);
		if (usOption.isPresent()) {
			Usuario usBd = usOption.get();
			if (!usuario.getEmail().isEmpty() && !usuario.getEmail().equalsIgnoreCase(usBd.getEmail()) && service.porEmil(usuario.getEmail()).isPresent()) {
				return ResponseEntity.badRequest()
						.body(Collections.singletonMap("Mensaje", "Ya existe un usuario con ese correo electrónico"));
			}
			usBd.setNombre(usuario.getNombre());
			usBd.setEmail(usuario.getEmail());
			usBd.setPassword(usuario.getPassword());
			return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(usBd));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> elimina(@PathVariable Long id) {
		Optional<Usuario> usOption = service.porId(id);
		if (usOption.isPresent()) {
			service.eliminar(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();

	}
	
	@GetMapping("/usuarios-x-curso")
	public ResponseEntity<?> alumnosPorCurso(@RequestParam List<Long> ids){
		return ResponseEntity.ok(service.lisPorId(ids));
	}

	private ResponseEntity<?> validar(BindingResult result) {
		Map<String, String> errores = new HashMap<>();
		result.getFieldErrors().forEach(err -> {
			errores.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
		});
		return ResponseEntity.badRequest().body(errores);
	}
}
