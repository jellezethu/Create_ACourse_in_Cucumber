package TestData;

import com.github.javafaker.Faker;

public class GenerateTestData {
    Faker faker = new Faker();

    String firstName = faker.name().firstName();
    String lastName = faker.name().lastName();
    int randomNumber = faker.random().nextInt(1000);
    String email = firstName + "." + lastName + randomNumber + "@gmail.com";
    String password = faker.internet().password(8, 20, true, true);
    String courseTitle = faker.educator().course();


}
