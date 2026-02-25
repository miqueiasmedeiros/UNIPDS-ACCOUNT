package br.com.account.account.service;

import br.com.account.account.dto.TransferDTO;
import br.com.account.account.model.Transaction;

public interface ITransferService {
    public Transaction transferValues(TransferDTO transferDTO);
}
