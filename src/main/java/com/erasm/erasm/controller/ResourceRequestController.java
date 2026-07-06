
package com.erasm.erasm.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.erasm.erasm.entity.ResourceRequest;
import com.erasm.erasm.service.ResourceRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/resource-requests")
@Validated
public class ResourceRequestController {

    private final ResourceRequestService resourceRequestService;

    public ResourceRequestController(ResourceRequestService resourceRequestService) {
        this.resourceRequestService = resourceRequestService;
    }

    // Create Resource Request
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public ResourceRequest createResourceRequest(
            @Valid @RequestBody ResourceRequest resourceRequest) {

        return resourceRequestService.createResourceRequest(resourceRequest);
    }

    // Get All Resource Requests
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    public List<ResourceRequest> getAllResourceRequests() {

        return resourceRequestService.getAllResourceRequests();
    }

    // Get Resource Request By ID
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/{id}")
    public ResourceRequest getResourceRequestById(@PathVariable Long id) {

        return resourceRequestService.getResourceRequestById(id);
    }

    // Get Pending Resource Requests
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/pending")
    public List<ResourceRequest> getPendingRequests() {

        return resourceRequestService.getPendingRequests();
    }

    // Approve Request
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/approve")
    public ResourceRequest approveRequest(@PathVariable Long id) {

        return resourceRequestService.approveRequest(id);
    }

    // Reject Request
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/reject")
    public ResourceRequest rejectRequest(@PathVariable Long id) {

        return resourceRequestService.rejectRequest(id);
    }

    // Update Resource Request
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResourceRequest updateResourceRequest(
            @PathVariable Long id,
            @Valid @RequestBody ResourceRequest resourceRequest) {

        return resourceRequestService.updateResourceRequest(id, resourceRequest);
    }

    // Delete Resource Request
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteResourceRequest(@PathVariable Long id) {

        resourceRequestService.deleteResourceRequest(id);

        return "Resource Request deleted successfully.";
    }
}

