package com.desafio.taks.controller;

import com.desafio.taks.model.Tarefa;
import com.desafio.taks.service.TarefaService;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/tarefas")
@Tag(name = "Tarefas", description = "Gerenciamento de tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping("/create")
    @Operation(summary = "cria uma tarefa", description = "Cadastrada no sistema")
    public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa) {
        val tarefaId = tarefaService.save(tarefa);
        return ResponseEntity.ok(tarefaService.findById(tarefaId));
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "Busca uma tarefa", description = "Busca por uma tarefa cadastrada no sistema através do id da tarefa")
    public ResponseEntity<Tarefa> get(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(tarefaService.findById(id));
    }

    @GetMapping("/list")
    @Operation(summary = "Lista todas as tarefas", description = "Retorna todas as tarefas cadastradas no sistema")
    public ResponseEntity<Iterable<Tarefa>> list() {
        return ResponseEntity.ok(tarefaService.findAll());
    }

    @PostMapping("/delete/{id}")
    @Operation(summary = "Deletar uma tarefa", description = "Apaga uma tarefa cadastrada no sistema através do id da tarefa")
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
