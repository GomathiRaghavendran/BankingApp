package edu.hyf.BankingApp.Mapper;


import edu.hyf.BankingApp.DTO.AccountDto;
import edu.hyf.BankingApp.Model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapStruct {

    @Mapping(source = "customer.id", target = "customerId")
    AccountDto toDTO(Account account);

    @Mapping(target = "customer", ignore = true)
    Account toEntity(AccountDto dto);
}
