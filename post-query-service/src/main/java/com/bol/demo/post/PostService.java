package com.bol.demo.post;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;

/**
 * PostService
 */
@ApplicationScoped
public class PostService {


    private final Logger logger = LoggerFactory.getLogger(getClass());


    @Inject
    ElasticsearchClient elasticsearchClient;

    public void createPost(Post post) throws IOException {
        elasticsearchClient.createPost(post);

    }

    @Incoming("post-read")
    public void read(String post) throws IOException {
        logger.info("---- Post Receieved {} ------", post);
        elasticsearchClient.createPost(post);
    }

    public String searchpostByName(String name) throws IOException {
        return elasticsearchClient.searchPostByName(name);

    }
}