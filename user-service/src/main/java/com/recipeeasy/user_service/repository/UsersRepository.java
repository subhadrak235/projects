package com.recipeeasy.user_service.repository;

import com.recipeeasy.user_service.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users,Integer> {
    Boolean existsByEmail(String email);
    Boolean existsByfirstName(String firstName);
}
