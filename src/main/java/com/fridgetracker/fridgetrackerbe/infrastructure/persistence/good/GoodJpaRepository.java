package com.fridgetracker.fridgetrackerbe.infrastructure.persistence.good;

import com.fridgetracker.fridgetrackerbe.good.Good;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodJpaRepository extends JpaRepository<Good, String> {

    Page<Good> findByUserId(String userId, Pageable pageable);
}
