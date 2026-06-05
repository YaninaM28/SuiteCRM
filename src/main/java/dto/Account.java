package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class Account {

    @Builder.Default
    private String name = "test";
    @Builder.Default
    private String phone = "";
    @Builder.Default
    private String fax = "";
    private String street = "";
    @Builder.Default
    private String description = "";
    @Builder.Default
    private String type = "";
    @Builder.Default
    private String industry = "";
    @Builder.Default
    private String email = "";
}