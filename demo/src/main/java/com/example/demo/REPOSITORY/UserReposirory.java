package com.example.demo.REPOSITORY;
import com.example.demo.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository

public interface UserReposirory extends JpaRepository<User, Long> {
     @Query("SELECT u FROM User u JOIN u.comptes c WHERE c.typeCompte = :type")
     List <User> findUsersByCompteType(@Param("type") typecompte type);
}
    

