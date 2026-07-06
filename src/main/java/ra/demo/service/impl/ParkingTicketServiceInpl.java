package ra.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ra.demo.model.dto.response.PageResponse;
import ra.demo.model.dto.response.TicketResponse;
import ra.demo.model.dto.response.TicketSummaryResponse;
import ra.demo.repository.ParkingTicketRepository;
import ra.demo.service.ParkingTicketService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingTicketServiceInpl implements ParkingTicketService {
    @Autowired
    private ParkingTicketRepository parkingTicketRepository;

    @Override
    public List<TicketSummaryResponse> getTodayTickets() {
        return parkingTicketRepository.findTodayTickets();
    }

    @Override
    public PageResponse<TicketResponse> getHistory(
            String licensePlate,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            Integer page,
            Integer size) {

        if (page < 0) {
            page = 0;
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "checkInTime")
        );

        if (licensePlate != null && licensePlate.isBlank()) {
            licensePlate = null;
        }

        Page<TicketResponse> pageResult =
                parkingTicketRepository.searchHistory(
                        licensePlate,
                        fromDate,
                        toDate,
                        pageable
                );

        return PageResponse.<TicketResponse>builder()
                .items(pageResult.getContent())
                .page(pageResult.getNumber())
                .size(pageResult.getSize())
                .totalItems(pageResult.getTotalElements())
                .totalPages(pageResult.getTotalPages())
                .isLast(pageResult.isLast())
                .build();
    }
}
