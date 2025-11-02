package com.pblgllgs.logger.pattern;

public class BuilderPatternExample {

    public static void main(String[] args) {

        BankAccount bankAccount = BankAccount.builder()
                .balance(1000.20)
                .owner("Oaken")
                .interestRate(10.15)
                .type(BankAccountType.PLATINUM)
                .build();

        System.out.println(bankAccount);
    }
}