package data.model.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreationResponse {
    private Integer code;
    private String type;
    private String message;
}
