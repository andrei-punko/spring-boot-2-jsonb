package by.andd3dfx.templateapp.persistence.dao;

import by.andd3dfx.templateapp.persistence.entities.Article;

import java.util.List;

public interface ArticleRepositoryCustom {

    List<Article> getArticleByCountryNCity(String country, String city);
}
