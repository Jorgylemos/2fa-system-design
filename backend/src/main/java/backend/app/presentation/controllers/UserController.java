package backend.app.presentation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.app.domain.entities.User;
import lombok.NoArgsConstructor;

@RestController
@NoArgsConstructor
@RequestMapping(path = "/api")
public class UserController {
	
	@PostMapping(path = "/users")
	public ResponseEntity<String> create(@RequestBody User user) {

		return ResponseEntity.ok(string);
	}

	@GetMapping(path = "/users")
	public ResponseEntity<String> getData() {
		return ResponseEntity.ok("Hello, World");
	}
}
