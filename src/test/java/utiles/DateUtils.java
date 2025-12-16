package utils;

import com.github.javafaker.Faker;
import data.BirthDate;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateUtils {

    private static final Faker faker = new Faker(Locale.US);
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    public static BirthDate randomBirthDate(int minAge, int maxAge) {
        LocalDate date = faker.date()
                .birthday(minAge, maxAge)
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return new BirthDate(date.format(FORMAT));
    }
}
