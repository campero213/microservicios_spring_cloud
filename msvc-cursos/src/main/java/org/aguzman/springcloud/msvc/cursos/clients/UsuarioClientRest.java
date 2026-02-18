package org.aguzman.springcloud.msvc.cursos.clients;

import java.util.List;

import org.aguzman.springcloud.msvc.cursos.models.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="msvc-usuarios", url="localhost:8081")
public interface UsuarioClientRest {

	@GetMapping("/{id}")
	Usuario detalle(@PathVariable Long id);
	
	@PostMapping("/")
	Usuario alta(@RequestBody Usuario usuario);
	
	@GetMapping("/usuarios-x-curso")
	List<Usuario> alumnosPorCurso(@RequestParam List<Long> ids);
}
