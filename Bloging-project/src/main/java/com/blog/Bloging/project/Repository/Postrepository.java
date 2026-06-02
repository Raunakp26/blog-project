package com.blog.Bloging.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.blog.Bloging.project.Model.Post;
public interface Postrepository extends JpaRepository<Post,Integer> {

}
