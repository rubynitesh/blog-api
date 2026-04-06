package com.springboot.blog.paylod;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CommentDto {

    private long id;
    //name sholud not be null or empty
    @NotEmpty(message = "Name sholud not be null or empty")
    private  String name;

    //email should not be null or empty
    //email fild validation
    @NotEmpty(message = "email should not be null or empty")
    @Email
    private  String email;

    //comment body should not be null or empty
    //comment body must be minimum 10 characters
    @NotEmpty
    @Size(min = 10,message = "comment body must be minimum 10 characters")
    private  String body;

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBody() {
        return body;
    }
}
