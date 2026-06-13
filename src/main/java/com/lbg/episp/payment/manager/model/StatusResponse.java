
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data

@Builder

@NoArgsConstructor

@AllArgsConstructor

public class StatusResponse<T> {

private boolean success;

private String message;

private PaymentRequestCreatedTransfers paymentRequestCreatedTransfers;

private String error;

private String errorReason;

private String trackingId;

}