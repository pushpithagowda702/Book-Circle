package com.bsn.circle.feedback;

import com.bsn.circle.book.Book;
import com.bsn.circle.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Feedback extends BaseEntity {

    private String comment;
    private Double note;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

}
