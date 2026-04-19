package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import extent_report.ExtentFactory;
import extent_report.ExtentManager;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExtentRestAssuredFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        // Log Request
        ExtentFactory.getInstance().getExtent().info(("REQUEST:"));
        ExtentFactory.getInstance().getExtent().info(requestSpec.getMethod() + " " + requestSpec.getURI());

        if (requestSpec.getBody() != null) {
            ExtentFactory.getInstance().getExtent().info("Request Body:\n" + requestSpec.getBody());
        }
        //headers. cookies can also be logged
        //for sensitive data, masking can be done here

        // Execute request
        Response response = ctx.next(requestSpec, responseSpec);

        // Log Response
        ExtentFactory.getInstance().getExtent().info("RESPONSE:");
        ExtentFactory.getInstance().getExtent().info("Status Code: " + response.getStatusCode());
        ExtentFactory.getInstance().getExtent().info("Response Body:\n" + response.getBody().asPrettyString());

        return response;
    }


}
