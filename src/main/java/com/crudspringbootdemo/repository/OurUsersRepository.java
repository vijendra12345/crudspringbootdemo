package com.crudspringbootdemo.repository;

import com.crudspringbootdemo.model.OurUsers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OurUsersRepository extends JpaRepository<OurUsers,Integer> {
    Optional<OurUsers> findByEmail(String email);


}
