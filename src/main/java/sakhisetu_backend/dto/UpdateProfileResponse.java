
package sakhisetu_backend.dto;

public class UpdateProfileResponse {

    private String message;
    private int id;
    private String name;
    private String email;
    private String token;

    public UpdateProfileResponse(String message, int id,
                                 String name, String email,
                                 String token) {
        this.message = message;
        this.id = id;
        this.name = name;
        this.email = email;
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getToken() {
        return token;
    }
}
