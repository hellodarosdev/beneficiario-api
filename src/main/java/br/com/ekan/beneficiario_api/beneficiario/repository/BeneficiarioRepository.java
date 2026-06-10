package br.com.ekan.beneficiario_api.beneficiario.repository;

import br.com.ekan.beneficiario_api.beneficiario.domain.Beneficiario;

import java.util.UUID;
import java.util.List;

public interface BeneficiarioRepository {
    Beneficiario salva(Beneficiario beneficiario);

    void deletaBeneficiario(Beneficiario beneficiario);

    List<Beneficiario> buscaTodosBeneficiarios();

    Beneficiario buscaBeneficiarioAtravesId(UUID idBeneficiario);
}
