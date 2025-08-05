package com.example.demo.customers.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.customers.entities.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

    @Query("SELECT c FROM User c WHERE c.email LIKE  %:email% OR c.address LIKE %:address%")
    List<User> findByEmailOrAddress(@Param("email") String email, String address);

    @Query("SELECT c FROM User c WHERE c.email = :email AND c.password = :password")
    List<User> findByEmailAndPassword(@Param("email") String email,
                                      @Param("password") String password);

}