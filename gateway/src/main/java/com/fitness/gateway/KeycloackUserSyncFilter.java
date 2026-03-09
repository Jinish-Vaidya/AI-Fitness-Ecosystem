package com.fitness.gateway;

import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import user.RegisteredRequest;
import user.UserService;

import java.text.ParseException;

@Component
@Slf4j
@RequiredArgsConstructor
public class KeycloackUserSyncFilter implements WebFilter {

    private final UserService userService;

    @Override
    public Mono<Void> filter(ServerWebExchange serverWebExchange, WebFilterChain webFilterChain) {
        String userID = serverWebExchange.getRequest().getHeaders().getFirst("X-User-ID");
        String token=serverWebExchange.getRequest().getHeaders().getFirst("Authorization");
        RegisteredRequest request=getUserDetails(token);
        if(userID == null) {
            userID=request.getKeyclockId();
        }

        if(userID!=null && token!=null) {
            return userService.validateUserId(userID)
                    .flatMap(exist -> {
                        if (!exist) {
                            if(request!=null) {
                                return userService.registerUser(request)
                                        .then(Mono.empty());
                            }
                        }
                        return webFilterChain.filter(serverWebExchange);
                    });
        }
        return null;
    }

    private RegisteredRequest getUserDetails(String token) {
        try{
            String tokenWithoutBearer=token.replace("Bearer ","");
            SignedJWT signedJWT=SignedJWT.parse(tokenWithoutBearer);
            JWTClaimsSet claims=signedJWT.getJWTClaimsSet();

            RegisteredRequest request=new RegisteredRequest();
            request.setEmail(claims.getStringClaim("email"));
            request.setKeyclockId(claims.getStringClaim("keyclockId"));
            request.setFirstName(claims.getStringClaim("firstName"));
            request.setLastName(claims.getStringClaim("lastName"));
            request.setPassword("dummyPassword");

            return  request;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
