
package com.erasm.erasm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.Certification;
import com.erasm.erasm.repository.CertificationRepository;

@Service
public class CertificationService {

    private final CertificationRepository certificationRepository;
    private final AuditLogService auditLogService;

    public CertificationService(CertificationRepository certificationRepository,
                                AuditLogService auditLogService) {
        this.certificationRepository = certificationRepository;
        this.auditLogService = auditLogService;
    }

    public Certification addCertification(Certification certification) {

        Certification saved = certificationRepository.save(certification);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Certification"
        );

        return saved;
    }

    public List<Certification> getAllCertifications() {
        return certificationRepository.findAll();
    }

    public List<Certification> getEmployeeCertifications(Long employeeId) {
        return certificationRepository.findByEmployeeId(employeeId);
    }

    public Certification updateCertification(Long id,
                                             Certification updatedCertification) {

        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certification not found"));

        certification.setCertificationName(updatedCertification.getCertificationName());
        certification.setIssuedBy(updatedCertification.getIssuedBy());
        certification.setIssueDate(updatedCertification.getIssueDate());
        certification.setExpiryDate(updatedCertification.getExpiryDate());

        Certification saved = certificationRepository.save(certification);

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Certification"
        );

        return saved;
    }

    public void deleteCertification(Long id) {

        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certification not found"));

        certificationRepository.delete(certification);

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Certification"
        );
    }
}

