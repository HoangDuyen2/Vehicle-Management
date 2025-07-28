package tipone.buone.api.vehiclemanagement.models.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;

import java.util.List;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerSearchDTO {
    @Valid
    private PaginationDTO pagination;
    private List<SortModelDTO> sortedBy;
    @Size(max = 100, message = MessageConstant.KEY_WORD_TOO_LONG)
    private String searchedBy;
}