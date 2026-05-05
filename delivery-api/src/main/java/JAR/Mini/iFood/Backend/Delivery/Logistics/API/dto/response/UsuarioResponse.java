package JAR.Mini.iFood.Backend.Delivery.Logistics.API.dto.response;

import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.RoleName;
import JAR.Mini.iFood.Backend.Delivery.Logistics.API.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponse {
    private Long id;
    private String nome;
    private String email;
    private RoleName role;

    public static UsuarioResponse fromEntity(Usuario u) {
        return UsuarioResponse.builder()
                .id(u.getId())
                .nome(u.getNome())
                .email(u.getEmail())
                .role(u.getRole())
                .build();
    }
}