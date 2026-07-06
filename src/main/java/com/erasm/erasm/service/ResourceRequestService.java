
package com.erasm.erasm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.ResourceRequest;
import com.erasm.erasm.enums.RequestStatus;
import com.erasm.erasm.repository.ResourceRequestRepository;

@Service
public class ResourceRequestService {

    private final ResourceRequestRepository resourceRequestRepository;
    private final AuditLogService auditLogService;

    public ResourceRequestService(ResourceRequestRepository resourceRequestRepository,
                                  AuditLogService auditLogService) {
        this.resourceRequestRepository = resourceRequestRepository;
        this.auditLogService = auditLogService;
    }

    // ================= CREATE =================

    public ResourceRequest createResourceRequest(ResourceRequest resourceRequest) {

        resourceRequest.setStatus(RequestStatus.PENDING);

        ResourceRequest savedRequest = resourceRequestRepository.save(resourceRequest);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Resource Request"
        );

        return savedRequest;
    }

    // ================= READ =================

    public List<ResourceRequest> getAllResourceRequests() {
        return resourceRequestRepository.findAll();
    }

    public ResourceRequest getResourceRequestById(Long id) {

        return resourceRequestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Resource Request not found with ID : " + id));
    }

    public List<ResourceRequest> getPendingRequests() {
        return resourceRequestRepository.findByStatus(RequestStatus.PENDING);
    }

    // ================= APPROVE =================

    public ResourceRequest approveRequest(Long id) {

        ResourceRequest request = getResourceRequestById(id);

        if (request.getStatus() == RequestStatus.APPROVED) {
            throw new RuntimeException("Request is already approved.");
        }

        if (request.getStatus() == RequestStatus.REJECTED) {
            throw new RuntimeException("Rejected request cannot be approved.");
        }

        request.setStatus(RequestStatus.APPROVED);

        ResourceRequest savedRequest = resourceRequestRepository.save(request);

        auditLogService.saveLog(
                "APPROVE",
                "SYSTEM",
                "Resource Request"
        );

        return savedRequest;
    }

    // ================= REJECT =================

    public ResourceRequest rejectRequest(Long id) {

        ResourceRequest request = getResourceRequestById(id);

        if (request.getStatus() == RequestStatus.REJECTED) {
            throw new RuntimeException("Request is already rejected.");
        }

        if (request.getStatus() == RequestStatus.APPROVED) {
            throw new RuntimeException("Approved request cannot be rejected.");
        }

        request.setStatus(RequestStatus.REJECTED);

        ResourceRequest savedRequest = resourceRequestRepository.save(request);

        auditLogService.saveLog(
                "REJECT",
                "SYSTEM",
                "Resource Request"
        );

        return savedRequest;
    }

    // ================= UPDATE =================

    public ResourceRequest updateResourceRequest(Long id,
                                                 ResourceRequest updatedRequest) {

        ResourceRequest request = getResourceRequestById(id);

        request.setProject(updatedRequest.getProject());
        request.setSkill(updatedRequest.getSkill());
        request.setRequiredCount(updatedRequest.getRequiredCount());

        ResourceRequest savedRequest = resourceRequestRepository.save(request);

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Resource Request"
        );

        return savedRequest;
    }

    // ================= DELETE =================

    public void deleteResourceRequest(Long id) {

        ResourceRequest request = getResourceRequestById(id);

        resourceRequestRepository.delete(request);

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Resource Request"
        );
    }
}

