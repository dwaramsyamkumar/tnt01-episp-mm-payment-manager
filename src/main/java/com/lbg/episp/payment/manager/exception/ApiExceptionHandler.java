package com.lbg.episp.payment.manager.exception;

import com.lbg.episp.payment.manager.constants.PaymentManagerServiceApiConstants;
import com.lbg.episp.payment.manager.enums.JourneyId;
import com.lbg.episp.payment.manager.service.AuditService;

import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
/*
 **
 * Handler for exceptions thrown by Services. Currently, handles:
 * <ul>
 * <li>MethodArgument NotValidException</li>
 * <li>ConstraintViolationException</li>
 * <li>Exception</li>
 * <li>CircuitBreakerOpenException</li>
 * <li>UnprocessableEntityException</li>
 * <li>HttpMessage NotReadableException</li>
 * <li>NoResource FoundException</li>
 * <li>PaymentNotFoundException</li>
 * <li>NotFoundException</li>
 * <li>HttpMediaTypeException</li>
 * <li>HttpMediaTypeNotAcceptableException</li>
 * <li>InfrastructureServiceException</li>
 *<li>MissingRequestHeaderException</li>
 *<li>MethodArgument TypeMismatchException</li>
 *<li>HttpRequestMethodNot SupportedException</li>
 *<li>PaymentManagerServiceSecurityException</li>
 *<li>RateLimitExceededException</li>
 *<li>PaymentsManagerException</li>
 *</ul>
 *by wrapping exception details into a {@link StatusCodeDetails} object.
 */

@ControllerAdvice
public class ApiExceptionHandler {

    @Resource
    Set<String> mandatoryHeaders;

    @Resource
    private Map<String, StatusCodeDetails> errorMap;

    @Autowired
    private AuditService auditService;

    /**
     * Handles {@link MethodArgumentNotValidException}.
     *
     * @param exception
     * @param request   web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails} and
     * {@link HttpStatus}
     */

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> handleValidationException(final MethodArgumentNotValidException exception,
                                                                  final WebRequest request) {

        String errorMessage = exception.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.joining(", "));

        boolean hasRedirectUriError = exception.getBindingResult().getFieldErrors().stream()
                .anyMatch(fieldError -> "redirectUri" .equals(fieldError.getField()));

