package Learning.banking_app.controller;

import Learning.banking_app.dto.AccountDto;
import Learning.banking_app.service.AccountService;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountService accountService;


    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    //Add account Rest API
    @PostMapping   //RequestBody convert json data to java form
    public ResponseEntity<AccountDto> addAccount(@RequestBody  AccountDto accountDto) {
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

//    Get account rest api
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(Long id) {
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
    }

}
