package com.login.r2dbc;

import com.login.r2dbc.entities.UsersEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface UsersRepository extends ReactiveCrudRepository<UsersEntity, Long>, ReactiveQueryByExampleExecutor<UsersEntity> {

}
