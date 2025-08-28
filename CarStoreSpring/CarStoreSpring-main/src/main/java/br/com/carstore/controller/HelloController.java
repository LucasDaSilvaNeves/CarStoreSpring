package br.com.carstore.controller;

import br.com.carstore.dto.GreetingRequest;
import br.com.carstore.dto.GreetingResponse;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class HelloController {

    
    @RequestMapping(value = "/status", method = RequestMethod.GET)
    public String checkStatus() {
        return "API funcionando corretamente!";
    }

    
    @PostMapping("/mensagem")
    public GreetingResponse createMessage(@RequestBody GreetingRequest request) {
        String texto = "Olá, " + request.getFirstName() + 
                       "! Você tem " + request.getYearsOld() + " anos.";
        return new GreetingResponse(texto);
    }
}