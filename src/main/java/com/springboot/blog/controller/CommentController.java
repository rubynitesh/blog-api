package com.springboot.blog.controller;

import com.springboot.blog.paylod.CommentDto;
import com.springboot.blog.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
@Tag(
        name = "CRUD REST API for comment Resource"
)
public class CommentController {

    @Autowired
    private CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/posts/{postId}/comments")
    @Operation(
            summary = "create comment REST API",
            description = "create comment REST API is used to save comment into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Http status 201 created"
    )
    @SecurityRequirement(
            name = "Bear Authentication"
    )
    public ResponseEntity<CommentDto> createComment(@PathVariable(value = "postId") Long postid,
                                                    @Valid @RequestBody CommentDto commentDto)
    {
        return new ResponseEntity<>(commentService.createComment(postid,commentDto), HttpStatus.CREATED);
    }

    @GetMapping("/post/{postId}/comments")
    @Operation(
            summary = "Get comment  by id REST API",
            description = "Get comment by id REST API is used to get single comment from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucess"
    )
    public List<CommentDto> getCommentByPostId(@PathVariable(value = "postId") Long postId)
    {
        return commentService.getCommentByPostId(postId);
    }

    @Operation(
            summary = "Get comment by Id REST API",
            description = "Get comment by id REST API is used to get single comment from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Https status 200 sucsess"
    )
    @GetMapping("/post/{postId}/comments/{id}")
  public ResponseEntity<CommentDto> getCommentById(@PathVariable(value = "postId") Long postId,
                                                   @PathVariable(value = "id") Long commentId)
  {
      CommentDto commentDto = commentService.getCommentById(postId, commentId);
      return new ResponseEntity<>(commentDto, HttpStatus.OK);
  }

  //Update comment by id

    @PreAuthorize("hasRole('ADMIN')")
  @PutMapping("/posts/{postId}/comments/{id}")
    @SecurityRequirement(
            name = "Barer Authentication"
    )
    @Operation(
            summary = "Update comment REST API",
            description = "update comment REST API is used to update a particular comment in the database"
    )

    @ApiResponse(
            responseCode = "200",
            description = "Http status 200 sucsess"
    )
  public  ResponseEntity<CommentDto> updateComment(@PathVariable(value = "postId") Long postId,
                                                   @PathVariable(value = "id") Long commentId,
                                                  @Valid @RequestBody CommentDto commentDto)
  {
      CommentDto updateComment = commentService.updateComment(postId,commentId,commentDto);
      return new ResponseEntity<>(updateComment,HttpStatus.OK);
  }

  //Delete comment REST API

    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(
            name = "Barer Authentication"
    )
    @Operation(
            summary = "Delete comment REST API",
            description = "delete comment REST API is used to delete a particular comment from database"
    )

  @DeleteMapping("/posts/{postId}/comments/{id}")
  public ResponseEntity<String> deleteComment(@PathVariable("postId") Long postId,
                                              @PathVariable("id") Long commentId)
  {
      commentService.deleteComment(postId,commentId);
      return new ResponseEntity<>("comment  entity deleted Sucessefully",HttpStatus.OK);
  }

}
