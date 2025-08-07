package com.EdWhitwellDev.ChatWorld.user;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserCustom, Long> {
    Optional<UserCustom> findByUsername(String username);
    Optional<UserCustom> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
