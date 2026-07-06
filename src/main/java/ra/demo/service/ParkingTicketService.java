package ra.demo.service;

import ra.demo.model.dto.response.PageResponse;
import ra.demo.model.dto.response.TicketResponse;
import ra.demo.model.dto.response.TicketSummaryResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface ParkingTicketService {
    List<TicketSummaryResponse> getTodayTickets();
    PageResponse<TicketResponse> getHistory(String licensePlate, LocalDateTime fromDate, LocalDateTime toDate, Integer page, Integer size);
}
