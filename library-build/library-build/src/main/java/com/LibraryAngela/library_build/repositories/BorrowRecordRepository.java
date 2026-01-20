
package com.LibraryAngela.library_build.repositories;

import com.LibraryAngela.library_build.entities.BorrowRecords;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecords, Long> {

    // Înregistrările întârziate (returnDate < azi)
    @Query("SELECT br FROM BorrowRecords br WHERE br.returnDate < :today")
    List<BorrowRecords> findOverdueRecords(LocalDate today);
}
