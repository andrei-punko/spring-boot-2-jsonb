package by.andd3dfx.templateapp.persistence.dao;

import by.andd3dfx.templateapp.persistence.entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ArticleRepository extends CrudRepository<Article, Long>, ArticleRepositoryCustom {

    @Override
    List<Article> getArticleByCountryNCity(String country, String city);

    Page<Article> findAll(Pageable pageable);
}
