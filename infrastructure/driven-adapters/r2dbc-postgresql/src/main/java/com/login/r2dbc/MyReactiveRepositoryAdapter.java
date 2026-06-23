package com.login.r2dbc;

import com.login.model.users.Users;
import com.login.r2dbc.entities.UsersEntity;
import com.login.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<Users, UsersEntity, Long, UsersRepository> {

    public MyReactiveRepositoryAdapter(UsersRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Users.class));
    }

}
