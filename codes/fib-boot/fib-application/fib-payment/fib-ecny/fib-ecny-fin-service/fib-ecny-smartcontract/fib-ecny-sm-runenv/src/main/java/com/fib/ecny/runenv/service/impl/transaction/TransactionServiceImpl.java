package com.fib.ecny.runenv.service.impl.transaction;

import com.fib.ecny.runenv.service.TransactionService;
import com.fib.ecny.runenv.storage.entity.Transaction;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Override
    public Transaction getByInstructionId(String instructionId) {
        return null;
    }
}
