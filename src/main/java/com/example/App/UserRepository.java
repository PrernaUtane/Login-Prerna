package com.example.App;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // This tells Spring this is a Database component
public interface UserRepository extends JpaRepository<User, String> {
    // No code needed inside! Spring handles save, find, and delete automatically.
}