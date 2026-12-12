package by.andd3dfx.templateapp.persistence.dao;

import by.andd3dfx.templateapp.IntegrationTestInitializer;
import by.andd3dfx.templateapp.persistence.entities.Article;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@ContextConfiguration(initializers = IntegrationTestInitializer.class)
@SpringBootTest
@Transactional
class ArticleRepositoryTest {

    @Autowired
    private ArticleRepository repository;

    private Article entity;
    private Article entity2;
    private Article entity3;

    @BeforeEach
    public void setup() {
        entity = buildArticle("Ivan", "HD");
        entity2 = buildArticle("Vasily", "HD");
        entity3 = buildArticle("Ivan", "4K");
        repository.saveAll(List.of(entity, entity2, entity3));
    }

    @AfterEach
    public void tearDown() {
        repository.deleteAll(List.of(entity, entity2, entity3));
    }

    @Test
    public void findAll() {
        var result = repository.findAll(Pageable.ofSize(2));

        assertThat("Wrong records amount", result.getNumberOfElements(), is(2));
    }

    @Test
    public void findAll_withPageNSizeNSorting() {
        var result = repository.findAll(PageRequest.of(0, 2, Sort.by("title", "summary")));

        assertThat("Wrong records amount", result.getNumberOfElements(), is(2));
        var articles = result.getContent();

        assertThat(articles.get(0).getTitle(), is(entity3.getTitle()));
        assertThat(articles.get(0).getSummary(), is(entity3.getSummary()));

        assertThat(articles.get(1).getTitle(), is(entity.getTitle()));
        assertThat(articles.get(1).getSummary(), is(entity.getSummary()));
    }

    private static Article buildArticle(String title, String summary) {
        var result = new Article();
        result.setTitle(title);
        result.setSummary(summary);
        result.setText("any text");
        result.setAuthor("Some author");
        return result;
    }
}
