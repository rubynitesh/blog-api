package com.springboot.blog.controller;

import com.springboot.blog.paylod.PostDto;
import com.springboot.blog.paylod.PostResponse;
import com.springboot.blog.service.PostService;
import com.springboot.blog.utils.AppConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@Tag(
        name = "CRUD REST API for Post Resource"
)
public class PostController
{
    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // create blockpost REST API
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @Operation(
            summary = "create post REST API",
            description = "create post REST API is used to save post into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Http status 201 created"
    )
    @SecurityRequirement(
            name = "Bear Authentication"
    )
    public ResponseEntity<PostDto> craetePost(@Valid @RequestBody PostDto postDto)
    {
        return new ResponseEntity<>(postService.createPost(postDto), HttpStatus.CREATED);
    }

    //get all post APi

    @Operation(
            summary = "Get All RESP API",
            description = "Get all post REST API is used to fetch all the posts from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucess"
    )
    @GetMapping
    public PostResponse getAllPosts( //This is a first 1 stape is pagination in spring boot
                                     @RequestParam(value = "pageNo", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
                                     @RequestParam(value = "pageSize",defaultValue = AppConstants.DEFAULT_PAGE_SIZE,required = false) int pageSize,
                                     @RequestParam(value = "sortBy",defaultValue = AppConstants.DEFAULT_SORT_BY,required = false) String sortBy,
                                     @RequestParam(value = "sortDir", defaultValue = AppConstants.DEFAULT_SORT_DIRECTION, required = false) String sortDir
    )
    {
        System.out.println("*********");
        return postService.getAllPosts(pageNo,pageSize,sortBy,sortDir);
    }

    @Operation(
            summary = "Get post  by id REST API",
            description = "Get post by id REST API is used to get single post from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucess"
    )
    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    //Update post by id rest API
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    @SecurityRequirement(
            name = "Bear Authentication"
    )
    @Operation(
            summary = "update post REST API",
            description = "update post REST is used to update a particular post in the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucess"
    )
    public ResponseEntity<PostDto> updatePost(@Valid @RequestBody PostDto postDto,@PathVariable(name = "id") Long id)
    {
        PostDto postResponse = postService.updatePost(postDto,id);
        return new ResponseEntity<>(postResponse,HttpStatus.OK);
    }

//delete post REST APi

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @SecurityRequirement(
            name = "Bear Authentication"
    )
    @Operation(
            summary = "Delete REST API",
            description = "Delete post REST API is used to delete a particular post from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucess"
    )
    public ResponseEntity<String>dletePost(@PathVariable(name = "id") Long id)
    {
      postService.dletePostById(id);
      return new ResponseEntity<>("Post entity deleted Sucessefully.", HttpStatus.OK);
    }

    //Build get post by category REST API
    //http://localhost:8989/api/post/category/3
    @GetMapping("/category/{id}")
    public ResponseEntity<List<PostDto>> getPostByCategory(@PathVariable("id") Long categoryId)
    {
        List<PostDto> postDtos =  postService.getPostsByCategory(categoryId);

        return ResponseEntity.ok(postDtos);
    }
}
