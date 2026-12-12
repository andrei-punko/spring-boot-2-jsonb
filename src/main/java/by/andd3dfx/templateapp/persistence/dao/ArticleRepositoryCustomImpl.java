package by.andd3dfx.templateapp.persistence.dao;

import by.andd3dfx.templateapp.dto.LocationDto;
import by.andd3dfx.templateapp.persistence.entities.Article;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import java.io.UncheckedIOException;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ArticleRepositoryCustomImpl implements ArticleRepositoryCustom {

    private static final String SELECT_ARTICLES_BY_LOCATION_QUERY =
            "SELECT * FROM articles a WHERE a.location @> cast(:location as jsonb) ORDER BY a.id";

    private final EntityManager em;
    private final ObjectMapper mapper;

    /**
     * See for reference: https://medium.com/hackernoon/how-to-query-jsonb-beginner-sheet-cheat-4da3aa5082a3
     */
    @Override
    public List<Article> getArticleByCountryNCity(String country, String city) {
        var location = serialize(new LocationDto(country, city));
        return em.createNativeQuery(SELECT_ARTICLES_BY_LOCATION_QUERY, Article.class)
                .setParameter("location", location)
                .getResultList();
    }

    private String serialize(LocationDto location) {
        try {
            return mapper.writeValueAsString(location);
        } catch (JsonProcessingException ex) {
            throw new UncheckedIOException("Could not serialize " + location, ex);
        }
    }
}
