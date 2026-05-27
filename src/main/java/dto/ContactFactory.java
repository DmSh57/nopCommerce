package dto;

import com.github.javafaker.Faker;

public class ContactFactory {

    public static Contact getContact(String email) {
        Faker faker = new Faker();
        return new Contact(faker.name().firstName(), faker.name().lastName(), faker.job().title(),
                faker.phoneNumber().phoneNumber(), faker.commerce().department(), faker.phoneNumber().phoneNumber(),
                email, faker.phoneNumber().phoneNumber());
    }
}




