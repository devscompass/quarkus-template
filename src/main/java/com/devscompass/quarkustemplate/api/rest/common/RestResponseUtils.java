package com.devscompass.quarkustemplate.api.rest.common;

import com.devscompass.quarkustemplate.dto.error.ErrorResponse;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import org.jboss.resteasy.reactive.RestResponse;

public class RestResponseUtils {

  public static <T> RestResponse<T> handleSuccess(T obj) {
    return RestResponse.ok(obj);
  }

  public static <T> RestResponse<T> handleCreated(T obj, URI uri) {
    return RestResponse.ResponseBuilder.create(RestResponse.Status.CREATED, obj)
        .location(uri)
        .build();
  }

  public static <T> RestResponse<T> handleDeleted() {
    return RestResponse.noContent();
  }

  public static RestResponse<ErrorResponse> handleFailure(Response.Status status, String message) {
    return RestResponse.status(status, ErrorResponse.create(message));
  }
}
