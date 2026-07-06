package com.erasm.erasm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.ResourceRequest;
import com.erasm.erasm.enums.RequestStatus;

public interface ResourceRequestRepository extends JpaRepository<ResourceRequest, Long> {

    List<ResourceRequest> findByStatus(RequestStatus status);

}