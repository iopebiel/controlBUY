package com.iope.controlbuy.model.repository;


import com.iope.controlbuy.model.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Integer> {
}
