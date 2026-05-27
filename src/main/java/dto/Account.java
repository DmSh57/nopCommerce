package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;


@AllArgsConstructor
@Getter
@Builder
@ToString
public class Account {

    @Builder.Default
    private final String name = "test";
    @Builder.Default
    private final String phone = "";
    @Builder.Default
    private final String fax = "";
    @Builder.Default
    private final String website = "";
    @Builder.Default
    private final String street = "";
    @Builder.Default
    private final String type = "";
    @Builder.Default
    private final String industry = "";
}
