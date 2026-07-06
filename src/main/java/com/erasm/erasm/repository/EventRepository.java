package com.erasm.erasm.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.Event;


public interface EventRepository extends JpaRepository<Event, Long> {


}