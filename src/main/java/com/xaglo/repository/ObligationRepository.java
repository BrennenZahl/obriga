package com.xaglo.repository;
import com.xaglo.model.CurrentObligation;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObligationRepository extends CrudRepository<CurrentObligation, Long> {
}

