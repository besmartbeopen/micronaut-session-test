package com.example;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.serde.annotation.Serdeable;
import io.micronaut.session.Session;

@Controller("/demo")
public class DemoController {
    @Serdeable
    public record Data (
            String key,
            String value
    ) { }

    @Get
    public HttpResponse<Data> getSession(Session session) {
        session.put("demo_id", 1);
        return HttpResponse.ok(new Data("nome", "pippo"));
    }
}
