package br.com.ekan.beneficiario_api.repository;

import br.com.ekan.beneficiario_api.domain.Beneficiario;

public interface BeneficiarioRepository {
    Beneficiario salva(Beneficiario beneficiario);
}
