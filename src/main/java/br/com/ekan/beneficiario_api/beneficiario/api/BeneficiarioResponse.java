package br.com.ekan.beneficiario_api.beneficiario.api;

import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class BeneficiarioResponse  {
    private UUID id;

}
