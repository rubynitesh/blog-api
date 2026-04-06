package com.springboot.blog.repository;

import com.springboot.blog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post,Long>
{
    //no need to write any code here because spring dataJpa will do intarnaly
    List<Post> findByCategoryId(Long categoryId);

}

























