package edu.hyf.BankingApp.GlobalException;

public class AccountNotFoundException
            extends RuntimeException {

        public AccountNotFoundException(String msg){
            super(msg);
        }
    }

