package api.tests;


import com.github.javafaker.Faker;
import data.model.request.UserRequest;
import data.model.response.UserResponse;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import steps.UserSteps;

import static org.hamcrest.MatcherAssert.assertThat;


public class UserTests {
    private static final Faker faker = new Faker();
    private final UserSteps userSteps = new UserSteps();

    @Test
    public void testCreateGetUpdateDeleteUser() {
        UserRequest user = new UserRequest();
        user.setId(faker.number().randomNumber());
        user.setUsername(faker.name().username());
        user.setFirstName(faker.name().firstName());
        user.setLastName(faker.name().lastName());
        user.setEmail(faker.internet().emailAddress());
        user.setPassword(faker.internet().password(6, 12));
        user.setPhone(faker.phoneNumber().cellPhone());
        user.setUserStatus(1);
        // Create
        userSteps.createUser(user);

        // Get
        UserResponse fetched = userSteps.getUser(user.getUsername());
        assertThat(fetched.getEmail(), Matchers.equalTo(user.getEmail()));

        // Update
        user.setFirstName("Updated");
        userSteps.updateUser(user.getUsername(), user);

        UserResponse updated = userSteps.getUser(user.getUsername());
        assertThat(updated.getFirstName(), Matchers.equalTo("Updated"));

        // Delete
        userSteps.deleteUser(user.getUsername());

        // Verify Deletion
        userSteps.checkUserNotExists(user.getUsername());
    }

    @Test
    public void testCreateUsersWithListAndLoginLogout() {
        UserRequest u1 = new UserRequest(2L, "john01", "John", "Doe", "john@example.com", "secret", "12345", 1);
        UserRequest u2 = new UserRequest(3L, "mary01", "Mary", "Jane", "mary@example.com", "password", "67890", 1);

        // Create list of users
        userSteps.createUsersWithList(u1, u2);

        // Login
        userSteps.login(u1.getUsername(), u1.getPassword());

        // Logout
        userSteps.logout();
    }
}
