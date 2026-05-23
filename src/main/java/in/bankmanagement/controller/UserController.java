package in.bankmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.bankmanagement.dto.UserRequestDto;
import in.bankmanagement.dto.UserResponseDto;
import in.bankmanagement.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	// creating
	@PostMapping
	public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto dto) {
		return new ResponseEntity<>(userService.createUser(dto), HttpStatus.CREATED);
	}
	//get all users
	@GetMapping
	public ResponseEntity<List<UserResponseDto>> getAll(){
		return ResponseEntity.ok(userService.getAllUsers());
	}
	//get by id
	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDto> getById(@PathVariable Long id){
		return ResponseEntity.ok(userService.getById(id));
	}
	//update user
	@PutMapping("/{id}")
	public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id,@RequestBody UserRequestDto dto){
		return ResponseEntity.ok(userService.updateUser(id, dto));
	}
	//Delete user
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id){
		return ResponseEntity.ok(userService.deleteUser(id));
		
	}
}
