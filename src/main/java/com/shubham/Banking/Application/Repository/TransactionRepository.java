package com.shubham.Banking.Application.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.Banking.Application.Models.Transactions;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transactions, Long> {

    // @Override
    // default <S extends Transactions> S save(S entity) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'save'");
    // }

    List<Transactions> findByAccountId(Long accountId);
}
