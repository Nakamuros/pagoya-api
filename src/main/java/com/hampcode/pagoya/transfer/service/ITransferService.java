package com.hampcode.pagoya.transfer.service;

import com.hampcode.pagoya.transfer.model.Transfer;
import java.util.List;

public interface ITransferService {
    Transfer transfer(Transfer transfer);
    List<Transfer> findByAccountNumber(String accountNumber);
}
