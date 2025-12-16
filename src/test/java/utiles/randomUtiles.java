package utiles;

import com.github.javafaker.Faker;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class randomUtiles {

    public static void  main(String[] args){
        System.out.println(getRandomString(10));
        System.out.println(getRandomAddress());
        System.out.println(getRandomEmail());
        System.out.println(getRandomInt(111, 99999999));
        System.out.println(getRandomPhone());
        System.out.println(getRandomGender());
    }

    public static String getRandomString(int len) {
        String AB = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String BA = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        SecureRandom rnd = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++)
            sb.append(AB.charAt(rnd.nextInt(AB.length())));
        return sb.toString();
    }

    public static String getRandomEmail() {
        return getRandomString(10) + "@qa.guru";
    }

    public static String getRandomAddress() {
        return getRandomString(10) + " " + getRandomString(10);
    }

    public static int getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
    public static String getRandomPhone() {
        return String.format("+%s (%s) %s-%s-%s",
                getRandomInt(1, 9),
                getRandomInt(111, 999),
                getRandomInt(111, 999),
                getRandomInt(11, 99),
                getRandomInt(11, 99)
        );
    }

    public static String getRandomGender(){
     String[] genders = {"Male", "Female", "Other"};
     return getRandomItemFromArray(genders);
    }

    public static String getRandomItemFromArray(String[] array){
        int index = getRandomInt(0, array.length - 1);
        return array[index];
    }

    public static final Map<String, List<String>> STATE_CITY_MAP = Map.of(
            "NCR", List.of("Delhi", "Gurgaon", "Noida"),
            "Uttar Pradesh", List.of("Agra", "Lucknow", "Merrut"),
            "Haryana", List.of("Karnal", "Panipat"),
            "Rajasthan", List.of("Jaipur", "Jaiselmer")
    );

    public static String getRandomState() {
        List<String> states = new ArrayList<>(STATE_CITY_MAP.keySet());
        return states.get(ThreadLocalRandom.current().nextInt(states.size()));
    }

    public static String getRandomCity(String state) {
        List<String> cities = STATE_CITY_MAP.get(state);
        return cities.get(ThreadLocalRandom.current().nextInt(cities.size()));
    }

    public static class DateUtils {

        public static LocalDate randomBirthday(int minAge, int maxAge) {
            return new Faker().date()
                    .birthday(minAge, maxAge)
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
        }
    }




}
