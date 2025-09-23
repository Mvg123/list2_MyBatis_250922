package com.du.list2.service;

import com.du.list2.mapper.CommentMapper;
import com.du.list2.model.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private  final CommentMapper commentMapper;

    public List<Comment> getCommentsByPostId(Long postId){
        return commentMapper.findByPostId(postId);
    }

    public void addComment(Comment comment){
        commentMapper.insert(comment);
    }
}
