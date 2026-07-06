
package com.erasm.erasm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.Certification;

public interface CertificationRepository extends JpaRepository<Certification, Long> {

    List<Certification> findByEmployeeId(Long employeeId);

}

