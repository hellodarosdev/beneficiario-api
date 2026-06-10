package br.com.ekan.beneficiario_api.beneficiario.infra;

import br.com.ekan.beneficiario_api.beneficiario.domain.Beneficiario;
import br.com.ekan.beneficiario_api.handler.APIException;
import br.com.ekan.beneficiario_api.beneficiario.repository.BeneficiarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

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
    @Override
    public List<Beneficiario> buscaTodosBeneficiarios() {
        log.info("[inicia] BeneficiarioInfraRepository - buscaTodosBeneficiarios");
        List<Beneficiario> todosBeneficiarios = beneficiarioSpringDataJPARepository.findAll();
        log.info("[finaliza] BeneficiarioInfraRepository - buscaTodosBeneficiarios");
        return todosBeneficiarios;
    }

    @Override
    public Beneficiario buscaBeneficiarioAtravesId(UUID idBeneficiario) {
        log.info("[inicia] BeneficiarioInfraRepository - buscaBeneficiarioAtravesId");
        Beneficiario beneficiario = beneficiarioSpringDataJPARepository.findById(idBeneficiario)
                .orElseThrow(() -> APIException.build(
                        HttpStatus.NOT_FOUND,
                        "Beneficiário não encontrado!"));
        log.info("[finaliza] BeneficiarioInfraRepository - buscaBeneficiarioAtravesId");
        return beneficiario;
    }

    @Override
    public void deletaBeneficiario(Beneficiario beneficiario) {
        log.info("[inicia] BeneficiarioInfraRepository - deletaBeneficiario");
        beneficiarioSpringDataJPARepository.delete(beneficiario);
        log.info("[finaliza] BeneficiarioInfraRepository - deletaBeneficiario");
    }
}
