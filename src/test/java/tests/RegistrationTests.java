package tests;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Locale;

import utiles.randomUtiles;

public class RegistrationTests extends TestBase {




    @Test
    void successfulRegistrationTest() {

        Faker faker = new Faker(new Locale("en", "US"));

        String email = faker.name().username() + faker.number().digits(3) + "@test.com";
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String address = faker.address().streetAddress();
        String gender = randomUtiles.getRandomGender();
        String state = randomUtiles.getRandomState();
        String city  = randomUtiles.getRandomCity(state);
        String phoneNumber = faker.phoneNumber().subscriberNumber(10);
        LocalDate birthday = randomUtiles.DateUtils.randomBirthday(18, 60);










        registrationPage.openPage()
                        .setFirstName(firstName)
                        .setLastName(lastName)
                        .setEmail(email)
                        .setGender(gender)
                        .setNumber(phoneNumber)
                        .setDateOfBirth(birthDate.month, birthDate.day, birthDate.year)
                        .setSubject("Math")
                        .setHobbies("Sports")
                        .uploadingPicture("img/img06.jpg")
                        .setAddress(address)
                        .setState(state)
                        .setCity(city)
                        .submit();


        registrationPage.checkResult("Student Name", "Joseph Arrington")
                        .checkResult("Student Email", "Arrington")
                        .checkModalDialog("Thanks for submitting the form");










    }
}
