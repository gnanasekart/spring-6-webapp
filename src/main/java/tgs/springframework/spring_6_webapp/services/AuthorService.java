package tgs.springframework.spring_6_webapp.services;

import tgs.springframework.spring_6_webapp.domain.Author;

public interface AuthorService {

    Iterable<Author> findAll();
}
