package br.com.ekan.beneficiario_api.service;

import br.com.ekan.beneficiario_api.api.BeneficiarioRequest;
import br.com.ekan.beneficiario_api.api.BeneficiarioResponse;

public interface BeneficiarioService {

    BeneficiarioResponse criaBeneficiario(BeneficiarioRequest beneficiarioRequest);
}
