package kh.com.kshrd.spring_data_jpa.model.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherRequest {
    private String fullName;
    private String email;
    private String phoneNumber;

}
