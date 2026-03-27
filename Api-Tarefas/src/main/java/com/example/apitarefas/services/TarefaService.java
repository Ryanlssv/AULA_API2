package com.example.apitarefas.services;

import com.example.apitarefas.model.Tarefa;
import com.example.apitarefas.repository.TarefaRepository;

import java.util.List;

public class TarefaService {
    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public List<Tarefa> listar(){
        return tarefaRepository.findAll();
    }

    public Tarefa Salvar(Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    public  boolean deletar(int id){
        tarefaRepository.deleteById(id);
        return false;
    }

}
