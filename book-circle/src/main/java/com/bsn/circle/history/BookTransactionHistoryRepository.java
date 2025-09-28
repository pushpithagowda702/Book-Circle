package com.bsn.circle.history;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookTransactionHistoryRepository extends JpaRepository<BookTransactionHistory, Integer> {

    @Query("""
        SELECT history
        FROM BookTransactionHistory history
        WHERE history.user.id = :id
    """)
    Page<BookTransactionHistory> findAllBorrowedBooks(Pageable pageable, @Param("id") Integer id);

    @Query("""
        SELECT history
        FROM BookTransactionHistory history
        WHERE history.book.createdBy = :id
    """)
    Page<BookTransactionHistory> findAllReturnedBooks(Pageable pageable, @Param("id") Integer id);

    @Query("""
        SELECT CASE WHEN COUNT(h) > 0 THEN TRUE ELSE FALSE END
        FROM BookTransactionHistory h
        WHERE h.user.id = :userId
          AND h.book.id = :bookId
          AND h.returnApproved = false
    """)
    boolean isBookBorrowed(@Param("bookId") Integer bookId, @Param("userId") Integer userId);

    @Query("""
        SELECT transaction
        FROM BookTransactionHistory transaction
        WHERE transaction.user.id = :userId
        AND transaction.book.id = :bookId
        AND transaction.returned = false
        AND transaction.returnApproved = false
    """)
    Optional<BookTransactionHistory> findBookByBookIdAndByUserId(
            @Param("bookId") Integer bookId,
            @Param("userId") Integer userId
    );

    @Query("""
        SELECT history
        FROM BookTransactionHistory history
        WHERE history.book.createdBy = :userId
        AND history.book.id = :bookId
        AND history.returned = true
        AND history.returnApproved = false
    """)
    Optional<BookTransactionHistory> findReturnedBook(
            @Param("bookId") Integer bookId,
            @Param("userId") Integer userId
    );
}
