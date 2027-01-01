package com.devscompass.quarkustemplate.api.rest.note;

import com.devscompass.quarkustemplate.api.rest.common.RestResponseUtils;
import com.devscompass.quarkustemplate.dto.note.NoteCreateDTO;
import com.devscompass.quarkustemplate.dto.note.NoteDTO;
import com.devscompass.quarkustemplate.dto.note.NoteSummaryDTO;
import com.devscompass.quarkustemplate.dto.note.NoteUpdateDTO;
import com.devscompass.quarkustemplate.service.note.NoteService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriInfo;
import java.util.List;
import org.jboss.resteasy.reactive.RestResponse;

@Path("/v1/note")
public class NoteResource {

  private final NoteService service;
  private final UriInfo uriInfo;

  @Inject
  public NoteResource(NoteService service, UriInfo uriInfo) {
    this.service = service;
    this.uriInfo = uriInfo;
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Uni<RestResponse<List<NoteSummaryDTO>>> listNotes() {
    return service.listNotes().map(RestResponseUtils::handleSuccess);
  }

  @GET
  @Path("/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Uni<RestResponse<NoteDTO>> getNoteById(@PathParam("id") String id) {
    return service.getNoteById(id).map(RestResponseUtils::handleSuccess);
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Uni<RestResponse<NoteDTO>> createNote(NoteCreateDTO dto) {
    return service
        .createNote(dto)
        .map(
            res ->
                RestResponseUtils.handleCreated(
                    res, uriInfo.getRequestUriBuilder().path(res.id()).build()));
  }

  @PATCH
  @Path("/{id}")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Uni<RestResponse<NoteDTO>> updateNote(@PathParam("id") String id, NoteUpdateDTO dto) {
    return service.updateNote(id, dto).map(RestResponseUtils::handleSuccess);
  }

  @DELETE
  @Path("/{id}")
  public Uni<RestResponse<Void>> deleteNote(@PathParam("id") String id) {
    return service.deleteNote(id).map(ignored -> RestResponseUtils.handleDeleted());
  }
}
