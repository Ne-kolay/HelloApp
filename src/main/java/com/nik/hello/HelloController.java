package com.nik.hello;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;

@Slf4j
@RestController
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        log.info("Получен запрос на /hello");
        String hostname;
        try {

            hostname = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            log.warn("Не удалось определить hostname, подставляю 'unknown'", e);
            hostname = "unknown";
        }

        String env = System.getenv().getOrDefault("APP_ENV", "local");

        log.debug("hostname={}, env={}", hostname, env);

        return Map.of(
                "message", "hello",
                "hostname", hostname,
                "env", env
        );
    }

    @GetMapping("/fail")
    public Map<String, String> fail() {
        try {
            Integer.parseInt("abc");   // заведомо не число, упадёт
            return Map.of("result", "ok");
        } catch (NumberFormatException e) {
            log.error("Не удалось разобрать число", e);
            return Map.of("result", "error");
        }
    }

}
