package com.example.demo.controller;

import com.example.demo.dto.ResumoLivroDto;
import com.example.demo.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {
    private final LivroService livroService;

    @GetMapping("/resumo")
    public ResponseEntity<List<ResumoLivroDto>> obterResmoLivro(){
        return ResponseEntity.ok(livroService.obterReusmoLivros());
    }
}
