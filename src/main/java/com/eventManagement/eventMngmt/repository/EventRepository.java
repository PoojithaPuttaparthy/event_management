package com.eventManagement.eventMngmt.repository;

import com.eventManagement.eventMngmt.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {
}
