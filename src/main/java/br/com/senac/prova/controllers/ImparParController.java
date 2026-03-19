package br.com.senac.prova.controllers;

import br.com.senac.prova.dtos.CalculadoraResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prova")
@CrossOrigin
public class ImparParController {
    @GetMapping("/validarNumero")
    public ResponseEntity<CalculadoraResponseDTO> parImpar(@RequestParam double numero){
        CalculadoraResponseDTO resultado = new CalculadoraResponseDTO();
        resultado.setRestoDivisao((numero % 2));

        if((numero % 2) == 0) {
            resultado.setImparPar("par");
            return ResponseEntity.ok(resultado);
        }

        resultado.setImparPar("impar");
        return ResponseEntity.ok(resultado);
    }
}
