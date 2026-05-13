package edu.hyf.BankingApp.Controller;


import edu.hyf.BankingApp.DTO.AccountDto;
import edu.hyf.BankingApp.Service.ServiceImp.ServiceImplements;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/accounts")
@AllArgsConstructor

public class AccountController {


    private final ServiceImplements accountService;

    /*This method creates a new account using the createAccount service method.

     @PostMapping is used because we are sending data to create a new resource.

      The @RequestBody annotation converts the incoming JSON request into an AccountDTO object.

        The method returns a ResponseEntity containing:
        - the created account details
        - HTTP status code 201 (CREATED)

     */
    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto account){

        AccountDto createdAccount =
                accountService.createAccount(account);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdAccount);
    }
    /*
    This method returns an AccountDTO object by finding
    the account using its id.

    @GetMapping is used because this method retrieves
    account details from the database.

     @PathVariable is used to get the id value
     from the URL.


    The method returns:
        - account details as AccountDTO
        - HTTP status code 200 (OK)
*/
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> findById(@PathVariable Long id){

        AccountDto accountDTO=accountService.getAccountFindById(id);

        return new ResponseEntity<>(accountDTO,HttpStatus.OK);
    }

    /*
 This method is used to deposit an amount into
 an account using the account id.

 @PostMapping is used because this method updates
 account data by adding money to the balance.

 @PathVariable is used to get the account id
 from the URL.

 @RequestBody is used to get the deposit amount
 from the JSON request body.

 The amount is fetched from the request map using
 the key "amount".

 Then the depositAmount service method is called
 to update the account balance.

 Finally, the updated account details are returned
 as AccountDTO with HTTP status 200 (OK).
*/
    @PostMapping("/{id}/deposit")
        public ResponseEntity<AccountDto> depositAmount(@PathVariable Long id, @RequestBody Map<String, Double> request){
        Double amount= request.get("amount");
        AccountDto accountDTO=accountService.depositAmount(id, amount);
        return new ResponseEntity<>(accountDTO, HttpStatus.OK);
    }

    /*Get account id from URL
        ↓
    Get amount from request body
        ↓
    Call service method
        ↓
    Subtract balance
        ↓
    Save updated account
        ↓
    Return updated account details.
    This method is used to withdraw an amount
 from an account using the account id.

 @PostMapping is used because this method updates
 the account balance by withdrawing money.

 @PathVariable is used to get the account id
 from the URL.

 @RequestBody is used to get the withdrawal amount
 from the JSON request body.

 The amount is fetched from the request map using
 the key "amount".

 Then the withDrawAmount service method is called
 to subtract the amount from the account balance.

 Finally, the updated account details are returned
 as AccountDTO with HTTP status 200 (OK).
    */

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withDrawAmount(@PathVariable Long id, @RequestBody Map<String,Double> request){
        Double amount=request.get("amount");
        AccountDto accountDTO=accountService.withDrawAmount(id,amount);
        return new ResponseEntity<>(accountDTO, HttpStatus.OK);
    }
    /*
 This method is used to retrieve all accounts
 from the database.

 @GetMapping is used because this method performs
 a read operation (fetching data).

 The service layer method getAllAccounts() is called
 to fetch all accounts and convert them into AccountDTO list.

 Finally, the list of AccountDTO objects is returned
 inside ResponseEntity with HTTP status 200 (OK).
*/

    @GetMapping()
    public ResponseEntity<List<AccountDto>>findAllAccounts(){
        List<AccountDto> accountDTO=accountService.getAllAccounts();
        return new ResponseEntity<>(accountDTO, HttpStatus.OK);
    }

       /*
    This method fetches all accounts
    using pagination and sorting.

    Example:
    /api/accounts?page=0&size=5&sortBy=balance
    */

    @GetMapping("/api/accounts")
    public ResponseEntity<Page<AccountDto>> getAllAccounts(

            @RequestParam int page,

            @RequestParam int size,

            @RequestParam String sortBy){

        Page<AccountDto> accounts =
                accountService.getTheAllAccounts(
                        page,
                        size,
                        sortBy);

        return new ResponseEntity<>(
                accounts,
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return new ResponseEntity<>("Account Deleted",HttpStatus.OK);

    }


}
