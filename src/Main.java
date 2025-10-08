import java.util.Scanner;

import java.lang.Math;

public class Main {
    public static void main(String[] args) {

        start();
    }

    static void start() {
        System.out.println("Введите вашу сумму в рублях: ");
        Scanner scanner = new Scanner(System.in);
        int valueSum = scanner.nextInt();
        System.out.println("Выберите нужную валюту: ");
        System.out.println("1. USD");
        System.out.println("2. EUR");
        int choiceType = scanner.nextByte();
        String result = convertCurrency(valueSum, choiceType);
        System.out.println("По текущему курсу сумма составит: " + result);
        start();

    }

    static String convertCurrency(int valueSum, int choiceType) {
        double rubToUsd = 0.012;
        double rubToEur = 0.011;
        switch (choiceType) {
            case 1:
                double usdResult = Math.round(valueSum * rubToUsd*100)/100.00;
                return String.valueOf(usdResult);
            case 2:
                double eurResult = Math.round(valueSum * rubToEur*100)/100.00;
                return String.valueOf(eurResult);
        }
        return "0";

        }
    }


