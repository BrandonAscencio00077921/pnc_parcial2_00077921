package org.ncapas.parcial2ncapas.controllers;

import jakarta.validation.Valid;
import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.repositories.ArticleRepository;
import org.ncapas.parcial2ncapas.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/artefact")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ArticleRequest dto){
        return new ResponseEntity<>(articleService.createArticle(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getArticleById(@PathVariable Integer id){
        return ResponseEntity.ok(articleService.getArticleById(id));
    }
}
