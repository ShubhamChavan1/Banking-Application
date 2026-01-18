package com.shubham.Banking.Application.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.Banking.Application.Models.Account;

public interface AccountRepository
        extends JpaRepository<Account, Long> {
        
                // @Override
                // default Optional<Account> findById(Long id) {
                //         // TODO Auto-generated method stub
                //         throw new UnsupportedOperationException("Unimplemented method 'findById'");
                // }
}
