package com.springboot.blog.service;

import com.springboot.blog.entity.Post;
import com.springboot.blog.paylod.PostDto;
import com.springboot.blog.paylod.PostResponse;

import java.util.List;

public interface PostService {

    public PostDto createPost(PostDto postDto);

    //int pageNo,int pageSize in pageination this is 2 second stap
    public PostResponse getAllPosts(int pageNo, int pageSize,String sortBy,String sortDir);

    public PostDto getPostById(Long id);
    public PostDto updatePost(PostDto postDto, Long id);
    void dletePostById(Long Id);

    List<PostDto> getPostsByCategory(Long categoryId);

}
