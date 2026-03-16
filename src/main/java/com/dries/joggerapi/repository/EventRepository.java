package com.dries.joggerapi.repository;


import com.dries.joggerapi.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
