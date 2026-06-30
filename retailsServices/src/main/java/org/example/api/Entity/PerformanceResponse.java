package org.example.api.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerformanceResponse {

        private String portfolioId;
        private String valuationDate;
        private Double benchmarkReturnPct;
        private Double excessReturnPct;
        private String status;
        private String reasons;
        private LocalDateTime processedAt;
}
