package it.unibo.inheritance.impl;

import it.unibo.inheritance.api.AbstractBankAccount;
import it.unibo.inheritance.api.AccountHolder;

public class RestrictedBankAccount extends AbstractBankAccount {

    private static final double TRANSACTION_FEE = 0.1;

    public RestrictedBankAccount(final AccountHolder accountHolder, final double balance){
        super(accountHolder, balance);
    }

    @Override
    protected double computeFee() {
        return (MANAGEMENT_FEE + super.getTransactionsCount() * TRANSACTION_FEE);
    }

    @Override
    protected boolean isWithdrawAllowed(double amount) {
        return getBalance() > amount;
    }

    @Override
    public void withdraw(final int userID, final double amount) {
        if (isWithdrawAllowed(amount)) {
            super.withdraw(userID, amount);
        }
    }

    @Override
    public void chargeManagementFees(final int userID) {
        final double feeAmount = computeFee();
        if (checkUser(userID) && isWithdrawAllowed(feeAmount)) {
            super.setBalance(super.getBalance() - feeAmount);
            super.resetTransactions();
        }
    }
}
