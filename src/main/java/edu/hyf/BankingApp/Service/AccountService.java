package edu.hyf.BankingApp.Service;

import edu.hyf.BankingApp.DTO.AccountDto;
import org.springframework.data.domain.Page;


import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDTO);
    AccountDto getAccountFindById(Long id);

    AccountDto depositAmount(Long id, Double amount);
    AccountDto withDrawAmount(Long id, Double amount);

    //List<AccountDto> getAllAccounts();

    List<AccountDto> getAllAccounts();

    Page<AccountDto> getTheAllAccounts(int page, int size, String keyword);



    void deleteAccount(Long id);
}
