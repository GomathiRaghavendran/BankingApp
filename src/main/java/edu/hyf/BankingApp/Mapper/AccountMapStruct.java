package edu.hyf.BankingApp.Mapper;


import edu.hyf.BankingApp.DTO.AccountDTO;
import edu.hyf.BankingApp.Model.Account;
import org.mapstruct.Mapper;

@Mapper
public interface AccountMapStruct {

    AccountDTO toDTO(Account account);
    Account toEntity(AccountDTO dto);
}
