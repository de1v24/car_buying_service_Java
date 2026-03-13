package CarDealer.model.car;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@AllArgsConstructor

public class Part {
    private final Long id;
    private final String name;
    private final String category;
    private final BigDecimal extraPrice;
    private final Set<String> compatibleModels;

    public boolean isCompatibleWith(String modelName) {
        return compatibleModels.contains(modelName);
    }
}
