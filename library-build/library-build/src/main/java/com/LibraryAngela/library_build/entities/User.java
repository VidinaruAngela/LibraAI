package com.LibraryAngela.library_build.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    // Lista de carti favorite (dacă vrei direct, ManyToMany)
    @ManyToMany
    @JoinTable(
            name = "user_favorites",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private List<Book> favorites = new ArrayList<>();

    // Lista de carti imprumutate prin BorrowRecords
    @OneToMany(mappedBy = "user")
    private List<BorrowRecords> borrowedRecords = new ArrayList<>();
}
