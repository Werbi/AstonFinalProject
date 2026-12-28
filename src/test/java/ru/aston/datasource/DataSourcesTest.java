package ru.aston.datasource;

import org.junit.jupiter.api.Test;
import ru.aston.exception.ValidationException;
import ru.aston.io.LoadResult;
import ru.aston.model.DataSourceType;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class DataSourcesTest {

    @Test
    void randomSourceReturnsCorrectType() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        assertEquals(DataSourceType.RANDOM, source.getType());
    }

    @Test
    void randomSourceThrowsWhenLengthOutOfRange() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        assertThrows(ValidationException.class, () -> source.load(0));
        assertThrows(ValidationException.class, () -> source.load(10_001));
    }

    @Test
    void randomSourceCreatesRequestedNumberOfUsers() {
        RandomUserDataSource source = new RandomUserDataSource(new Random(42));
        LoadResult result = source.load(5);
        assertNotNull(result);
        assertEquals(5, result.users().size());
        assertTrue(result.warnings().isEmpty());
    }

    @Test
    void manualSourceReturnsCorrectType() {
        Scanner scanner = new Scanner(new ByteArrayInputStream(new byte[0]), StandardCharsets.UTF_8);
        PrintStream out = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        ManualUserDataSource source = new ManualUserDataSource(scanner, out);
        assertEquals(DataSourceType.MANUAL, source.getType());
    }

    @Test
    void manualSourceThrowsWhenLengthOutOfRange() {
        Scanner scanner = new Scanner(new ByteArrayInputStream(new byte[0]), StandardCharsets.UTF_8);
        PrintStream out = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        ManualUserDataSource source = new ManualUserDataSource(scanner, out);
        assertThrows(ValidationException.class, () -> source.load(0));
        assertThrows(ValidationException.class, () -> source.load(-5));
        assertThrows(ValidationException.class, () -> source.load(10_001));
    }

    @Test
    void manualSourceReturnsNullOnCancelCommand() {
        String input = "exit\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        PrintStream out = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        ManualUserDataSource source = new ManualUserDataSource(scanner, out);

        assertNull(source.load(2));
    }

    @Test
    void manualSourceCreatesValidUsersFromInput() {
        String input = "25\nАртур\nartur@example.com\n30\nЕлена\nelena@example.com\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        PrintStream out = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        ManualUserDataSource source = new ManualUserDataSource(scanner, out);

        LoadResult result = source.load(2);
        assertNotNull(result);
        assertEquals(2, result.users().size());
        assertEquals("Артур", result.users().get(0).getName());
        assertEquals("Елена", result.users().get(1).getName());
    }
}
