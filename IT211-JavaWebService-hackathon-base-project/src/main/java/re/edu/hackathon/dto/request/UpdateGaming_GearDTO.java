package re.edu.hackathon.dto.request;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import re.edu.hackathon.common.Type;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UpdateGaming_GearDTO {
    @NotBlank(message = "mã sản phẩm không được trống")
    private String product_name;
    @NotBlank(message = "mã code game không được trống")
    private String serial_code;
    @NotNull(message = "giá sản phẩm không được trống")
    @Min(value = 0, message = "giá game lơn hơn 0")
    private Double price;
    @Enumerated(EnumType.STRING)
    private Type type;
}
