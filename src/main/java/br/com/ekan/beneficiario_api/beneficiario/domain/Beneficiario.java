package br.com.ekan.beneficiario_api.beneficiario.domain;

import br.com.ekan.beneficiario_api.beneficiario.api.BeneficiarioAlteracaoRequest;
import br.com.ekan.beneficiario_api.beneficiario.api.BeneficiarioRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PUBLIC)
@Getter
@Entity
public class Beneficiario {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "uuid", name = "idBeneficiario", updatable = false, unique = true, nullable = false)
    private UUID id;
    @NotBlank
    private String nome;
    @NotBlank
    @Column(unique = true)
    private String telefone;
    @NotNull
    private LocalDate dataNascimento;
    private LocalDateTime dataInclusao;
    private LocalDateTime dataAtualizacao;
    @NotNull
    private Boolean aceitaTermos;

    public Beneficiario(BeneficiarioRequest beneficiarioRequest) {
        this.aceitaTermos = beneficiarioRequest.getAceitaTermos();
        this.dataNascimento = beneficiarioRequest.getDataNascimento();
        this.nome = beneficiarioRequest.getNome();
        this.telefone = beneficiarioRequest.getTelefone();
        this.dataInclusao = LocalDateTime.now();
    }


    public void altera(BeneficiarioAlteracaoRequest beneficiarioAlteracaoRequest) {
        this.aceitaTermos = beneficiarioAlteracaoRequest.getAceitaTermos();
        this.dataNascimento = beneficiarioAlteracaoRequest.getDataNascimento();
        this.nome = beneficiarioAlteracaoRequest.getNome();
        this.telefone = beneficiarioAlteracaoRequest.getTelefone();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public boolean possuiMesmosDados(BeneficiarioAlteracaoRequest request) {
        return Objects.equals(this.nome, request.getNome())
                && Objects.equals(this.telefone, request.getTelefone())
                && Objects.equals(this.dataNascimento, request.getDataNascimento())
                && Objects.equals(this.aceitaTermos, request.getAceitaTermos());
    }
}
