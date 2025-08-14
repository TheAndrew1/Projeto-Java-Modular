package org.modular.implementation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.modular.domain.model.BookModel;
import org.modular.domain.repository.BookRepository;
import org.modular.usecase.RegisterBookUseCase;

@ApplicationScoped
public class RegisterBookUseCaseImpl implements RegisterBookUseCase {
    @Inject
    private BookRepository bookRepository;

    @Override
    public void registerBook(BookModel bookModel) {
        if(bookModel.getTitle() == null || bookModel.getTitle().isBlank()) {
            throw new RuntimeException("Sem título");
        }
        if(bookModel.getAuthor() == null || bookModel.getAuthor().isBlank()) {
            throw new RuntimeException("Sem autor");
        }
        if(bookModel.getPrice() == null) {
            throw new RuntimeException("Sem preço");
        }
        bookRepository.create(bookModel);
    }
}
