package airhacks.ebank.accounting.control;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import airhacks.ebank.accounting.entity.Account;

class AccountOpeningTest {

    @ParameterizedTest(name = "{0}: {1}")
    @MethodSource("initialBalances")
    @DisplayName("R1: create an account")
    void isValidForCreation(String requirement, String initialBalance, boolean expected) {
        var account = new Account("42", new BigDecimal(initialBalance));
        var actual = new AccountOpening().isValidForCreation(account);
        assertThat(actual).as(requirement).isEqualTo(expected);
    }

    static Stream<Arguments> initialBalances() {
        return Stream.of(
                arguments("R1.1", "0.50", true),
                arguments("R1.1", "999.99", true),
                arguments("R1.2", "0.00", false),
                arguments("R1.2", "-1", false),
                arguments("R1.3", "1000", false),
                arguments("R1.3", "4294967301", false));
    }
}
