package com.desafio.taks.service;

import com.desafio.taks.dao.TarefaDAO;
import com.desafio.taks.model.Status;
import com.desafio.taks.model.Tarefa;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaDAO tarefaDAO;

    public Integer save(Tarefa tarefa) {
        tarefaDAO.save(tarefa);
        return tarefa.getId();
    }

    public Iterable<Tarefa> findAll() {
        return tarefaDAO.findAll();
    }

    public Tarefa findById(Integer id) {
        return tarefaDAO.findById(id).orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada"));
    }

    public void deleteById(Integer id) throws IllegalArgumentException {
        Tarefa tarefa = findById(id);
        if(tarefa != null) {
            tarefaDAO.deleteById(id);
        } else {
            throw new IllegalArgumentException("Não foi possível deletar esta tarefa!");
        }

    }
}
