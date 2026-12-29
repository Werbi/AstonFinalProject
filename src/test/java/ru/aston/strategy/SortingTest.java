package ru.aston.strategy;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.aston.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortingTest {
    private static final List<User> Users = new ArrayList<>();
    private static Comparator<User> comparator;
    private static final int NUMBERS_SIZE = 4;
    private static final int NUMBERS_MAX_NUMBER = 100;
    private static SortContext sortManager;

    @BeforeAll
    public static void setup() {
        Random rnd = new Random();
        for (int i = 0; i < NUMBERS_SIZE; i++) {
            Users.add(new User.Builder().age(rnd.nextInt(0, NUMBERS_MAX_NUMBER))
                .name("")
                .email("")
                .build());
        }

        comparator = Comparator.comparingInt(User::getAge);
        sortManager = new SortContext(new BubbleSortStrategy());
    }

    @Test
    public void testBubble() {
        List<User> controlUsers = new ArrayList<>(List.copyOf(Users));
        List<User> testUsers = new ArrayList<>(List.copyOf(Users));
        sortManager.setStrategy(new BubbleSortStrategy());

        controlUsers.sort(comparator);
        sortManager.sort(testUsers, comparator);
        assertEquals(controlUsers, testUsers);
    }

    @Test
    public void testInsertion() {
        List<User> controlUsers = new ArrayList<>(List.copyOf(Users));
        List<User> testUsers = new ArrayList<>(List.copyOf(Users));
        sortManager.setStrategy(new InsertionSortStrategy());

        controlUsers.sort(comparator);
        sortManager.sort(testUsers, comparator);
        assertEquals(controlUsers, testUsers);
    }

    @Test
    public void testBubbleParity() {
        List<User> controlUsers = new ArrayList<>(List.copyOf(Users));
        List<User> testUsers = new ArrayList<>(List.copyOf(Users));
        sortManager.setStrategy(new BubbleParitySortStrategy());


        List<User> evenNumbers = new ArrayList<>();

        // Собираем чётные числа
        for (User user : controlUsers) {
            if (user.getAge() % 2 == 0) {
                evenNumbers.add(user);
            }
        }
        evenNumbers.sort(comparator);

        int evenIndex = 0;
        for (int i = 0; i < controlUsers.size(); i++) {
            if (controlUsers.get(i).getAge() % 2 == 0) {
                controlUsers.set(i, evenNumbers.get(evenIndex));
                evenIndex++;
            }
        }

        sortManager.sort(testUsers, comparator);
        assertEquals(controlUsers, testUsers);
    }

    @Test
    public void testInsertionParity() {
        List<User> controlUsers = new ArrayList<>(List.copyOf(Users));
        List<User> testUsers = new ArrayList<>(List.copyOf(Users));
        sortManager.setStrategy(new InsertionParitySortStrategy());

        List<User> evenNumbers = createEvenNumbers();

        for (User user : controlUsers) {
            if (user.getAge() % 2 == 0) {
                evenNumbers.add(user);
            }
        }

        evenNumbers.sort(comparator);

        int evenIndex = 0;
        for (int i = 0; i < controlUsers.size(); i++) {
            if (controlUsers.get(i).getAge() % 2 == 0) {
                controlUsers.set(i, evenNumbers.get(evenIndex));
                evenIndex++;
            }
        }

        sortManager.sort(testUsers, comparator);
        assertEquals(controlUsers, testUsers);
    }

    private static @NonNull ArrayList<User> createEvenNumbers() {
        return new ArrayList<>();
    }
}
