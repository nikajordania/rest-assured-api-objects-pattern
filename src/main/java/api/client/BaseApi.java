package api.client;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

public abstract class BaseApi {

    public static final String version = "/v2";

    public static final RequestSpecification REQ_SPEC = new RequestSpecBuilder()
            .setBaseUri("https://petstore.swagger.io")
            .setBasePath(version)
            .addHeader("api_key", "special-key")
            .setContentType("application/json")
            .log(LogDetail.ALL) // Log all request details
            .build()
            .filters(new ResponseLoggingFilter()); // Log response details
}
