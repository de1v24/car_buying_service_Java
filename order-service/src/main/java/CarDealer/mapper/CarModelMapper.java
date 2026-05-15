package CarDealer.mapper;


import CarDealer.dto.CarModelDTO;
import CarDealer.model.car.CarModel;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CarModelMapper {
    CarModelDTO toDTO(CarModel entity);
    List<CarModelDTO> toDTOList (List<CarModel> entities);
}
