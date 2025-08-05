package com.crudspringbootdemo.repository;

import com.crudspringbootdemo.model.Titu;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TituRepository extends JpaRepository<Titu,Integer> {
    boolean existsByMobileNo(int mobileNo);
    boolean existsByEmailId(String emailId);
  public List<Titu> getByTituName(String tituName, Pageable pageable);

}
