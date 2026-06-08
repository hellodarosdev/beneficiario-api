package br.com.ekan.beneficiario_api.infra;

import br.com.ekan.beneficiario_api.domain.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BeneficiarioSpringDataJPARepository extends JpaRepository<Beneficiario, UUID> {
    Optional<Beneficiario> findById(UUID idBeneficiario);
}
