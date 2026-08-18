package com.iope.controlbuy.model.repository;

import com.iope.controlbuy.model.entity.Environment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvironmentRepository extends JpaRepository<Environment, Integer> {
}
