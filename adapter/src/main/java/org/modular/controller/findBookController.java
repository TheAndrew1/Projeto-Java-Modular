package org.modular.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestQuery;
import org.modular.usecase.FindBookUseCase;

@Path("/book")
public class findBookController {
    @Inject
    private FindBookUseCase findBookUseCase;

    @GET
    public Response findBook(@RestQuery Long id) {
        return Response.ok(findBookUseCase.findBook(id)).build();
    }
}
