package br.com.ekan.beneficiario_api.repository;

import br.com.ekan.beneficiario_api.domain.Beneficiario;

import java.util.UUID;
import java.util.List;

public interface BeneficiarioRepository {
    Beneficiario salva(Beneficiario beneficiario);

    void deletaBeneficiario(Beneficiario beneficiario);

    List<Beneficiario> buscaTodosBeneficiarios();

    Beneficiario buscaBeneficiarioAtravesId(UUID idBeneficiario);
}
