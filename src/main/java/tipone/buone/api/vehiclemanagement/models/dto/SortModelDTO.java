package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.enums.SortDirection;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SortModelDTO {
    private String field;
    private SortDirection sort;
}