package com.xaglo.repository;
import com.xaglo.model.Obligation;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObligationRepository extends CrudRepository<Obligation, Long> {
}

