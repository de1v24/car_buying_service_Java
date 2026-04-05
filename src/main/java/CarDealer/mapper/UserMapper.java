package CarDealer.mapper;

import CarDealer.dto.UserDTO;
import CarDealer.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserDTO toDTO(User user);
    List<UserDTO> toDTOList (List<User> users);
}
