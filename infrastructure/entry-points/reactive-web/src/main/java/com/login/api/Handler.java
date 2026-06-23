package com.login.api;

import com.login.model.users.gateways.UsersGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final UsersGateway loginUseCase;

    public Mono<ServerResponse> listenLogin(ServerRequest serverRequest) {
        return ServerResponse.ok().bodyValue("Hola");
    }

}
