package com.fib.ecny.runenv.service;

import com.fib.ecny.runenv.storage.entity.Transaction;

public interface TransactionService {
    Transaction getByInstructionId(String instructionId);
}
