package com.clone.TwitterClone.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.clone.TwitterClone.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
//	public User findByEmail(String email);
//	@Query("SELECT DISTINCT U FROM User u WHERE u.fullName LIKE %:query% OR u.email LIKE %:query%")
//	public List<User>searchUser(@Param("query")String query);

}
