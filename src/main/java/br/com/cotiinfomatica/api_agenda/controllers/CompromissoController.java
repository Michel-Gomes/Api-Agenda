package br.com.cotiinfomatica.api_agenda.controllers;

import br.com.cotiinfomatica.api_agenda.services.CompromissoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/compromissos")
public class CompromissoController {

    @Autowired
    private CompromissoService compromissoService;

    @PostMapping
    public ResponseEntity<?> post () {
        return ResponseEntity.ok() .build();
    }

    @PutMapping
    public ResponseEntity<?> put(){
        return ResponseEntity.ok() .build();
    }

    @DeleteMapping
    public ResponseEntity<?> delete(){
        return ResponseEntity.ok() .build();
    }

    @GetMapping
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok() .build();
    }
}
