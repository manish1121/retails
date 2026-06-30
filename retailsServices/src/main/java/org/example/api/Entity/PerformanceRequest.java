package org.example.api.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;


public class PerformanceRequest {

        public String getPortfolioId() {
                return portfolioId;
        }

        public void setPortfolioId(String portfolioId) {
                this.portfolioId = portfolioId;
        }

        public String getValuationDate() {
                return valuationDate;
        }

        public void setValuationDate(String valuationDate) {
                this.valuationDate = valuationDate;
        }

        public Double getBeginMarketValue() {
                return beginMarketValue;
        }

        public void setBeginMarketValue(Double beginMarketValue) {
                this.beginMarketValue = beginMarketValue;
        }

        public Double getEndMarketValue() {
                return endMarketValue;
        }

        public void setEndMarketValue(Double endMarketValue) {
                this.endMarketValue = endMarketValue;
        }

        public Double getNetCashFlow() {
                return netCashFlow;
        }

        public void setNetCashFlow(Double netCashFlow) {
                this.netCashFlow = netCashFlow;
        }

        public Double getBenchmarkReturnPct() {
                return benchmarkReturnPct;
        }

        public void setBenchmarkReturnPct(Double benchmarkReturnPct) {
                this.benchmarkReturnPct = benchmarkReturnPct;
        }

        public String getCurrency() {
                return currency;
        }

        public void setCurrency(String currency) {
                this.currency = currency;
        }

        public String getRequestedBy() {
                return requestedBy;
        }

        public void setRequestedBy(String requestedBy) {
                this.requestedBy = requestedBy;
        }

        @Override
        public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                PerformanceRequest that = (PerformanceRequest) o;
                return Objects.equals(portfolioId, that.portfolioId) && Objects.equals(valuationDate, that.valuationDate) && Objects.equals(beginMarketValue, that.beginMarketValue) && Objects.equals(endMarketValue, that.endMarketValue) && Objects.equals(netCashFlow, that.netCashFlow) && Objects.equals(benchmarkReturnPct, that.benchmarkReturnPct) && Objects.equals(currency, that.currency) && Objects.equals(requestedBy, that.requestedBy);
        }

        @Override
        public int hashCode() {
                return Objects.hash(portfolioId, valuationDate, beginMarketValue, endMarketValue, netCashFlow, benchmarkReturnPct, currency, requestedBy);
        }

        private String portfolioId;

        @Override
        public String toString() {
                return "PerformanceRequest{" +
                        "portfolioId='" + portfolioId + '\'' +
                        ", valuationDate='" + valuationDate + '\'' +
                        ", beginMarketValue=" + beginMarketValue +
                        ", endMarketValue=" + endMarketValue +
                        ", netCashFlow=" + netCashFlow +
                        ", benchmarkReturnPct=" + benchmarkReturnPct +
                        ", currency='" + currency + '\'' +
                        ", requestedBy='" + requestedBy + '\'' +
                        '}';
        }

        public PerformanceRequest() {
        }

        private String valuationDate;
        private Double beginMarketValue;
        private Double endMarketValue;
        private Double netCashFlow;
        private Double benchmarkReturnPct;
        private String currency;
        private String requestedBy;

        public PerformanceRequest(String portfolioId, String valuationDate, Double beginMarketValue, Double endMarketValue, Double netCashFlow, Double benchmarkReturnPct, String currency, String requestedBy) {
                this.portfolioId = portfolioId;
                this.valuationDate = valuationDate;
                this.beginMarketValue = beginMarketValue;
                this.endMarketValue = endMarketValue;
                this.netCashFlow = netCashFlow;
                this.benchmarkReturnPct = benchmarkReturnPct;
                this.currency = currency;
                this.requestedBy = requestedBy;
        }
}
