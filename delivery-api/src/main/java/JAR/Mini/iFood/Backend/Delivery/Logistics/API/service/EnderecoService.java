package JAR.Mini.iFood.Backend.Delivery.Logistics.API.service;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.request.EnderecoRequest;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response.EnderecoResponse;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.exception.ResourceNotFoundException;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Endereco;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.repository.EnderecoRepository;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final SecurityUtils      securityUtils;

    public EnderecoResponse create(EnderecoRequest request) {
        Usuario usuario = securityUtils.getAuthenticatedUser();

        Endereco endereco = Endereco.builder()
                .rua(request.getRua())
                .numero(request.getNumero())
                .cidade(request.getCidade())
                .estado(request.getEstado())
                .cep(request.getCep())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .usuario(usuario)
                .build();

        return EnderecoResponse.fromEntity(enderecoRepository.save(endereco));
    }

    public List<EnderecoResponse> listMyAddresses() {
        Usuario usuario = securityUtils.getAuthenticatedUser();
        return enderecoRepository.findByUsuarioId(usuario.getId())
                .stream()
                .map(EnderecoResponse::fromEntity)
                .toList();
    }

    public Endereco findEntityById(Long id) {
        return enderecoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Endereço", id));
    }
}