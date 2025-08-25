package com.desafio.taks.controller;

import com.desafio.taks.model.Tarefa;
import com.desafio.taks.service.TarefaService;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping("/create")
    public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa) {
        val tarefaId = tarefaService.save(tarefa);
        return ResponseEntity.ok(tarefaService.findById(tarefaId));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Tarefa> get(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(tarefaService.findById(id));
    }

    @GetMapping("/list")
    public ResponseEntity<Iterable<Tarefa>> list() {
        return ResponseEntity.ok(tarefaService.findAll());
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity delete(@PathVariable("id") Integer id) {
        try {
            tarefaService.deleteById(id);
            return ResponseEntity.ok("Tarefa id: " + id + " deletada com sucesso");
        } catch (Exception e) {
            return ResponseEntity
                    .status(404)
                    .body("Não foi possível deletar a tarefa. \nMotivo:" + e.getMessage());
        }
    }
}
