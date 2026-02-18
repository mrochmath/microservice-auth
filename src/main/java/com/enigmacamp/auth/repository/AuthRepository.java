package com.enigmacamp.auth.repository;


import com.enigmacamp.auth.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AuthRepository extends JpaRepository<Member,UUID> {
	
	Member findMemberByUsername(String username);
    Boolean existsByUsername(String username);
	
}
