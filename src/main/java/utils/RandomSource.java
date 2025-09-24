package utils;
import com.github.javafaker.Faker;

import java.util.Random;

public class RandomSource {
    static Faker faker = new Faker();
    public static String fakerName() {

        String name = faker.name().fullName();
        return name;
    }

    public static String fakerEmail() {

        String email = faker.internet().emailAddress();
        return email;
    }

    public static String fakerPassword() {

        String password = faker.internet().password();
        return password;
    }

    public static String fakerFirstName() {

        String firstName = faker.name().firstName();
        return firstName;
    }
    public static String fakerLastName() {

        String lastName = faker.name().lastName();
        return lastName;
    }
    public static String fakerMobileNumber() {
        Random random = new Random();
        String[] prefixes = {"010", "011", "012", "015"};
        String prefix = prefixes[random.nextInt(prefixes.length)];
        StringBuilder number = new StringBuilder(prefix);
        for (int i = 0; i < 8; i++) {
            number.append(random.nextInt(10));
        }
        return number.toString();
    }
}



