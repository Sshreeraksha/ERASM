package com.erasm.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}