package CarDealer.dto;

import CarDealer.model.enums.UserRole;
import lombok.Data;

import java.util.UUID;

@Data
public class UserDTO {
    private UUID id;
    private String name;
    private UserRole role;
}
