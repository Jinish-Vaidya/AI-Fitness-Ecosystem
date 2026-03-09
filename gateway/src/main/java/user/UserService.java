package user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final WebClient userServiceWebClient;

    public Mono<Boolean> validateUserId(String userId) {
        log.info("Calling User Service to validate userId: {}", userId);
        try {
            return userServiceWebClient.get().uri("user/{userId}/validate",userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .onErrorResume(WebClientResponseException.class, e -> {;
                        if(e.getStatusCode()== HttpStatus.NOT_FOUND)
                            return Mono.error(new RuntimeException("User not found: "+userId));
                        else if(e.getStatusCode()==HttpStatus.BAD_REQUEST)
                            return Mono.error(new RuntimeException("Invalid userId: "+userId));
                        else
                            return Mono.error(new RuntimeException("Unexpected error : ",userId));
                    });
        }
        catch(WebClientResponseException e) {
            e.printStackTrace();
        }
        return false;
    }
}
