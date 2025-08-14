package org.modular.domain.repository;

import org.modular.domain.model.BookModel;

public interface BookRepository {
    BookModel find(Long id);

    void create(BookModel book);
}
