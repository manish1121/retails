package org.example.api.Service;

import org.example.api.Entity.PerformanceRequest;
import org.example.api.Entity.PerformanceResponse;
import org.example.api.Exception.InvalidInputException;
import org.springframework.stereotype.Service;

@Service
public class PerformanceService {
        public PerformanceResponse calculateDailyReturn(PerformanceRequest request) {
            validateRequest(request);

            double returnPct = ((request.getEndMarketValue() - request.getBeginMarketValue()
                    - request.getNetCashFlow()) / request.getBeginMarketValue()) * 100;

            PerformanceResponse response = new PerformanceResponse();
            response.setPortfolioId(request.getPortfolioId());
            response.setValuationDate(request.getValuationDate());
            response.setBenchmarkReturnPct(request.getBenchmarkReturnPct());
            response.setExcessReturnPct(returnPct - request.getBenchmarkReturnPct());
            response.setStatus("SUCCESS");
            response.setProcessedAt(java.time.LocalDateTime.now());
            return response;
        }

        private void validateRequest(PerformanceRequest request) {
            if (request.getBeginMarketValue() == null || request.getEndMarketValue() == null
                    || request.getNetCashFlow() == null) {
                throw new InvalidInputException("Missing required numeric values");
            }
            if (request.getBeginMarketValue() < 0 || request.getEndMarketValue() < 0 || request.getNetCashFlow() < 0) {
                throw new InvalidInputException("Values cannot be less than 0");
            }
            if (request.getBeginMarketValue() == 0 || request.getEndMarketValue() == 0) {
                throw new InvalidInputException("Start or End value cannot be 0");
            }
            if (request.getCurrency() == null || request.getCurrency().isEmpty()) {
                throw new InvalidInputException("Currency is required");
            }
        }
}
