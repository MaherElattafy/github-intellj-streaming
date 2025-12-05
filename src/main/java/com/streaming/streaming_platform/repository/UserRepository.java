package com.streaming.streaming_platform.repository;

import com.streaming.streaming_platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByUsername(String username);
    List<User> findByEmail(String email);

    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);


}
