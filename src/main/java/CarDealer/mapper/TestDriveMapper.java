package CarDealer.mapper;

import CarDealer.dto.TestDriveDTO;
import CarDealer.model.TestDrive.TestDriveRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestDriveMapper {

    @Mapping(source = "client.id", target = "clientId")
    @Mapping(source = "car.id", target = "carId")
    TestDriveDTO toDTO(TestDriveRequest entity);

    List<TestDriveDTO> toDTOList(List<TestDriveRequest> entities);
}
