package edu.hyf.BankingApp.Service.ServiceImp;
import edu.hyf.BankingApp.DTO.AccountDto;
import edu.hyf.BankingApp.Mapper.AccountMapStruct;
import edu.hyf.BankingApp.Mapper.AccountMapper;
import edu.hyf.BankingApp.Model.Account;
import edu.hyf.BankingApp.Repository.AccountRepository;
import edu.hyf.BankingApp.Service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ServiceImplements implements AccountService  {
    private final AccountRepository accountRepo;
    private final AccountMapStruct accountMapStruct;

    private static final Logger logger =
            LoggerFactory.getLogger(ServiceImplements.class);

    //Constructor Injection

    public ServiceImplements(AccountRepository accountRepository, AccountMapStruct accountMapStruct) {
        this.accountRepo = accountRepository;
        this.accountMapStruct = accountMapStruct;
    }
    /*This method is going to return me a AccountDTO.
    -But we need to save them as Account in the repository or  Convert AccountDto into Account entity
    using MapStruct Mapper.
    So, With the help of Mapper class method, converting accountDTO to account
    Now add those account into repository layer.
    My method is going to return me a AccountDTO, so again we use mapper class method to convert Account to AccountDTO
     */
    public AccountDto createAccount(AccountDto accountDTO){
        logger.info("Account created successfully");
        Account account= AccountMapper.mapToAccount(accountDTO);
        Account savedAccount=accountRepo.save(account);
        return AccountMapper.mapTOAccountDTO(savedAccount);
    }

    /*This method is going to return Account DTO object by Finding the Account using id.
    if id exist, then it would convert account entity into Account DTO
    or else it throws custom exception
     */
    public AccountDto getAccountFindById(Long id){
        logger.debug("Fetching account with id: {}", id);

        Account account=accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not exist for this particular id"));
        return AccountMapper.mapTOAccountDTO(account);

    }

   /*This method deposits an amount into an account.

    First, it finds the account using the given id.

    If the account exists, the new amount is added
    to the current balance.

    Then the updated account is saved in the database
    using AccountRepository.

    Finally, the updated Account entity is converted
    into AccountDTO using the Mapper class and returned.
    */
    public AccountDto depositAmount(Long id, Double amount){
        Account account=accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not exist for this particular id"));
        account.setBalance(account.getBalance()+amount);
        Account savedAccount=accountRepo.save(account);
        return AccountMapper.mapTOAccountDTO(savedAccount);
    }

    /*This method Withdraw an amount into an account.

    First, it finds the account using the given id.

    If the account exists, check the withdrawl amount is less than the balance amount,
    Then subtract the withdrawal amount
    from the current balance.

    Then the updated account is saved in the database
    using AccountRepository.

    Finally, the updated Account entity is converted
    into AccountDTO using the Mapper class and returned.
    */

    @Override
    public AccountDto withDrawAmount(Long id, Double amount){

        logger.info("Withdrawal request for account {}", id);

        Account account = accountRepo.findById(id)
                .orElseThrow(() -> {

                    logger.error("Account not found with id: {}", id);

                    return new RuntimeException(
                            "Account not exist for this particular id"
                    );
                });

        if(account.getBalance() < amount){

            logger.warn(
                    "Withdrawal failed due to insufficient balance. Account id: {}, Requested amount: {}",
                    id,
                    amount
            );

            throw new RuntimeException("Insufficient Balance");
        }

        account.setBalance(account.getBalance() - amount);

        Account updatedAccount = accountRepo.save(account);

        logger.info("Withdrawal successful for account {}", id);

        return AccountMapper.mapTOAccountDTO(updatedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        logger.info("Fetching all accounts");
        List<Account> accounts=accountRepo.findAll();

        return accounts.stream().map(AccountMapper::mapTOAccountDTO).collect(Collectors.toList());

    }

    /*
 This method retrieves all accounts from the database
 and returns them as a list of AccountDTO objects.

 Step 1: It fetches all Account entities from the database
 using accountRepo.findAll().

 Step 2: It converts each Account entity into AccountDTO
 using the AccountMapper.

 Step 3: It uses Java Streams to map each Account object
 into AccountDTO.

 Step 4: Finally, it collects all AccountDTO objects
 into a List and returns it.
*/

    public Page<AccountDto> getTheAllAccounts(int page,
                                           int size,
                                           String sortBy){
        Pageable pageable =  PageRequest.of(
                page,
                size,
                Sort.by(sortBy));

        Page<Account> accounts =
                accountRepo.findAll(pageable);

        return accounts.map(
                AccountMapper::mapTOAccountDTO);
    }



    public void deleteAccount(Long id){
        logger.info("Account deleted {}", id);
        Account account=accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not exist for this particular id"));
        accountRepo.deleteById(id);
    }

}
