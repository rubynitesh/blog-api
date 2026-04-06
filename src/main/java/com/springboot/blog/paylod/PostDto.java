package com.springboot.blog.paylod;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.Set;

@Data
@Schema(
        description = "post dto model Infromation "
)
public class PostDto
{
        private long id;
        //title should not be null or empty
        //title should have at least 2 charecters.
        @Schema(
                description = "Blog post title"
        )
        @NotEmpty
        @Size(min = 2, message = "Post title should have at leat 2 charecters")
        private String title;

        //Post description should not be null or empty
        //Post description should have at least 10 charecters.

        @Schema(
                description = "Blog post description"
        )
        @NotEmpty
        @Size(min = 10, message = "Post description should have at least 10 charecters")
        private String description;

        //content should not be null or empty

        @Schema(
                description = "Blog post content"
        )
        @NotEmpty
        private String content;
        private Set<CommentDto> comments;

        @Schema(
                description = "Blog Post category"
        )
        private Long categoryId;
}
