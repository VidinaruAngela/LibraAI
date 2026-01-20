package com.LibraryAngela.library_build.services;

import com.LibraryAngela.library_build.entities.BorrowRecords;
import com.LibraryAngela.library_build.repositories.BorrowRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor

public class BorrowRecordService {
    private final BorrowRecordRepository borrowRecordRepository;

    public List<BorrowRecords> getAllRecords() {
        return borrowRecordRepository.findAll();
    }

    public BorrowRecords addRecord(BorrowRecords record) {
        return borrowRecordRepository.save(record);
    }

    public List<BorrowRecords> getOverdueRecords() {
        return borrowRecordRepository.findOverdueRecords(LocalDate.now());
    }
}
