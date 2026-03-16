package com.dries.joggerapi.repository;

import com.dries.joggerapi.model.Jogger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JoggerRepository extends JpaRepository<Jogger, Long> {
}
