package tgs.springframework.spring_6_webapp.services;

import tgs.springframework.spring_6_webapp.domain.Author;
import tgs.springframework.spring_6_webapp.repositories.AuthorRepository;

public class AuthorServiceImpl implements AuthorService{

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }


    @Override
    public Iterable<Author> findAll() {
        return authorRepository.findAll();
    }
}
