package org.ncapas.parcial2ncapas.services;

import org.ncapas.parcial2ncapas.domain.dto.request.ProviderRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.GeneralResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.provider.ProviderResponse;

public interface ProviderService {
    GeneralResponse<ProviderResponse> createProvider(ProviderRequest dto);
    GeneralResponse<ProviderResponse> getProviderById(Integer id);
    GeneralResponse<ProviderResponse> updateProvider(ProviderRequest dto);
    GeneralResponse<String> deleteProvider(Integer id);
}
