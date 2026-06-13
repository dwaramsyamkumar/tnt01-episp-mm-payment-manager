package com.lbg.episp.payment.manager.config;

import com.fasterxml.jackson.core.JsonProcessingException;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.lbg.episp.payment.manager.enums.Brand;

import com.lbg.episp.payment.manager.constants.HeaderConstants;

import com.lbg.episp.payment.manager.exception.ErrorDetails;

import com.lbg.episp.payment.manager.constants.OpenApiConstants;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.parameters.Parameter;

import io.swagger.v3.oas.annotations.enums.ParameterIn;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.headers.Header;

import io.swagger.v3.oas.models.info.Contact;

import io.swagger.v3.oas.models.media.Content;

import io.swagger.v3.oas.models.media.StringSchema;

import io.swagger.v3.oas.models.responses.ApiResponse;

import io.swagger.v3.oas.models.responses.ApiResponses;

import io.swagger.v3.oas.models.security.SecurityRequirement;

import io.swagger.v3.oas.models.security.SecurityScheme;

import io.swagger.v3.oas.models.servers.Server;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springdoc.core.customizers.OpenApiCustomizer;

import org.springdoc.core.utils.SpringDocAnnotationsUtils;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.http.MediaType;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SwaggerConfiguration {

    @Value("${swaggerDocs.email}")
    private String contactEmail;

    @Value("${swaggerDocs.name}")
    private String contactName;

    @Value("${swaggerDocs.contextPath:}")
    private String contextPath;

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Bearer token for authorization")));
    }

    /*@Bean

public OperationCustomizer globalHeaders() {

return (Operation operation, HandlerMethod handlerMethod) -> {

operation

.addParametersItem(authorizationHeader())

.addParametersItem(brandHeader())

.addParametersItem(journeyIdHeader())

.addParametersItem(clientIdHeader())

.addParametersItem (correlationIDHeader());

I

return operation;

};

}*/

    @Bean
    public OpenApiCustomizer globalErrorResponses() {
        return openApi ->
                openApi.getPaths().values().stream()
                        .flatMap(pathItem -> pathItem.readOperations().stream())
                        .forEach(operation -> {
                            ApiResponses responses = operation.getResponses();
                            addErrorResponses(openApi, responses);
                            addResponseHeaders(responses);
                            openApi.setServers(servers());
                            openApi.getInfo().contact(contact());
                        });
    }

    private Contact contact() {
        Contact contact = new Contact();
        contact.setEmail(contactEmail);
        contact.setName(contactName);
        return contact;
    }

    private List<Server> servers() {
        Server bldEnv = new Server();
        bldEnv.setUrl("https://api.opb.ew2.tnt01-bld.oncp.dev" + contextPath);
        bldEnv.description("BLD Environment");
        Server intEnv = new Server();
        intEnv.setUrl("https://api.opb-int03.ew2.tnt01-int.oncp.group" + contextPath);
        intEnv.description("INT Environment");
        Server bldEnvNew = new Server();
        bldEnvNew.setUrl("https://atlas-bld-01-channel-api.lloydsbank.co.uk/ob/enterprise-pisp/v1/payment-manager" + contextPath);
        bldEnvNew.description("BLD Environment");
        Server int01Env = new Server();
        int01Env.setUrl("https://atlas-int-01-channel-api.lloydsbank.co.uk/ob/enterprise-pisp/v1/payment-manager" + contextPath);
        int01Env.description("INT01 Environment");
        Server preProdEnv = new Server();
        preProdEnv.setUrl("https://atlas-pre-01-channel-api.lloydsbank.co.uk/ob/enterprise-pisp/v1/payment-manager" + contextPath);
        preProdEnv.description("PREPROD Environment");
        Server prodEnv = new Server();
        prodEnv.setUrl("https://atlas-channel-api.lloydsbank.co.uk/ob/enterprise-pisp/v1/payment-manager" + contextPath);
        prodEnv.description("PROD Environment");
        return List.of(bldEnv, intEnv, bldEnvNew, int01Env, preProdEnv, prodEnv);
    }

    private void addResponseHeaders(ApiResponses responses) {
        responses.forEach(
                (s, apiResponse) ->
                        apiResponse
                                .addHeaderObject(
                                        HeaderConstants.ACCESS_CONTROL_ALLOW_ORIGIN,
                                        accessControlHeader())
                                .addHeaderObject(
                                        HeaderConstants.X_LBG_CORRELATION_ID, correlationIdHeader())
                                .addHeaderObject(
                                        HeaderConstants.X_CONTENT_TYPE_OPTIONS,
                                        contentTypeOptionsHeader())
                                .addHeaderObject(
                                        HeaderConstants.X_LBG_API_VERSION, apiVersionHeader()));
    }

    private void addErrorResponses(OpenAPI openApi, ApiResponses responses) {
        responses.addApiResponse("400", createApiResponse(openApi, "Bad Request", OpenApiConstants.BAD_REQUEST_EXAMPLE));
        responses.addApiResponse("401", createApiResponse(openApi, "Unauthorized", OpenApiConstants.UNAUTHORIZED));
        responses.addApiResponse("404", createApiResponse(openApi, "Not Found", OpenApiConstants.NOT_FOUND_EXAMPLE));
        responses.addApiResponse("405", createApiResponse(openApi, "Method Not Allowed", OpenApiConstants.METHOD_NOT_ALLOWED_EXAMPLE));
        responses.addApiResponse("406", createApiResponse(openApi, "Not Acceptable", OpenApiConstants.NOT_ACCEPTABLE_EXAMPLE));
        responses.addApiResponse("422", createApiResponse(openApi, "Validation Error", OpenApiConstants.VALIDATION_ERROR_EXAMPLE));
        responses.addApiResponse("429", createApiResponse(openApi, "Error response", OpenApiConstants.ERROR_RESPONSE_EXAMPLE));
        responses.addApiResponse("500", createApiResponse(openApi, "Internal Server Error", OpenApiConstants.INTERNAL_SERVER_ERROR_EXAMPLE));
        responses.addApiResponse("503", createApiResponse(openApi, "Service Unavailable", OpenApiConstants.SERVICE_UNAVAILABLE_EXAMPLE));
    }

    private ApiResponse createApiResponse(OpenAPI openApi, String description, String example) {

        var errorResponseSchema = SpringDocAnnotationsUtils.extractSchema(openApi.getComponents(), ErrorDetails.class, null, null, null);

        return new ApiResponse()
                .description(description)
                .content(new Content().addMediaType(MediaType.APPLICATION_JSON_VALUE, new io.swagger.v3.oas.models.media.MediaType().schema(errorResponseSchema).example(parseExample(example))));
    }

    private Object parseExample(String example) {
        try {
            return new ObjectMapper().readValue(example, Object.class);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to parse example JSON", e);
        }
    }

    private Header apiVersionHeader() {
        return new Header()
                .description("The version of the deployed API being called")
                .schema(new StringSchema().example("3.2.1"));
    }

    private Header contentTypeOptionsHeader() {
        return new Header()
                .description("This response header must always be returned and set to 'nosniff' to avoid mime sniffing")
                .schema(new StringSchema().pattern("^nosniff$").example("nosniff"));
    }

    private Header accessControlHeader() {
        return new Header()
                .description("A single origin, a URL, or host of the specific client (or browser) webpage that has queried for information")
                .schema(new StringSchema().pattern("^[^*]+$").example("https://lloydsbanking.com:8089/test/test"));
    }

    private static Header correlationIdHeader() {
        return new Header()
                .description("Unique ID to track the flow of how the request was handled by multiple services")
                .schema(new StringSchema().example("123e4567-e89b-12d3-a456-426614174000"));
    }

    private static StringSchema brandSchema() {
        return new StringSchema()._enum(Arrays.stream(Brand.values()).map(Enum::toString).toList());
    }

    private static Parameter journeyIdHeader() {
        return new Parameter()
                .in(ParameterIn.HEADER.toString())
                .schema(new StringSchema())
                .name(HeaderConstants.X_JOURNEY_ID)
                .description("Journey Identifier")
                .required(true)
                .example("32e945a7-991c-46ea-84ed");
    }

    private static Parameter brandHeader() {
        return new Parameter()
                .in(ParameterIn.HEADER.toString())
                .schema(brandSchema())
                .name(HeaderConstants.X_BRAND)
                .description("Brand Identifier")
                .required(true)
                .example(Brand.LYDS);
    }

    private static Parameter authorizationHeader() {
        return new Parameter()
                .in(ParameterIn.HEADER.toString())
                .schema(new StringSchema())
                .name(HeaderConstants.AUTHORIZATION)
                .description("Authorization bearer token")
                .required(true)
                .example("Cloud access token");
    }

    private static Parameter clientIdHeader() {
        return new Parameter()
                .in(ParameterIn.HEADER.toString())
                .schema(new StringSchema())
                .name(HeaderConstants.X_CLIENT_ID)
                .description("Client ID")
                .required(false)
                .example("client-123");
    }
    /*
    private static Parameter correlationIDHeader() {
        return new Parameter()
                .in(ParameterIn.HEADER.toString())
                .schema(new StringSchema())
                .name (HeaderConstants.X_LBG_CORRELATION_ID)
                .description("Correlation ID")
                .required(true)
                .example("123e4567-e89b-12d3-456-426614174000");
    }*/
}
