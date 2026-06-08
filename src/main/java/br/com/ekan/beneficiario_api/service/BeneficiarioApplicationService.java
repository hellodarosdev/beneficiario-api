package br.com.ekan.beneficiario_api.service;

import br.com.ekan.beneficiario_api.api.BeneficiarioRequest;
import br.com.ekan.beneficiario_api.api.BeneficiarioResponse;
import br.com.ekan.beneficiario_api.domain.Beneficiario;
import br.com.ekan.beneficiario_api.repository.BeneficiarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
@RequiredArgsConstructor
public class BeneficiarioApplicationService implements BeneficiarioService{
    private final BeneficiarioRepository beneficiarioRepository;

    @Override
    public BeneficiarioResponse criaBeneficiario(BeneficiarioRequest beneficiarioRequest) {
        log.info("[inicia] BeneficiarioApplicationService - criaBeneficiario ");
        Beneficiario beneficiario = beneficiarioRepository.salva(new Beneficiario(beneficiarioRequest));
        log.info("[finaliza] BeneficiarioApplicationService - criaBeneficiario ");
        return BeneficiarioResponse.builder()
                .id(beneficiario.getId())
                .build();
    }
}
