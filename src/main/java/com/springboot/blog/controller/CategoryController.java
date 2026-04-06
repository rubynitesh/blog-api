package com.springboot.blog.controller;

import com.springboot.blog.entity.Category;
import com.springboot.blog.paylod.CategoryDto;
import com.springboot.blog.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(
        name = "CRUD REST API for category Resource"
)
public class CategoryController
{
    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //Build add categoryREST API

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Create category REST API",
            description = "create category REST API is use to save the category into the database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Http status 201 created"
    )
    @SecurityRequirement(
            name="Bearer Authentication"
    )
    public ResponseEntity<CategoryDto> addCategory(@RequestBody CategoryDto categoryDto)
    {
        CategoryDto savedCategory =  categoryService.addCategory(categoryDto);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    //Build get category REST API
    @GetMapping("{id}")
    @Operation(
            summary = "Get category by id in REST API",
            description = "Get category by id REST API is used to get single "
    )
    @ApiResponse(
            responseCode = "200",
            description = "Https status 200 sucsess"
    )

    public  ResponseEntity<CategoryDto> getCategory(@PathVariable("id") Long categoryId)
    {
        CategoryDto categoryDto =  categoryService.getCategory(categoryId);
        return ResponseEntity.ok(categoryDto);
    }
    //Bild get all catory REST API

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getCategoryes()
    {
        return ResponseEntity.ok(categoryService.getAllCategory());
    }
    //Build update category REST API
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(
            name = "Barer Authentication"
    )
    @Operation(
            summary = "Update category REST API",
            description = "Update category REST API is used to update a particular category in the database"
    )

    @ApiResponse
            (
                    responseCode = "200",
                    description = "Https status 200 sucesss"
            )
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto categoryDto,
                                                     @PathVariable("id") Long categoryId)
    {
        return ResponseEntity.ok(categoryService.updateCategory(categoryDto,categoryId));
    }

    //Build REST API to delete the category data

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("{id}")
    @SecurityRequirement(
            name = "Barer Authentication"
    )

    @Operation(
            summary = "Delete category REST API",
            description = "Delete category REST API is used to delete a particular category from database"
    )
    public ResponseEntity<String> deletCategryById(@PathVariable("id") Long categoryId)
    {
        categoryService.deletCatoryById(categoryId);
        return new ResponseEntity<>("Category entity deleted Sucessefully.", HttpStatus.OK);
    }
}
