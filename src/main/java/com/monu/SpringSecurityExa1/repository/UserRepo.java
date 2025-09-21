package com.monu.SpringSecurityExa1.repository;

import com.monu.SpringSecurityExa1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {

    User findByUsername(String username);

}
