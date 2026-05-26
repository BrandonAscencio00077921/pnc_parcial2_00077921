package org.ncapas.parcial2ncapas.domain.dto.response.provider;

import lombok.Data;
import org.ncapas.parcial2ncapas.common.enums.Type;

@Data
public class ProviderResponse {
    private Integer id;
    private String name;
    private Type type;
}
