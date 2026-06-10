package br.com.ekan.beneficiario_api.beneficiario.api;

import br.com.ekan.beneficiario_api.beneficiario.domain.Beneficiario;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

    @Getter
    public class BeneficiarioDetalhadoResponse {
        private UUID id;
        private String nome;
        private String telefone;
        private LocalDate dataNacimento;
        private LocalDateTime dataInclusao;
        private LocalDateTime dataAtualizacao;
        private Boolean aceitaTermos;

        public BeneficiarioDetalhadoResponse(Beneficiario beneficiario) {
            this.id = beneficiario.getId();
            this.nome = beneficiario.getNome();
            this.telefone = beneficiario.getTelefone();
            this.dataNacimento = beneficiario.getDataNascimento();
            this.dataInclusao = beneficiario.getDataInclusao();
            this.dataAtualizacao = beneficiario.getDataAtualizacao();
            this.aceitaTermos = beneficiario.getAceitaTermos();
        }
    }

