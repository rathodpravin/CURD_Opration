package in.bankmanagement.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import in.bankmanagement.dto.UserRequestDto;
import in.bankmanagement.dto.UserResponseDto;
import in.bankmanagement.entity.User;
import in.bankmanagement.repository.UserRepo;

@Service
public class UserService {

	private final UserRepo userRepo;

	public UserService(UserRepo userRepo) {

		this.userRepo = userRepo;
	}

// create user
	public UserResponseDto createUser(@RequestBody UserRequestDto dto) {

		User user = new User(null, dto.getName(), dto.getEmail(), dto.getPassword());
		User savedUser = userRepo.save(user);
		return new UserResponseDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
	}

//Get All
	public List<UserResponseDto> getAllUsers() {
		return userRepo.findAll().stream()
				.map(user -> new UserResponseDto(user.getId(), user.getName(), user.getEmail()))
				.collect(Collectors.toList());
	}

// find by id
	public UserResponseDto getById(Long id) {
		User user = userRepo.findById(id).orElseThrow(
				() -> new RuntimeException("user not fount with given id"));
		return new UserResponseDto(user.getId(), user.getName(), user.getEmail());
	}

//update user
	public UserResponseDto updateUser(Long id, UserRequestDto dto) {
		User user = userRepo.findById(id).orElseThrow(
				() -> new RuntimeException("User not fount with given id"));

		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		User updatedUser = userRepo.save(user);
		return new UserResponseDto(updatedUser.getId(), updatedUser.getName(), updatedUser.getEmail());
	}
//Delete user
	public String deleteUser(Long id) {
		User user=userRepo.findById(id).orElseThrow(
				()->new RuntimeException("User not fount with given id"));
		userRepo.delete(user);
		return "User Deleted Successfully..";
	}
}
