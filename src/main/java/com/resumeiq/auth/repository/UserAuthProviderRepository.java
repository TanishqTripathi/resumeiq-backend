package com.resumeiq.auth.repository;

import com.resumeiq.auth.entity.UserAuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAuthProviderRepository extends JpaRepository<UserAuthProvider, UUID> {

  Optional<UserAuthProvider> findByProviderAndProviderUserId(
      String provider,
      String providerUserId
  );
}
