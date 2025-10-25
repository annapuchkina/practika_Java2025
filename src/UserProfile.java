import java.util.List;

public class UserProfile {
    @JsonField(name = "user_name")
    private String name;

    @JsonField(name = "age")
    private int age;

    @JsonField(name = "email")
    private String email;

    private String password;

    public UserProfile(String name, int age, String email, String password) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.password = password;
    }
}
