package org.ncapas.parcial2ncapas.common.mappers;

import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.article.ArticleResponse;
import org.ncapas.parcial2ncapas.domain.entities.MagicArticle;
import org.springframework.stereotype.Component;

@Component
public class ArticleMapper {
    public MagicArticle toEntity(ArticleRequest dto){
        MagicArticle ma = new MagicArticle();
        ma.setName(dto.getName());
        ma.setType(dto.getType());
        ma.setPrice(dto.getPrice());
        ma.setMagicProvider(dto.getMagicProvider());
        return ma;
    }
    public ArticleResponse toDto(MagicArticle ma){
        ArticleResponse dto = new ArticleResponse();
        dto.setName(ma.getName());
        dto.setType(ma.getType());
        dto.setPrice(ma.getPrice());
        dto.setMagicProvider(ma.getMagicProvider());
        return dto;
    }
}
