package com.example.demo.service;

import com.example.demo.dto.ResumoLivroDto;
import com.example.demo.mapper.LivroMapper;
import com.example.demo.projections.LivroResumoProjection;
import com.example.demo.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {
    private final LivroRepository livroRepository;

    private final LivroMapper livroMapper;

    public List<ResumoLivroDto> obterReusmoLivros() {
        List<LivroResumoProjection> livrosResumoProjection
                = livroRepository.buscarResumoLivro();

        return livrosResumoProjection.stream()
                .map(livroMapper::toResumoLivroDto)
                .toList();
    }
}