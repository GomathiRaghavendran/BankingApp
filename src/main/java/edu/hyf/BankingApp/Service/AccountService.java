package edu.hyf.BankingApp.Service;

import edu.hyf.BankingApp.DTO.AccountDTO;

import java.util.List;

public interface AccountService {

    AccountDTO createAccount(AccountDTO accountDTO);
    AccountDTO getAccountFindById(Long id);

    AccountDTO depositAmount(Long id, Double amount);
    AccountDTO withDrawAmount(Long id, Double amount);

    List<AccountDTO> getAllAccounts();

    void deleteAccount(Long id);
}
