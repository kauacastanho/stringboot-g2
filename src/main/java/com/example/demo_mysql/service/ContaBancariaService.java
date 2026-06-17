package com.example.demo_mysql.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo_mysql.model.ContaBancaria;
import com.example.demo_mysql.repository.ContaBancariaRepository;

@Service
public class ContaBancariaService {
    
    private final ContaBancariaRepository repository;
    
    public ContaBancariaService(ContaBancariaRepository repository){
        this.repository = repository;
    }

    public ContaBancaria criarConta(ContaBancaria conta){
        return repository.save(conta);
    }

    public List<ContaBancaria> buscarTodasContas() {
        return repository.findAll();
    }

    public ContaBancaria buscarContaPorId(long id) {
        return repository.findById(id).orElse(null);
    }

    public String depositar(long id, double valor){
        ContaBancaria conta = buscarContaPorId(id);

        if (conta == null) {
            return "Conta não encontrada!";
        }

        if (valor <= 0) {
            return "Valor deve ser maior que zero!"; 
        } 

        conta.setSaldo(conta.getSaldo() + valor);   

        repository.save(conta);

        return "Depósito realizado com sucesso!";
    }

    public String sacar(Long id, double valor){
        ContaBancaria conta = buscarContaPorId(id);

        if (conta == null) {
            return "Conta não encontrada!";
        }

        if (valor <= 0) {
            return "Valor deve ser maior que zero!";
        }

        if (conta.getSaldo() < valor) {
            return "Saldo Insuficiente!";
        }

        conta.setSaldo(conta.getSaldo() - valor);

        repository.save(conta);

        return "Saque realizado com sucesso!";
    }

    public String ativarDesativarConta(long id, boolean ativa){
        ContaBancaria conta = buscarContaPorId(id);

        if (conta == null) {
            return "Conta não encontrada!";
        }

        conta.setAtiva(ativa);

        repository.save(conta);

        if (ativa) {
            return "Conta ativada com sucesso!";
        }

        return "Conta desativada com sucesso!";
    }
}
