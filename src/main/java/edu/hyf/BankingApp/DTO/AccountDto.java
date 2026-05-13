package edu.hyf.BankingApp.DTO;

import edu.hyf.BankingApp.Enum.AccountType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {


    private Long id;

    private String accountHolderName;

    private double balance;

    private AccountType accountType;

    private Long customerId;
}
