package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Endereco;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnderecoResponse {
    private Long id;
    private String rua;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;
    private Double latitude;
    private Double longitude;

    public static EnderecoResponse fromEntity(Endereco e) {
        return EnderecoResponse.builder()
                .id(e.getId())
                .rua(e.getRua())
                .numero(e.getNumero())
                .cidade(e.getCidade())
                .estado(e.getEstado())
                .cep(e.getCep())
                .latitude(e.getLatitude())
                .longitude(e.getLongitude())
                .build();
    }
}