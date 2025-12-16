package data;

import com.github.javafaker.Faker;

import java.util.Locale;

public class TestDataFactory {

    private static final Faker faker = new Faker(new Locale("en", "US"));

    private static final String[] MONTHS = {
            "January","February","March","April","May","June",
            "July","August","September","October","November","December"
    };

    public static BirthDate randomBirthDate() {
        String year = String.valueOf(faker.number().numberBetween(1960, 2006));
        String day = String.valueOf(faker.number().numberBetween(1, 28));
        String month = MONTHS[faker.random().nextInt(MONTHS.length)];

        return new BirthDate(day, month, year);
    }
}
