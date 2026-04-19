package tests;

import base.BaseTest;
import client.ApiClient;
import database.DBService;
import extent_report.ExtentFactory;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import model.CreateOrderRequest;
import model.OrderResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertNotNull;
import static utils.AssertionUtils.*;
import java.util.List;
import java.util.Map;

public class OrderAPITest extends BaseTest {
    int orderId = 0;
    @Test(priority = 0)
    public void createOrderTest() {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerName("John Doe");

        CreateOrderRequest.Item item = new CreateOrderRequest.Item();
        item.setName("Laptop");
        item.setQuantity(1);
        item.setPrice(1200.00);
        request.setItems(List.of(item));

        CreateOrderRequest.Payment payment = new CreateOrderRequest.Payment();
        payment.setMethod("CREDIT_CARD");
        payment.setPaid(true);
        request.setPayment(payment);

        Response create_order_response = ApiClient.post("/orders", request);
        JsonPath jsonPath = new JsonPath(create_order_response.asString());

        orderId = jsonPath.get("orderId");
        assertEquals(create_order_response.statusCode(),201, "Ststus code validation");
        assertEquals(jsonPath.get("status"),"CREATED1", "Status message validation");
        assertEquals(jsonPath.get("message"),"Order created successfully", "Status message validation");
    }

    @Test(priority = 1)
    public void getOrdersTest(){
        Response response = ApiClient.get("/orders");
        JsonPath jsonPath = new JsonPath(response.asString());
        int orders_size = jsonPath.getInt("orders.size()");
       assertTrue(orders_size>1, "orders size validation");
        System.out.println("total orders "+orders_size);
        //Add DB
    }

    @Test(priority = 2)
    public void getOrdertest() throws Exception {
        Response response = ApiClient.get("/orders/"+orderId);
        OrderResponse orderResponse = response.as(OrderResponse.class);
        assertEquals(orderResponse.getOrderId(), String.valueOf(orderId), "Order id validation");
        assertEquals(orderResponse.getStatus(), "CREATED", "Order Status validation");
        assertEquals(orderResponse.getCustomer().getName(), "John Doe", "Customer Name validation");
        assertTrue(orderResponse.getItems().size()>0, "items size validation");


        //DB validation
        List<Map<String, Object>> rows =
                DBService.query(
                        "mysql",
                        "demodb2",
                        "select * from category_table");

        System.out.println(rows);
        ExtentFactory.getInstance()
                .getExtent()
                .info("DB Result: " + rows.toString());
        //Add required assertions

        response.then().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("order-schema.json"));
    }

    @Test(priority = 3)
    public void updateOrdertest(){
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerName("John Doe");

        CreateOrderRequest.Item item = new CreateOrderRequest.Item();
        item.setName("Laptop");
        item.setQuantity(1);
        item.setPrice(1200.00);
        request.setItems(List.of(item));

        CreateOrderRequest.Payment payment = new CreateOrderRequest.Payment();
        payment.setMethod("CREDIT_CARD");
        payment.setPaid(true);
        request.setPayment(payment);

        Response create_order_response = ApiClient.put("/orders/"+orderId, request);
        JsonPath jsonPath = new JsonPath(create_order_response.asString());

        assertEquals(create_order_response.statusCode(),200, "Ststus code validation");
        assertEquals(jsonPath.get("orderId"),orderId, "Status message validation");
        assertEquals(jsonPath.get("status"),"UPDATED", "Status message validation");
        assertEquals(jsonPath.get("message"),"Order updated successfully", "Status message validation");
    }

    @Test(priority = 4)
    public void cancelOrderTest(){
        Response response = ApiClient.delete("/orders/"+orderId);
        JsonPath jsonPath = new JsonPath(response.asString());

        assertEquals(response.statusCode(),200, "Ststus code validation");
        assertEquals(jsonPath.get("orderId"),orderId, "Status message validation");
        assertEquals(jsonPath.get("status"),"CANCELLED", "Status message validation");
        assertEquals(jsonPath.get("message"),"Order cancelled successfully", "Status message validation");
    }

    


}
