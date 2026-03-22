package com.bookstore.jpa.models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_BOOK")
public class BookModel implements Serializable {
    
    private   static final long serialVersionUID = 1l;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToOne
    @JoinColumn(name = "publisher_id")
    private PublisherModel publisher;

    @ManyToMany
    @JoinTable(
        name = "tb_book_author",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns= @JoinColumn(name = "author_id"))
    private Set<AuthorModel> authors = new HashSet<>();


    @OneToOne(mappedBy="book", cascade = CascadeType.ALL)
    private ReviewModel review;


    public ReviewModel getReview(){
        return this.review;
    }
    public void setReview(ReviewModel review){
        this.review =review;
    }


    public Set<AuthorModel> getAuthors() {
        return authors;
    }
    public void setAuthors(Set<AuthorModel> authors) {
        this.authors = authors;
    }
    
    public UUID getId() {
        return id;
    }
    public void setId(UUID id){
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public PublisherModel getPublisher() {
        return publisher;
    }
    public void setPublisher(PublisherModel publisher) {
        this.publisher = publisher;
    }
}
