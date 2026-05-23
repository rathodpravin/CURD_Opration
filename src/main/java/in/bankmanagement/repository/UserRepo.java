package in.bankmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.bankmanagement.entity.User;

public interface UserRepo extends JpaRepository<User, Long>{

}
