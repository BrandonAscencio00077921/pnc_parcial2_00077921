package org.ncapas.parcial2ncapas.services.impl;

import org.ncapas.parcial2ncapas.common.mappers.ArticleMapper;
import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.GeneralResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.article.ArticleResponse;
import org.ncapas.parcial2ncapas.domain.entities.MagicArticle;
import org.ncapas.parcial2ncapas.exceptions.BusinessException;
import org.ncapas.parcial2ncapas.exceptions.ResourceNotFoundException;
import org.ncapas.parcial2ncapas.repositories.ArticleRepository;
import org.ncapas.parcial2ncapas.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.cfg.MapperBuilder;

import java.math.BigDecimal;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private ArticleMapper articleMapper;

    private void applyRules(ArticleRequest dto)
    {
        if(dto.getPrice().compareTo(BigDecimal.ZERO) <= 0){
            throw new BusinessException("Price must be greater than zero");
        }
    }

    @Override
    public GeneralResponse<ArticleResponse> createArticle(ArticleRequest dto) {
        if (articleRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new BusinessException("Article already exists");
        }

        MagicArticle ma = articleMapper.toEntity(dto);
        applyRules(dto);

        return new GeneralResponse<>("Articlecreated", articleMapper.toDto(articleRepository.save(ma)));
    }

    @Override
    public GeneralResponse<ArticleResponse> getArticleById(Integer id) {
        MagicArticle ma = articleRepository.findById(Long.valueOf(id))
                .orElseThrow(()-> new ResourceNotFoundException("Not found"));
        return new GeneralResponse<>("Articles", articleMapper.toDto(ma));
    }

    @Override
    public GeneralResponse<ArticleResponse> updateArticle(ArticleRequest dto) {
        return null;
    }

    @Override
    public GeneralResponse<String> deleteArticleById(Integer id) {
        return null;
    }
}
