package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;


@AllArgsConstructor
@Getter
@Builder
@ToString
public class Contact {
    @Builder.Default
    private final String firstName = "test";
    @Builder.Default
    private final String lastName = "test1";
    @Builder.Default
    private final String jobTitle = "";
    @Builder.Default
    private final String mobile = "";
    @Builder.Default
    private final String department = "";
    @Builder.Default
    private final String fax = "";
    @Builder.Default
    private final String email = "";
    @Builder.Default
    private final String officePhone = "";
}
