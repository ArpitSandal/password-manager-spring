package com.passwordmanager.passify.repository;

import com.passwordmanager.passify.entity.LoginDetails;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginDetailRepository extends CrudRepository<LoginDetails,Long> {
}
