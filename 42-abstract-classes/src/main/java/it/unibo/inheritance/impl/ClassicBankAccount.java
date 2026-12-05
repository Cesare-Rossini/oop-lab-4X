package it.unibo.inheritance.impl;

import it.unibo.inheritance.api.AbstractBankAccount;
import it.unibo.inheritance.api.AccountHolder;

public class ClassicBankAccount extends AbstractBankAccount {

    public ClassicBankAccount(final AccountHolder accountHolder, final double balance){
        super(accountHolder, balance);
    }

    @Override
    protected double computeFee() {
        return 0;
    }

    @Override
    protected boolean isWithdrawAllowed(double amount) {
        return true;
    }
}
