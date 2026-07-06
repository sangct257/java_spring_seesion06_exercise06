package ra.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ra.demo.model.dto.response.ApiResponse;
import ra.demo.model.dto.response.PageResponse;
import ra.demo.model.dto.response.TicketResponse;
import ra.demo.model.dto.response.TicketSummaryResponse;
import ra.demo.service.ParkingTicketService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingTicketController {

    @Autowired
    private ParkingTicketService parkingTicketService;


    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> summary() {

        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy danh sách vé trong ngày thành công",
                parkingTicketService.getTodayTickets(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);

    }

    @GetMapping("/history")
    public ResponseEntity<ApiResponse<PageResponse<TicketResponse>>> history(
            @RequestParam(required = false) String licensePlate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {

        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy lịch sử gửi xe thành công",
                parkingTicketService.getHistory(licensePlate,fromDate,toDate,page,size),
                null,
                HttpStatus.OK
        ),HttpStatus.OK);

    }
}
