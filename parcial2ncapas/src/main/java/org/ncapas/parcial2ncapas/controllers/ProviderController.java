package org.ncapas.parcial2ncapas.controllers;

import jakarta.validation.Valid;
import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.request.ProviderRequest;
import org.ncapas.parcial2ncapas.services.ArticleService;
import org.ncapas.parcial2ncapas.services.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/providers")
public class ProviderController {
    @Autowired
    private ProviderService providerService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ProviderRequest dto){
        return new ResponseEntity<>(providerService.createProvider(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProviderById(@PathVariable Integer id){
        return ResponseEntity.ok(providerService.getProviderById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProvider(@PathVariable Integer id){
        return new ResponseEntity<>(providerService.deleteProvider(id), HttpStatus.OK);
    }
}
