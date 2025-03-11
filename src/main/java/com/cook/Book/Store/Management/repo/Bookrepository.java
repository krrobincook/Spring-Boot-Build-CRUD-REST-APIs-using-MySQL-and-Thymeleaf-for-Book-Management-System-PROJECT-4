package com.cook.Book.Store.Management.repo;

import com.cook.Book.Store.Management.entity.books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface Bookrepository extends JpaRepository<books, Long> {
    List<books> findByNameContainingIgnoreCase(String query);
}
