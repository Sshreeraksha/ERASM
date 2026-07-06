
package com.erasm.erasm.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.erasm.entity.Certification;
import com.erasm.erasm.service.CertificationService;

@RestController
@RequestMapping("/certifications")
public class CertificationController {

    private final CertificationService certificationService;

    public CertificationController(CertificationService certificationService) {
        this.certificationService = certificationService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    public Certification addCertification(
            @RequestBody Certification certification) {

        return certificationService.addCertification(certification);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE','MANAGER')")
    public List<Certification> getAllCertifications() {
        return certificationService.getAllCertifications();
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE','MANAGER')")
    public List<Certification> getEmployeeCertifications(
            @PathVariable Long employeeId) {

        return certificationService.getEmployeeCertifications(employeeId);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    public Certification updateCertification(
            @PathVariable Long id,
            @RequestBody Certification certification) {

        return certificationService.updateCertification(id, certification);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCertification(@PathVariable Long id) {

        certificationService.deleteCertification(id);

        return "Certification deleted successfully";
    }
}
