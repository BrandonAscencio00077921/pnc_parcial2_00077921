package org.ncapas.parcial2ncapas.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.ncapas.parcial2ncapas.common.enums.Type;

@Getter @Setter
public class ProviderRequest {
    @NotBlank
    private String name;

    @NotBlank
    private Type type;
}
