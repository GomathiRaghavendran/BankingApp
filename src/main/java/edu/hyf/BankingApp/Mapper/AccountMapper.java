package edu.hyf.BankingApp.Mapper;

import edu.hyf.BankingApp.DTO.AccountDTO;
import edu.hyf.BankingApp.Model.Account;

public class AccountMapper {

    /*
       Converts AccountDTO → Account (Entity)
       -Used when we get data from user (API)
        -and want to save it in database.
*/
    public static Account mapToAccount(AccountDTO accountDTO) {
        Account account = new Account();
        account.setId(accountDTO.getId());
        account.setAccountHolderName(accountDTO.getAccountHolderName());
        account.setBalance(accountDTO.getBalance());
        return account;
    }

/*
    Converts Account → AccountDTO
    -Used when we get data from database
     -and want to send it to user (API response).
*/

    public static AccountDTO mapTOAccountDTO(Account account) {
        AccountDTO accountDTO = new AccountDTO();
        accountDTO.setId(account.getId());
        accountDTO.setAccountHolderName(account.getAccountHolderName());
        accountDTO.setBalance(account.getBalance());
        return accountDTO;
    }
}
