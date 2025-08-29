package br.com.carstore.controller;

import br.com.carstore.dto.GreetingRequest;
import br.com.carstore.dto.GreetingResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/ping")
    public String ping() {
        return "ok";
    }

    @PostMapping("/hello")
    public GreetingResponse hello(@RequestBody GreetingRequest req) {
        String nome = (req.getNome() == null || req.getNome().isBlank()) ? "mundo" : req.getNome();
        return new GreetingResponse("Seu carro é um: " + nome + "!" + " e o modelo é o: " + req.getModelo());
    }
}
