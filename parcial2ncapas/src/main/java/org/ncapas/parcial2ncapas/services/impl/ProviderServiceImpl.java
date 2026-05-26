package org.ncapas.parcial2ncapas.services.impl;

import org.ncapas.parcial2ncapas.common.mappers.ArticleMapper;
import org.ncapas.parcial2ncapas.common.mappers.ProviderMapper;
import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.request.ProviderRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.GeneralResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.article.ArticleResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.provider.ProviderResponse;
import org.ncapas.parcial2ncapas.domain.entities.MagicArticle;
import org.ncapas.parcial2ncapas.domain.entities.MagicProvider;
import org.ncapas.parcial2ncapas.exceptions.BusinessException;
import org.ncapas.parcial2ncapas.exceptions.ResourceNotFoundException;
import org.ncapas.parcial2ncapas.repositories.ArticleRepository;
import org.ncapas.parcial2ncapas.repositories.ProviderRepository;
import org.ncapas.parcial2ncapas.services.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProviderServiceImpl implements ProviderService {
    @Autowired
    private ProviderRepository providerRepository;
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private ProviderMapper providerMapper;

    @Override
    public GeneralResponse<ProviderResponse> createProvider(ProviderRequest dto) {
        if (providerRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new BusinessException("Provider already exists");
        }
        MagicProvider mp = providerMapper.toEntity(dto);

        return new GeneralResponse<>("Provider created", providerMapper.toDto(providerRepository.save(mp)));    }

    @Override
    public GeneralResponse<ProviderResponse> getProviderById(Integer id) {
        return null;
    }

    @Override
    public GeneralResponse<ProviderResponse> updateProvider(ProviderRequest dto) {
        return null;
    }

    @Override
    public GeneralResponse<String> deleteProvider(Integer id) {
        MagicProvider mp = providerRepository.findById(Long.valueOf(id))
                .orElseThrow(() ->new ResourceNotFoundException("Not found"));
        if (mp.getType().describeConstable().isEmpty()){
            return new GeneralResponse<>("Deleted", null);
        }
        throw new BusinessException("Cannot delete if article exist");
    }
}
