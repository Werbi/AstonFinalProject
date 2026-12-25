package ru.aston.app;

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

/// Консольное приложение: цикл меню, обработка команд и вывод результатов.

public class ConsoleApplication {

    /// Создаёт приложение с потоками {@code System.in}/{@code System.out}.
    public ConsoleApplication() {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /**
     * Создаёт приложение с заданными потоками ввода-вывода.
     *
     * @param scanner сканер входного потока
     * @param out     поток вывода
     */
    public ConsoleApplication(Scanner scanner, PrintStream out) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /**
     * Создаёт приложение с заданными потоками и генератором случайных чисел
     * (для воспроизводимых тестов).
     *
     * @param scanner сканер входного потока
     * @param out     поток вывода
     * @param random  генератор для random-источника
     */
    public ConsoleApplication(Scanner scanner, PrintStream out, Random random) {
        throw new UnsupportedOperationException("Не реализовано");
    }

    /// Запускает цикл обработки меню до выбора пункта «Выход».
    public void run() {
        throw new UnsupportedOperationException("Не реализовано");
    }
}
