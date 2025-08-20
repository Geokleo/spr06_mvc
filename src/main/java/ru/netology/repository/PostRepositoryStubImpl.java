package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.List;
import java.util.Optional;

@Repository
public class PostRepositoryStubImpl implements PostRepository {
    public List<Post> all() {
        return List.copyOf(posts.values());
    }

    public Optional<Post> getById(long id) {
        return java.util.Optional.ofNullable(posts.get(id));
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
            return post;
        } else {
            long id = post.getId();
            if (posts.containsKey(id)) {
                posts.put(id, post);
                return post;
            } else {
                throw new NotFoundException("Post with id " + id + " not found");
            }
        }
    }

    public void removeById(long id) {
        posts.remove(id);
    }
}
