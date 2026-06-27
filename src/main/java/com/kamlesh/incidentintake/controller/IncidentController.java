package com.kamlesh.incidentintake.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kamlesh.incidentintake.domain.IncidentSeverity;
import com.kamlesh.incidentintake.domain.IncidentStatus;
import com.kamlesh.incidentintake.dto.AddLifecycleEventRequest;
import com.kamlesh.incidentintake.dto.CreateIncidentRequest;
import com.kamlesh.incidentintake.dto.IncidentResponse;
import com.kamlesh.incidentintake.service.IncidentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/incidents")
public class IncidentController {
    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public ResponseEntity<IncidentResponse> createIncident(@Valid @RequestBody CreateIncidentRequest request) {
        IncidentResponse response = incidentService.createIncident(request);
        HttpStatus status = response.duplicate() ? HttpStatus.OK : HttpStatus.CREATED;
        return ResponseEntity.status(status).body(response);
    }

    @GetMapping("/{id}")
    public IncidentResponse getIncident(@PathVariable String id) {
        return incidentService.getIncident(id);
    }

    @GetMapping
    public List<IncidentResponse> listIncidents(
            @RequestParam(required = false) IncidentSeverity severity,
            @RequestParam(required = false) String reportedBy,
            @RequestParam(required = false) IncidentStatus status) {
        return incidentService.listIncidents(severity, reportedBy, status);
    }

    @PostMapping("/{id}/events")
    public IncidentResponse addLifecycleEvent(@PathVariable String id, @Valid @RequestBody AddLifecycleEventRequest request) {
        return incidentService.addLifecycleEvent(id, request);
    }
}




