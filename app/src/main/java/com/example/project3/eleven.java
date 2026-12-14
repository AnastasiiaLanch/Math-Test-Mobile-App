package com.example.project3;

public class eleven extends BaseTestActivity {
    private static final String[][] QUESTIONS = {
            {"Производная функции x² равна:", "x", "2x", "x²", "2", "1"},
            {"Чему равен sin(90°)?", "0", "1", "−1", "1/2", "1"},
            {"Предел (x→0) sin x / x равен:", "0", "1", "∞", "не существует", "1"},
            {"log₂(8) = ?", "2", "3", "4", "8", "1"},
            {"Интеграл от 2x dx равен:", "x² + C", "2 + C", "2x² + C", "x + C", "0"},
            {"Чему равен cos 0?", "0", "1", "−1", "1/2", "1"},
            {"Производная sin x равна:", "cos x", "−cos x", "−sin x", "tg x", "0"},
            {"Чему равна производная eˣ?", "0", "1", "eˣ", "x·eˣ", "2"},
            {"Решите: log₃(x) = 2 → x = ?", "3", "6", "9", "27", "2"},
            {"Чему равно значение ∫₀¹ 2x dx?", "0", "1", "2", "4", "1"}
    };

    @Override
    protected String[][] getQuestions() {
        return QUESTIONS;
    }

    @Override
    protected int getGrade() {
        return 11;
    }
}
