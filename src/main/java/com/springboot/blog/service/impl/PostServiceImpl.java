package com.springboot.blog.service.impl;

import com.springboot.blog.entity.Category;
import com.springboot.blog.entity.Post;
import com.springboot.blog.exception.ResourceNotFoundException;
import com.springboot.blog.paylod.PostDto;
import com.springboot.blog.paylod.PostResponse;
import com.springboot.blog.repository.CategoryRepository;
import com.springboot.blog.repository.PostRepository;
import com.springboot.blog.service.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {


    private ModelMapper mapper;
    private PostRepository postRepository;
    private CategoryRepository categoryRepository;


    public PostServiceImpl(PostRepository postRepository,ModelMapper mapper,
                           CategoryRepository categoryRepository)
    {
        this.postRepository = postRepository;
        this.mapper = mapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public PostDto createPost(PostDto postDto) {
        Category category = categoryRepository.findById(postDto.getCategoryId())
                .orElseThrow(()-> new ResourceNotFoundException("Category","id", postDto.getCategoryId()));
        // we need to convert entity
        Post post = mapToEntity(postDto);
        post.setCategory(category);
        Post newPost = postRepository.save(post);
        //convert entity to dto
        PostDto postResponse = mapToDTO(newPost);
        return postResponse;
    }

    @Override                        //This is the third stape
    public PostResponse getAllPosts(int pageNo,int pageSize, String sortBy,String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();


        //create pageable instance
        Pageable pageable =  PageRequest.of(pageNo,pageSize, Sort.by(sortBy));

        Page<Post> posts = postRepository.findAll(pageable);

        //get content for page object
        List<Post>listOfPost = posts.getContent();

        List<PostDto> content = listOfPost.stream().map(post -> mapToDTO(post)).collect(Collectors.toList());

        PostResponse postResponse = new PostResponse();
        postResponse.setContent(content);
        postResponse.setPageNo(posts.getNumber());
        postResponse.setPageSize(posts.getSize());
        postResponse.setTotalElement(posts.getTotalElements());
        postResponse.setTotalPages(posts.getTotalPages());
        postResponse.setLast(posts.isLast());

        return postResponse;

    }

    @Override
    public PostDto getPostById(Long id) {
        Post post = postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Post","id",id));
        return mapToDTO(post);
    }

    @Override
    public PostDto updatePost(PostDto postDto, Long id) {
        //get post by id from the dataabsae
        Post post = postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Post","id",id));

        Category category =  categoryRepository.findById(postDto.getCategoryId())
                        .orElseThrow(() -> new ResourceNotFoundException("Category","id",postDto.getCategoryId()));
         post.setTitle(postDto.getTitle());
         post.setDescription(postDto.getDescription());
         post.setContent(postDto.getContent());

         post.setCategory(category);
         Post updatePost = postRepository.save(post);
         return mapToDTO(updatePost);
    }

    @Override
    public void dletePostById(Long Id) {
        Post post = postRepository.findById(Id).orElseThrow(()-> new ResourceNotFoundException("Post","id",Id));
        postRepository.delete(post);
    }

    @Override
    public List<PostDto> getPostsByCategory(Long categoryId) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","id",categoryId));

        List <Post> posts = postRepository.findByCategoryId(categoryId);

        return posts.stream().map((post)-> mapToDTO(post))
                .collect(Collectors.toList());
    }


    //cpnverted entity to DTO
    private PostDto mapToDTO(Post post)
    {
        //PostDto postDto = mapper.map(post,PostDto.class);
        PostDto postDto = mapper.map(post,PostDto.class);

      //  PostDto postDeo = new PostDto();

//        postDeo.setId(post.getId());
//        postDeo.setTitle(post.getTitle());
//        postDeo.setDescription(post.getDescription());
//        postDeo.setContent(post.getContent());
        return postDto;
    }

    //converted to dto to entity

    private Post mapToEntity(PostDto postDto)
    {
        //Post post = mapper.map(postDto,Post.class);

        Post post = mapper.map(postDto,Post.class);

//        Post post = new Post();
//        post.setTitle(postDto.getTitle());
//        post.setDescription(postDto.getDescription());
//        post.setContent(postDto.getContent());

        return post;
    }


}
