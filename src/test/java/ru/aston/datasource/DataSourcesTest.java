package ru.aston.datasource;

import org.junit.jupiter.api.Test;
import ru.aston.exception.DataLoadException;
import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;
import ru.aston.model.User;
import ru.aston.validation.UserValidator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DataSourcesTest {

    @Test
    void randomSourceReturnsCorrectType() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        assertEquals(DataSourceType.RANDOM, source.getType());
    }

    @Test
    void randomSourceThrowsDataLoadExceptionWhenLengthOutOfRange() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        assertThrows(DataLoadException.class, () -> source.load(0));
        assertThrows(DataLoadException.class, () -> source.load(-1));
        assertThrows(DataLoadException.class, () -> source.load(10_001));
    }

    @Test
    void randomSourceSupportsBoundaryLengths() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));

        LoadResult minResult = source.load(1);
        assertEquals(1, minResult.users().size());

        LoadResult maxResult = source.load(10_000);
        assertEquals(10_000, maxResult.users().size());
    }

    @Test
    void randomSourceCreatesValidUsersWithUniqueEmails() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        LoadResult result = source.load(50);

        assertNotNull(result);
        assertEquals(50, result.users().size());
        assertTrue(result.warnings().isEmpty());

        Set<String> emails = new HashSet<>();
        for (User user : result.users()) {
            assertDoesNotThrow(() -> UserValidator.validate(user));
            assertTrue(emails.add(user.getEmail()), "Найден дубликат email: " + user.getEmail());
        }
    }

    @Test
    void manualSourceReturnsCorrectType() {
        ManualUserDataSource source = createManualSource("");
        assertEquals(DataSourceType.MANUAL, source.getType());
    }

    @Test
    void manualSourceThrowsDataLoadExceptionWhenLengthOutOfRange() {
        ManualUserDataSource source = createManualSource("");
        assertThrows(DataLoadException.class, () -> source.load(0));
        assertThrows(DataLoadException.class, () -> source.load(-5));
        assertThrows(DataLoadException.class, () -> source.load(10_001));
    }

    @Test
    void manualSourceReturnsNullOnCancelCommand() {
        ManualUserDataSource source = createManualSource("exit\n");
        assertNull(source.load(2));
    }

    @Test
    void manualSourceReturnsNullOnUnexpectedEof() {
        String incompleteInput = "25\nАртур\n";
        ManualUserDataSource source = createManualSource(incompleteInput);
        assertNull(source.load(1));
    }

    @Test
    void manualSourceRetriesOnInvalidFieldsAndCreatesUser() {
        String inputWithMistakes = String.join("\n",
            "abc",
            "-10",
            "25",
            "   ",
            "Артур",
            "invalid-email",
            "artur@example.com"
        ) + "\n";

        ManualUserDataSource source = createManualSource(inputWithMistakes);
        LoadResult result = source.load(1);

        assertNotNull(result);
        assertEquals(1, result.users().size());
        assertEquals(25, result.users().get(0).getAge());
        assertEquals("Артур", result.users().get(0).getName());
        assertEquals("artur@example.com", result.users().get(0).getEmail());
    }

    @Test
    void manualSourceCreatesValidUsersFromInput() {
        String input = "25\nАртур\nartur@example.com\n30\nЕлена\nelena@example.com\n";
        ManualUserDataSource source = createManualSource(input);

        LoadResult result = source.load(2);
        assertNotNull(result);
        assertEquals(2, result.users().size());
        assertEquals("Артур", result.users().get(0).getName());
        assertEquals("Елена", result.users().get(1).getName());
    }

    private ManualUserDataSource createManualSource(String input) {
        Scanner scanner = new Scanner(
            new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
            StandardCharsets.UTF_8
        );
        PrintStream out = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        return new ManualUserDataSource(scanner, out);
    }
}
