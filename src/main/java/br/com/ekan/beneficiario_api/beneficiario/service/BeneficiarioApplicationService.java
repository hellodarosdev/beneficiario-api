package br.com.ekan.beneficiario_api.beneficiario.service;

import br.com.ekan.beneficiario_api.beneficiario.api.*;
import br.com.ekan.beneficiario_api.beneficiario.domain.Beneficiario;
import br.com.ekan.beneficiario_api.handler.APIException;
import br.com.ekan.beneficiario_api.beneficiario.repository.BeneficiarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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
    @Override
    public List<BeneficiarioListResponse> buscaTodosBeneficiarios() {
        log.info("[inicia] BeneficiarioApplicationService - buscaTodosBeneficiarios");
        List<Beneficiario> beneficiarios = beneficiarioRepository.buscaTodosBeneficiarios();
        log.info("[finaliza] BeneficiarioApplicationService - buscaTodosBeneficiarios");
        return BeneficiarioListResponse.converte(beneficiarios);
    }

    @Override
    public BeneficiarioDetalhadoResponse buscaBeneficiarioAtravesId(UUID idBeneficiario) {
        log.info("[inicia] BeneficiarioApplicationService - buscaBeneficiarioAtravesId");
        Beneficiario beneficiario = getBeneficiario(idBeneficiario);
        log.info("[finaliza] BeneficiarioApplicationService - buscaBeneficiarioAtravesId");
        return new BeneficiarioDetalhadoResponse(beneficiario);
    }

    private Beneficiario getBeneficiario(UUID idBeneficiario) {
        return beneficiarioRepository.buscaBeneficiarioAtravesId(idBeneficiario);
    }

    @Override
    public void deletaBeneficiarioAtravesId(UUID idBeneficiario) {
        log.info("[inicia] BeneficiarioApplicationService - deletaBeneficiarioAtravesId");
        Beneficiario beneficiario = getBeneficiario(idBeneficiario);
        beneficiarioRepository.deletaBeneficiario(beneficiario);
        log.info("[finaliza] BeneficiarioApplicationService - deletaBeneficiarioAtravesId");
    }

    @Override
    public void patchAlteraBeneficiario(UUID idBeneficiario, BeneficiarioAlteracaoRequest beneficiarioAlteracaoRequest) {
        log.info("[inicia] BeneficiarioApplicationService - patchAlteraBeneficiario");
        Beneficiario beneficiario = getBeneficiario(idBeneficiario);
        if (beneficiario.possuiMesmosDados(beneficiarioAlteracaoRequest)) {
            throw APIException.build(HttpStatus.CONFLICT, "Beneficiário já possui esses dados!");}
        beneficiario.altera(beneficiarioAlteracaoRequest);
        beneficiarioRepository.salva(beneficiario);
        log.info("[finaliza] BeneficiarioApplicationService - patchAlteraBeneficiario");
    }
}