        if (hasRedirectUriError) {
            StatusCodeDetails redirectUriError = buildError(
                    PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01,
                    "Invalid Request",
                    errorMessage
            );
            final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                    .httpCode(HttpStatus.BAD_REQUEST.value())
                    .httpMessage(HttpStatus.BAD_REQUEST.getReasonPhrase())
                    .errors(Collections.singletonList(redirectUriError))
                    .build();
            return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
        }
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01).setMessage(errorMessage);
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.UNPROCESSABLE_ENTITY.value())
                .httpMessage(HttpStatus.UNPROCESSABLE_ENTITY.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    /*
     * Handles {@link ConstraintViolationException}.
     *
     * @param exception
     * @param request web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDetails> handleConstraintViolationException(
            final ConstraintViolationException exception, final WebRequest request) {
        String errorMessage = exception.getConstraintViolations().stream()
                .map(violation -> violation.getPropertyPath() + ":" + violation.getMessage())
                .collect(Collectors.joining(", "));
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01).setMessage(errorMessage);

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.UNPROCESSABLE_ENTITY.value())
                .httpMessage(HttpStatus.UNPROCESSABLE_ENTITY.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(InvalidHeaderException.class)
    public ResponseEntity<ErrorDetails> handleInvalidHeaderException(
            final InvalidHeaderException exception, final WebRequest request) {
        StatusCodeDetails invalidHeaderError = buildError(
                PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01,
                "Invalid Request",
                exception.getMessage()
        );

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.BAD_REQUEST.value())
                .httpMessage(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .errors(Collections.singletonList(invalidHeaderError))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles {@link Exception}.
     *
     * @param exception
     * @param request   web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails) and
     * {@link HttpStatus)
     */

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> defaultErrorHandler(final Exception exception, final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_500_01).setMessage(exception.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .httpMessage(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_500_01))).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handles {@link CircuitBreakerOpenException}.
     *
     * @param exception
     * @param request   web request {@link WebRequest]
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */

    @ExceptionHandler(CircuitBreakerOpenException.class)
    public ResponseEntity<ErrorDetails> handleCircuitBreakerOpenException(
            final CircuitBreakerOpenException exception, final WebRequest request) {
        String errorMessage = (exception.getMessage() == null || exception.getMessage().isEmpty())
                ? "The downstream service is currently unavailable. Please try again later."
                : exception.getMessage();
        StatusCodeDetails statusCodeDetails = errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_503_01);
        if (statusCodeDetails == null) {
            statusCodeDetails = new StatusCodeDetails(PaymentManagerServiceApiConstants.EPISP_API_ERR_503_01, "Service Unavailable", "Default error message");
        }
        statusCodeDetails.setMessage(errorMessage);

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.SERVICE_UNAVAILABLE.value())
                .httpMessage(HttpStatus.SERVICE_UNAVAILABLE.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_503_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.SERVICE_UNAVAILABLE);
    }

    /**
     * Handles {@link UnprocessableEntityException}.
     *
     * @param request web request {@link WebRequest]
     * @return Brapped (@link ResponseEntity) with (@link StatusCodeDetails) and
     * (@link HttpStatus)
     * @paran exception
     */

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<ErrorDetails> handleUnprocessableEntityException(
            final UnprocessableEntityException exception, final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01).setMessage(exception.getMessage());

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.UNPROCESSABLE_ENTITY.value())
                .httpMessage(HttpStatus.UNPROCESSABLE_ENTITY.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    /**
     * Handles {@link HttpMessageNotReadableException}.
     *
     * @param exception
     * @param request   web request {@link WebRequest]
     * @return Wrapped (@link ResponseEntity) with {@link StatusCodeDetails) and
     * {@link HttpStatus)
     */

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDetails> handleHttpMessageNotReadableException(
            final HttpMessageNotReadableException exception, final WebRequest request) {
        String errorMessage = (exception.getCause() != null
                && exception.getCause().getCause() != null
                && exception.getCause().getCause().getMessage() != null)
                ? exception.getCause().getCause().getMessage()
                : exception.getMessage();
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01).setMessage(errorMessage);
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.UNPROCESSABLE_ENTITY.value())
                .httpMessage(HttpStatus.UNPROCESSABLE_ENTITY.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_422_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.UNPROCESSABLE_ENTITY);
    }
    /*
     * Handles {@link NoHandlerFoundException}.
     *@param exception
     * @param request web request (@link WebRequest]
     * @return Wrapped {@link ResponseEntity) with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorDetails> resolveNoHandlerException(final NoResourceFoundException exception,
                                                                  final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01).setMessage(exception.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.NOT_FOUND.value())
                .httpMessage(HttpStatus.NOT_FOUND.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01))).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<ErrorDetails> resolvePaymentNotFoundException(final PaymentNotFoundException exception,
                                                                        final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01).setMessage(exception.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.NOT_FOUND.value())
                .httpMessage(HttpStatus.NOT_FOUND.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorDetails> resolvePaymentNotFoundException(final PaymentNotFoundException exception,
                                                                        final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01)
                .setMessage(exception.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.NOT_FOUND.value())
                .httpMessage(HttpStatus.NOT_FOUND.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_404_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpMediaTypeException.class)
    public ResponseEntity<ErrorDetails> resolveHttpMediaTypeException(
            final HttpMediaTypeException exception,
            final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_406_01).setMessage(exception.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.NOT_ACCEPTABLE.value())
                .httpMessage(HttpStatus.NOT_ACCEPTABLE.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_406_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public ResponseEntity<ErrorDetails> resolveHttpMediaTypeException(final HttpMediaTypeNotAcceptableException exception,
                                                                      final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_406_01).setMessage(exception.getMessage());

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.NOT_ACCEPTABLE.value())
                .httpMessage(HttpStatus.NOT_ACCEPTABLE.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_406_01))).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_ACCEPTABLE);
    }

    /**
     * Handles {@link InfrastructureServiceException}.
     *
     * @param infrastructureServiceException
     * @param request                        web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity) with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */

    @ExceptionHandler(InfrastructureServiceException.class)
    public ResponseEntity<ErrorDetails> handleInfrastructureServiceException(
            final InfrastructureServiceException infrastructureServiceException, final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_503_01).setMessage(infrastructureServiceException.getMessage());

        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .httpMessage(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .errors(infrastructureServiceException.getconfig()).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handles {@link MissingRequestHeaderException}.
     *
     * @param missingRequestHeaderException
     * @param request                       web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails} and
     * {@link HttpStatus}
     */

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ErrorDetails> handleMissingRequestHeaderException(
            MissingRequestHeaderException missingRequestHeaderException, WebRequest request) {
        Set<String> availableHeaders = StreamSupport
                .stream(Spliterators.spliteratorUnknownSize(request.getHeaderNames(), Spliterator.ORDERED), false)
                .map(String::toLowerCase).collect(Collectors.toSet());
        Set<String> normalizedMandatoryHeaders = mandatoryHeaders.stream()
                .map(String::toLowerCase) // Normalize to lowercase
                .collect(Collectors.toSet());
        Set<String> requestHeaderCopy = new HashSet<>(normalizedMandatoryHeaders);
        requestHeaderCopy.removeAll(availableHeaders);
        List<StatusCodeDetails> config = new ArrayList<>();
        requestHeaderCopy.forEach(violation -> config.add(new StatusCodeDetails(PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01, "Invalid Request",
                String.format("Required header: %s not present in the request", violation))));
        ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder().httpCode(HttpStatus.BAD_REQUEST.value())
                .httpMessage(HttpStatus.BAD_REQUEST.getReasonPhrase()).errors(config).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDetails> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException exception, WebRequest request) {
        if (exception.getRequiredType() == JourneyId.class && exception.getValue() != null) {
            String errorMessage = String.format("Journey id not registered, contact money movement team",
                    exception.getValue(), exception.getName(), exception.getRequiredType().getSimpleName());
            errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01).setMessage(errorMessage);
        } else {
            errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01).setMessage(
                    String.format("Invalid value '%s' for parameter '%s'.",
                            exception.getValue(), exception.getName()));
        }
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.BAD_REQUEST.value())
                .httpñessage(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_400_01)))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }
            /*
*Handles(@link HttpRequesthethod lot SupportedException).
            @paran method Not SupportedException
*@param request web request {
                @link WebRequest]
* @return Wrapped {
                    @link ResponseEntity)with {
                        @link StatusCodeDetails)and
                                * {@link HttpStatus)
*/

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorDetails> handleHttpRequestMethodNotSupportedException(
            final HttpRequestMethodNotSupportedException methodNotSupportedException,
            final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_405_01).setMessage(methodNotSupportedException.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.METHOD_NOT_ALLOWED.value())
                .httpMessage(HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_405_01))).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.METHOD_NOT_ALLOWED);
    }

    /**
     * Handles {@link PaymentManagerServiceSecurityException}.
     *
     * @param paymentManagerServiceSecurityException
     * @param request                                web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */
    @ExceptionHandler(PaymentManagerServiceSecurityException.class)
    public ResponseEntity<ErrorDetails> handleUserAuthorizationException(
            final PaymentManagerServiceSecurityException paymentManagerServiceSecurityException,
            final WebRequest request) {
        errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_403_01).setMessage(paymentManagerServiceSecurityException.getMessage());
        final ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder().httpCode(HttpStatus.FORBIDDEN.value())
                .httpMessage(HttpStatus.FORBIDDEN.getReasonPhrase())
                .errors(Collections.singletonList(errorMap.get(PaymentManagerServiceApiConstants.EPISP_API_ERR_403_01))).build();
        return new ResponseEntity<>(errorDetails, HttpStatus.FORBIDDEN);
    }

    /**
     * Handles {@link RateLimitExceededException}.
     *
     * @param exception
     * @param request   web request {@link WebRequest}
     * @return Wrapped {@link ResponseEntity} with {@link StatusCodeDetails) and
     * {@link HttpStatus}
     */
    @ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<ErrorDetails> handleRateLimitExceededException(
            RateLimitExceededException exception, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(HttpStatus.TOO_MANY_REQUESTS.value())
                .httpMessage(HttpStatus.TOO_MANY_REQUESTS.getReasonPhrase())
                .errors(Collections.singletonList(new StatusCodeDetails(PaymentManagerServiceApiConstants.EPISP_API_ERR_429_01, "Rate Limit Exceeded", exception.getMessage())))
                .build();
        return new ResponseEntity<>(errorDetails, HttpStatus.TOO_MANY_REQUESTS);
    }

    @ExceptionHandler(PaymentsManagerException.class)
    public ResponseEntity<ErrorDetails> handlePaymentsManagerException(PaymentsManagerException ex) {
        ErrorDetails errorDetails = new ErrorDetails.ErrorDetailsBuilder()
                .httpCode(ex.getHttpStatus().value())
                .httpMessage(ex.getHttpStatus().getReasonPhrase())
                .errors(Collections.singletonList(new StatusCodeDetails(ex.getCode(), ex.getHttpStatus().name(), ex.getMessage())))
                .build();
        return new ResponseEntity<>(errorDetails, ex.getHttpStatus());
    }

    private StatusCodeDetails buildError(String errorCode, String fallbackReasonCode, String message) {
        StatusCodeDetails template = errorMap.get(errorCode);
        String reasonCode = template != null ? template.getReasonCode() : fallbackReasonCode;
        return new StatusCodeDetails(errorCode, reasonCode, message);
    }

}