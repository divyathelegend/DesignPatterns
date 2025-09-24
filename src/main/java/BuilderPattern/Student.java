package BuilderPattern;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Builder
@Data
@ToString
public class Student {
    int age;
    String name;
    String address;
    String phoneNumber;
    String email;
    String course;
    String university;
}
