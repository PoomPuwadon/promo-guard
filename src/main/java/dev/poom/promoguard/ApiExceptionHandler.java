package dev.poom.promoguard;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import dev.poom.promoguard.campaign.CampaignNotFoundException;
import dev.poom.promoguard.redemption.BudgetExhaustedException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Turns exceptions thrown by any controller into HTTP error responses.
 * Validation errors (@Valid) already become 400 without code here.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(CampaignNotFoundException.class)
    ProblemDetail notFound(CampaignNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(BudgetExhaustedException.class)
    ProblemDetail budgetExhausted(BudgetExhaustedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // A database rule was broken, e.g. the UNIQUE on campaign.code (code already exists).
    @ExceptionHandler(DataIntegrityViolationException.class)
    ProblemDetail conflict(DataIntegrityViolationException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Conflicts with existing data");
    }
}
