package org.modular.usecase;

import org.modular.domain.model.BookModel;

public interface FindBookUseCase {
    BookModel findBook(Long id);
}
