package com.fridgetracker.fridgetrackerbe.infrastructure.persistence.user;

import com.fridgetracker.fridgetrackerbe.user.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserJpaRepository extends JpaRepository<AppUser,String> {

}
