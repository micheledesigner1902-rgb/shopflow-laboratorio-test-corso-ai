package com.shopflow.repository;

import com.shopflow.model.ShareLink;
import com.shopflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShareLinkRepository extends JpaRepository<ShareLink, Long> {

    Optional<ShareLink> findByToken(String token);

    Optional<ShareLink> findByUserAndRevokedFalse(User user);
}
