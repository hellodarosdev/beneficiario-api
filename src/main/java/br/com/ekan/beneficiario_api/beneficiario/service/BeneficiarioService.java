package br.com.ekan.beneficiario_api.beneficiario.service;

import br.com.ekan.beneficiario_api.beneficiario.api.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface BeneficiarioService {

    BeneficiarioResponse criaBeneficiario(BeneficiarioRequest beneficiarioRequest);

    List<BeneficiarioListResponse> buscaTodosBeneficiarios();

    BeneficiarioDetalhadoResponse buscaBeneficiarioAtravesId(UUID idBeneficiario);

    void deletaBeneficiarioAtravesId(UUID idBeneficiario);

    void patchAlteraBeneficiario(UUID idBeneficiario, @Valid BeneficiarioAlteracaoRequest beneficiarioAlteracaoRequest);
}
