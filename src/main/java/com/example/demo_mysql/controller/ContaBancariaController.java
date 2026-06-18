package com.example.demo_mysql.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_mysql.model.ContaBancaria;
import com.example.demo_mysql.service.ContaBancariaService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/contas")
public class ContaBancariaController {

    private final ContaBancariaService service;

    public ContaBancariaController(ContaBancariaService service){
        this.service = service;
    }
    
    @PostMapping
    public ResponseEntity<ContaBancaria> criarConta(@RequestBody ContaBancaria conta){
        return ResponseEntity.ok(service.criarConta(conta));
    }

    @GetMapping
    public ResponseEntity<List<ContaBancaria>> buscarTodasContas(){
        return ResponseEntity.ok(service.buscarTodasContas());
    }

    @GetMapping("/{id}") 
    public ResponseEntity<ContaBancaria> buscarContaPorId(@PathVariable Long id){
        ContaBancaria conta = service.buscarContaPorId(id);

        if (conta == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(conta);
    }

    @PutMapping("/{id}/depositar")
    public ResponseEntity<String> depositar(@PathVariable Long id, @RequestBody Map<String, Double> payload){
        Double valor = payload.get("valor");

        return ResponseEntity.ok(service.depositar(id, valor));
    }

    @PutMapping("/{id}/sacar")
    public ResponseEntity<String> sacar(@PathVariable Long id, @RequestBody Map<String, Double> payload){
        Double valor = payload.get("valor");

        return ResponseEntity.ok(service.sacar(id, valor));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<String> ativarDesativarConta(@PathVariable long id, @RequestParam boolean ativa){
        return ResponseEntity.ok(service.ativarDesativarConta(id, ativa));
    }

    
}
