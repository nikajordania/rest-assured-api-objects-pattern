package api.client;

import data.model.request.UserRequest;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class UserApi extends BaseApi {

    public Response createUser(UserRequest user) {
        return given()
                .spec(REQ_SPEC)
                .body(user)
                .when()
                .post("/user");
    }

    public Response createUsersWithList(List<UserRequest> users) {
        return given()
                .spec(REQ_SPEC)
                .body(users)
                .when()
                .post("/user/createWithList");
    }

    public Response loginUser(String username, String password) {
        return given()
                .spec(REQ_SPEC)
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get("/user/login");
    }

    public Response logoutUser() {
        return given()
                .spec(REQ_SPEC)
                .when()
                .get("/user/logout");
    }

    public Response getUser(String username) {
        return given()
                .spec(REQ_SPEC)
                .when()
                .pathParam("username", username)
                .get("/user/{username}");
    }

    public Response updateUser(String username, UserRequest user) {
        return given()
                .spec(REQ_SPEC)
                .body(user)
                .when()
                .pathParam("username", username)
                .put("/user/{username}");
    }

    public Response deleteUser(String username) {
        return given()
                .spec(REQ_SPEC)
                .when()
                .pathParam("username", username)
                .delete("/user/{username}");
    }
}
