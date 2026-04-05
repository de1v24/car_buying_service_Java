package CarDealer.mapper;

import CarDealer.dto.CustomOrderDTO;
import CarDealer.dto.InStockOrderDTO;
import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    @Mapping(source = "client.id", target = "clientId")
    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(source = "car.id", target = "carId")
    InStockOrderDTO toInStockOrderDTO(InStockOrder order);

    List<InStockOrderDTO> toInStockOrderDTOList(List<InStockOrder> orders);

    @Mapping(source = "client.id", target = "clientId")
    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(source = "configuration.id", target = "configurationId")
    CustomOrderDTO toCustomOrderDTO(CustomOrder order);

    List<CustomOrderDTO> toCustomOrderDTOList(List<CustomOrder> orders);
}
