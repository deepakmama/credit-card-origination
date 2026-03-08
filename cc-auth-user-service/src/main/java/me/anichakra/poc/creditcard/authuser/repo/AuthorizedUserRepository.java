package me.anichakra.poc.creditcard.authuser.repo;

import me.anichakra.poc.creditcard.authuser.domain.AuthorizedUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AuthorizedUserRepository extends JpaRepository<AuthorizedUser, UUID> {
    Optional<AuthorizedUser> findByApplicationId(UUID applicationId);
}
