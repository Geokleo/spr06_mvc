package ru.netology.repository;

import ru.netology.model.Post;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.List;
import java.util.stream.Collectors;
import ru.netology.exception.NotFoundException;

public interface PostRepository {
  final ConcurrentHashMap<Long, Post> posts = new ConcurrentHashMap<>();
  final AtomicLong idCounter = new AtomicLong(1);

  public List<Post> all();

  public java.util.Optional<Post> getById(long id);

  public Post save(Post post);

  public void removeById(long id);
}