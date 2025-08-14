package org.modular.implementation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.modular.domain.model.BookModel;
import org.modular.domain.repository.BookRepository;
import org.modular.usecase.FindBookUseCase;

@ApplicationScoped
public class FindBookUseCaseImpl implements FindBookUseCase {
    @Inject
    private BookRepository bookRepository;

    @Override
    public BookModel findBook(Long id) {
        return bookRepository.find(id);
    }
}
