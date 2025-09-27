package steps;

import api.client.UserApi;
import data.model.request.UserRequest;
import data.model.response.UserCreationResponse;
import data.model.response.UserResponse;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import utils.ThreadUtils;


public class UserSteps {

    private final UserApi userApi = new UserApi();

    public UserCreationResponse createUser(UserRequest user) {
        Response res = userApi.createUser(user)
                .then().statusCode(200)
                .log().all().extract().response();

        ThreadUtils.sleep(3000);

        return res.as(UserCreationResponse.class);
    }

    public void createUsersWithList(UserRequest... users) {
        Response resp = userApi.createUsersWithList(java.util.Arrays.asList(users));
        resp.then().statusCode(200);
    }

    public void login(String username, String password) {
        Response resp = userApi.loginUser(username, password);
        resp.then().statusCode(200)
                .body("message", Matchers.containsString("logged in user session"));
    }

    public void logout() {
        Response resp = userApi.logoutUser();
        resp.then().statusCode(200);
    }

    public void checkUserNotExists(String username) {
        Response resp = userApi.getUser(username);
        resp.then().statusCode(404);
    }

    public UserResponse getUser(String username) {
        Response resp = userApi.getUser(username);
        resp.then().statusCode(200);
        return resp.as(UserResponse.class);
    }

    public void updateUser(String username, UserRequest user) {
        Response resp = userApi.updateUser(username, user);
        resp.then().statusCode(200);

        ThreadUtils.sleep(3000);
    }

    public void deleteUser(String username) {
        Response resp = userApi.deleteUser(username);
        resp.then().statusCode(200);
    }
}
