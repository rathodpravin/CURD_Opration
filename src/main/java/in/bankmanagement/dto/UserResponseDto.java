package in.bankmanagement.dto;

public class UserResponseDto {
	
	private long id;
	private String name;
	private String email;
	
	public UserResponseDto() {

	}
	
	public UserResponseDto(long id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}

	public long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

}
