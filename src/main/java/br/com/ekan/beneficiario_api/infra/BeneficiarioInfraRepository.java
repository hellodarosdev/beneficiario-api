package br.com.ekan.beneficiario_api.infra;

import br.com.ekan.beneficiario_api.domain.Beneficiario;
import br.com.ekan.beneficiario_api.handler.APIException;
import br.com.ekan.beneficiario_api.repository.BeneficiarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

@Repository
@Log4j2
@RequiredArgsConstructor
public class BeneficiarioInfraRepository implements BeneficiarioRepository {
    private final BeneficiarioSpringDataJPARepository beneficiarioSpringDataJPARepository;

    @Override
    public Beneficiario salva(Beneficiario beneficiario) {
        log.info("[inicia] BeneficiarioInfraRepository - salva");
        try {
            beneficiarioSpringDataJPARepository.save(beneficiario);
        } catch (DataIntegrityViolationException e) {
            throw APIException.build(HttpStatus.BAD_REQUEST, "Existem dados duplicados");
        }
        log.info("[finaliza] BeneficiarioInfraRepository - salva");
        return beneficiario;    }
}
