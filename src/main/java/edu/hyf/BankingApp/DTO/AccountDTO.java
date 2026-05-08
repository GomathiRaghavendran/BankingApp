package edu.hyf.BankingApp.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {
    private Long id;
    @JsonProperty("acct_name")
    private String accountHolderName;
    private double balance;
}
