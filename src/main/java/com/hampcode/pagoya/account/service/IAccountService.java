package com.hampcode.pagoya.account.service;

import com.hampcode.pagoya.account.model.Account;

public interface IAccountService {
    Account create(Account account);
    Account findByAccountNumber(String accountNumber);
}
