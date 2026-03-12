package CarDealer.model.car;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@AllArgsConstructor

public class CarConfiguration {
    private final CarModel model;
    private final Map<String, Part> selectedParts;

    public BigDecimal getTotalPrice() {
        return selectedParts.values().stream().map(Part::getExtraPrice).reduce(model.getBasePrice(), BigDecimal::add);
    }
}
