package org.ncapas.parcial2ncapas.common.mappers;

import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.request.ProviderRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.article.ArticleResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.provider.ProviderResponse;
import org.ncapas.parcial2ncapas.domain.entities.MagicArticle;
import org.ncapas.parcial2ncapas.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapper {
    public MagicProvider toEntity(ProviderRequest dto){
        MagicProvider mp = new MagicProvider();
        mp.setName(dto.getName());
        mp.setType(dto.getType());
        return mp;
    }
    public ProviderResponse toDto(MagicProvider mp){
        ProviderResponse dto = new ProviderResponse();
        dto.setName(mp.getName());
        dto.setType(mp.getType());
        return dto;
    }
}
