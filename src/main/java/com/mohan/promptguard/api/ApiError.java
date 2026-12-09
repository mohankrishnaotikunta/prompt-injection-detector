package com.mohan.promptguard.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;

/** The one error shape every non-2xx response uses. */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiError(Instant timestamp, int status, String error, String message, String path, List<FieldIssue> details) {

    public record FieldIssue(String field, String message) {
    }
}
