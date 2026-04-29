package com.example.demo.mapper;

import com.example.demo.dto.ResumoLivroDto;
import com.example.demo.projections.LivroResumoProjection;
import org.springframework.stereotype.Component;

@Component
public class LivroMapper {
    public ResumoLivroDto toResumoLivroDto(LivroResumoProjection projection){
        return new ResumoLivroDto(projection.getTitulo(), projection.getCategoria());
    }
}
