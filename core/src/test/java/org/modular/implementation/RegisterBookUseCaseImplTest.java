package org.modular.implementation;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.modular.domain.model.BookModel;
import org.modular.domain.repository.BookRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

@QuarkusTest
public class RegisterBookUseCaseImplTest {
    @Inject
    RegisterBookUseCaseImpl registerBookUseCase;

    @InjectMock
    BookRepository bookRepository;

    @Test
    @DisplayName("Cadastrar livro com sucesso")
    public void registerBookTest() {
        BookModel book = new BookModel("Livro", "Autor", BigDecimal.valueOf(15));

        assertDoesNotThrow(() -> registerBookUseCase.registerBook(book));

        verify(bookRepository, times(1)).create(book);
    }

    @Test
    @DisplayName("Não cadastra livro sem título")
    public void bookWithoutTitleTest() {
        BookModel book = new BookModel("", "Autor", BigDecimal.valueOf(15));

        Exception exception = assertThrows(RuntimeException.class, () -> registerBookUseCase.registerBook(book));

        assertEquals(exception.getMessage(), "Sem título");
        verify(bookRepository, times(0)).create(book);
    }
}
