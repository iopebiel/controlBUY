package com.iope.controlbuy.model.repository;

import com.iope.controlbuy.model.entity.WishList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishListRepository extends JpaRepository<WishList, Integer> {
}
