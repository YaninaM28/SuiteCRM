package dto;

import com.github.javafaker.Faker;
import enums.AccountType;
import enums.Industry;

public class AccountFactory {

    private static final Faker FAKER = new Faker();

    public static Account getAccount() {
        return new Account(FAKER.company().name(),
                FAKER.phoneNumber().cellPhone(),
                FAKER.phoneNumber().cellPhone(),
                FAKER.address().streetAddress(),
                FAKER.lorem().paragraph(),
                AccountType.INTEGRATOR.getValue(),
                Industry.ENERGY.getValue(),
                FAKER.internet().emailAddress()
        );
    }

    public static Account getAccount(AccountType type, Industry industry) {
        return new Account(
                FAKER.company().name(),
                FAKER.phoneNumber().cellPhone(),
                FAKER.phoneNumber().cellPhone(),
                FAKER.address().streetAddress(),
                FAKER.lorem().paragraph(),
                type.getValue(),
                industry.getValue(),
                FAKER.internet().emailAddress()
        );
    }
}