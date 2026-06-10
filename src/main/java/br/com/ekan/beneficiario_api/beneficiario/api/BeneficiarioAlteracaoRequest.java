package br.com.ekan.beneficiario_api.beneficiario.api;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class BeneficiarioAlteracaoRequest {
    private String nome;
    private String telefone;
    private LocalDate dataNascimento;
    private Boolean aceitaTermos;
}
