package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateGaming_GearDTO {
    @NotBlank(message = "mã sản phẩm không được trống")
    private String product_name;
    @NotBlank(message = "mã code game không được trống")
    private String serial_code;
    @NotNull(message = "giá sản phẩm không được trống")
    @Min(value = 0, message = "giá game lớn hơn 0")
    private Double price;
}
