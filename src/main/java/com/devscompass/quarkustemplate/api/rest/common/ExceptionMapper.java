package com.devscompass.quarkustemplate.api.rest.common;

import com.devscompass.quarkustemplate.dto.error.ErrorResponse;
import com.devscompass.quarkustemplate.exceptions.ConflictException;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;
import org.hibernate.HibernateException;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.common.NotImplementedYet;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Provider
public class ExceptionMapper {

  private static final Logger LOG = LoggerFactory.getLogger(ExceptionMapper.class);

  @ServerExceptionMapper(NotFoundException.class)
  public RestResponse<ErrorResponse> handleNotFound(NotFoundException e) {
    return RestResponseUtils.handleFailure(Response.Status.NOT_FOUND, e.getMessage());
  }

  @ServerExceptionMapper(ConflictException.class)
  public RestResponse<ErrorResponse> handleConflict(ConflictException e) {
    return RestResponseUtils.handleFailure(Response.Status.CONFLICT, e.getMessage());
  }

  @ServerExceptionMapper({
    IllegalArgumentException.class,
    BadRequestException.class,
    HibernateException.class
  })
  public RestResponse<ErrorResponse> handleBadRequest(Throwable e) {
    return RestResponseUtils.handleFailure(Response.Status.BAD_REQUEST, e.getMessage());
  }

  @ServerExceptionMapper(NotAllowedException.class)
  public RestResponse<ErrorResponse> handleMethodNotAllowed(NotAllowedException e) {
    return RestResponseUtils.handleFailure(Response.Status.METHOD_NOT_ALLOWED, e.getMessage());
  }

  @ServerExceptionMapper(NotImplementedYet.class)
  public RestResponse<ErrorResponse> handleNotImplemented(NotImplementedYet e) {
    return RestResponseUtils.handleFailure(Response.Status.NOT_IMPLEMENTED, e.getMessage());
  }

  @ServerExceptionMapper(ClientWebApplicationException.class)
  public RestResponse<ErrorResponse> handleClientWebApplicationException(
      ClientWebApplicationException e) {
    LOG.error("handleClientWebApplicationException: ", e);
    int status = e.getResponse().getStatus();
    String raw = e.getResponse().readEntity(String.class);

    String message;
    try {
      JsonObject json = Json.decodeValue(raw, JsonObject.class);

      if (json.containsKey("error")) {
        try {
          message = json.getJsonObject("error").getString("message");
        } catch (Exception ex) {
          message = json.getString("error");
        }
      } else if (json.containsKey("message")) {
        message = json.getString("message");
      } else {
        message = raw;
      }
    } catch (Exception ex) {
      message = raw;
    }
    return RestResponseUtils.handleFailure(Response.Status.fromStatusCode(status), message);
  }

  @ServerExceptionMapper(Throwable.class)
  public RestResponse<ErrorResponse> handleServiceUnavailable(Throwable e) {
    LOG.error("Unexpected error: ", e);
    return RestResponseUtils.handleFailure(Response.Status.SERVICE_UNAVAILABLE, e.getMessage());
  }
}
