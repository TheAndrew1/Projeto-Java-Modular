package org.modular.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.modular.domain.model.BookModel;
import org.modular.usecase.RegisterBookUseCase;

@Path("/book")
public class registerBookController {
    @Inject
    private RegisterBookUseCase registerBookUseCase;

    @POST
    public Response registerBook(BookModel book) {
        registerBookUseCase.registerBook(book);
        return Response.ok().build();
    }
}
