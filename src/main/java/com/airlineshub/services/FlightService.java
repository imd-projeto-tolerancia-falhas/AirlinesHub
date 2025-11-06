package com.airlineshub.services;

import com.airlineshub.dto.requests.SellFlightRequest;
import com.airlineshub.dto.responses.FlightResponse;
import com.airlineshub.dto.responses.SellResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class FlightService {
    private final FaultService faultService;

    public FlightService(FaultService faultService) {
        this.faultService = faultService;
    }

    public FlightResponse getFlight(String flight, LocalDate day) {
        faultService.maybeOmission();
        return new FlightResponse(flight, day, BigDecimal.valueOf(100.00));
    }

    public SellResponse sellFlight(SellFlightRequest request) {
        faultService.maybeTime();
        return new SellResponse(UUID.randomUUID());
    }

}
