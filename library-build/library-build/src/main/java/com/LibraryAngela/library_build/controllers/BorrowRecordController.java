package com.LibraryAngela.library_build.controllers;

import com.LibraryAngela.library_build.entities.BorrowRecords;
import com.LibraryAngela.library_build.services.BorrowRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow-records")
@RequiredArgsConstructor
@CrossOrigin
public class BorrowRecordController {
    private final BorrowRecordService borrowRecordService;

    @GetMapping
    public List<BorrowRecords> getAllRecords() {
        return borrowRecordService.getAllRecords();
    }

    @PostMapping
    public BorrowRecords addRecord(@RequestBody BorrowRecords record) {
        return borrowRecordService.addRecord(record);
    }

    @GetMapping("/overdue")
    public List<BorrowRecords> getOverdueRecords() {
        return borrowRecordService.getOverdueRecords();
    }
}
