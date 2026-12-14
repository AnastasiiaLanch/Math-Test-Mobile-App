package com.example.project3;

public class MainActivity10 extends BaseTestActivity {
    private static final String[][] QUESTIONS = {
            {"Решите: x² = 49, x > 0 → x = ?", "5", "6", "7", "8", "2"},
            {"Чему равно √81?", "7", "8", "9", "10", "2"},
            {"Найдите значение: 2³", "6", "8", "9", "4", "1"},
            {"Гипотенуза при катетах 3 и 4:", "5", "6", "7", "12", "0"},
            {"Решите: 5x − 10 = 0 → x = ?", "1", "2", "3", "5", "1"},
            {"Чему равно (a+b)²?", "a²+b²", "a²+2ab+b²", "a²−2ab+b²", "2a+2b", "1"},
            {"Решите: x² − 5x + 6 = 0, корни:", "1 и 6", "2 и 3", "−2 и −3", "0 и 5", "1"},
            {"Чему равен cos 60°?", "1/2", "√2/2", "√3/2", "0", "0"},
            {"Площадь круга радиуса r:", "2πr", "πr²", "πd", "r²/π", "1"},
            {"Чему равно 3⁰?", "0", "1", "3", "9", "1"}
    };

    @Override
    protected String[][] getQuestions() {
        return QUESTIONS;
    }

    @Override
    protected int getGrade() {
        return 9;
    }
}
