package org.modular.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.modular.domain.model.BookModel;
import org.modular.domain.repository.BookRepository;
import org.modular.persistence.entity.BookEntity;

@ApplicationScoped
public class BookRepositoryImpl implements BookRepository, PanacheRepository<BookEntity> {
    @Override
    public BookModel find(Long id) {
        BookEntity book = findById(id);
        return new BookModel(book.getId(), book.getTitle(), book.getAuthor(), book.getPrice());
    }

    @Transactional
    @Override
    public void create(BookModel book) {
        persist(new BookEntity(book.getTitle(), book.getAuthor(), book.getPrice()));
    }
}
