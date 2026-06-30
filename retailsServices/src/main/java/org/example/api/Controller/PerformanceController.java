package org.example.api.Controller;

import org.example.api.Entity.PerformanceRequest;
import org.example.api.Entity.PerformanceResponse;
import org.example.api.Exception.InvalidInputException;
import org.example.api.Service.PerformanceService;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {



    private final PerformanceService service;

    public PerformanceController(PerformanceService service) {
        this.service = service;
    }

    @PostMapping("/daily-return")
    public ResponseEntity<PerformanceResponse> calculateDailyReturn(@RequestBody PerformanceRequest request) {
        try {
            PerformanceResponse response = service.calculateDailyReturn(request);
            return ResponseEntity.ok(response);
        } catch (InvalidInputException e) {
            PerformanceResponse response = new PerformanceResponse();
            response.setStatus("INVALID_INPUT");
            response.setReasons(e.getMessage());
            response.setProcessedAt(java.time.LocalDateTime.now());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
