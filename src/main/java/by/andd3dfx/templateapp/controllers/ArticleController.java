package by.andd3dfx.templateapp.controllers;

import by.andd3dfx.templateapp.dto.ArticleDto;
import by.andd3dfx.templateapp.dto.ArticleUpdateDto;
import by.andd3dfx.templateapp.error.exception.BadRequestException;
import by.andd3dfx.templateapp.services.IArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import javax.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/articles")
public class ArticleController {

    private final IArticleService articleService;

    @Operation(summary = "Create new article")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Article successfully created"),
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleDto createArticle(
        @Parameter(description = "New article's data")
        @Validated
        @RequestBody ArticleDto newArticleDto
    ) {
        return articleService.create(newArticleDto);
    }

    @Operation(summary = "Get articles by location")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Articles successfully retrieved"),
            @ApiResponse(responseCode = "400", description = "Neither country nor city is specified"),
    })
    @GetMapping
    public List<ArticleDto> getArticlesByLocation(
            @RequestParam(required = false, name = "country") String country,
            @RequestParam(required = false, name = "city") String city) {
        if (country == null && city == null) {
            throw new BadRequestException("At least one of 'country' or 'city' parameters should be specified");
        }
        return articleService.getArticleByLocation(country, city);
    }

    @Operation(summary = "Get article by id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Article successfully retrieved"),
        @ApiResponse(responseCode = "404", description = "Article not found"),
    })
    @GetMapping("/{id}")
    public ArticleDto readArticle(
        @Parameter(description = "Article's id")
        @NotNull
        @PathVariable Long id
    ) {
        return articleService.get(id);
    }

    @Operation(summary = "Update article")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Article successfully updated"),
        @ApiResponse(responseCode = "404", description = "Article not found"),
    })
    @PatchMapping("/{id}")
    public ArticleDto updateArticle(
        @Parameter(description = "Article's id")
        @NotNull
        @PathVariable Long id,
        @Parameter(description = "Updated fields of article")
        @Validated
        @RequestBody ArticleUpdateDto articleUpdateDto
    ) {
        return articleService.update(id, articleUpdateDto);
    }

    @Operation(summary = "Delete article by id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Article successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Article not found"),
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteArticle(
        @Parameter(description = "Article's id")
        @NotNull
        @PathVariable Long id
    ) {
        articleService.delete(id);
    }

    @Operation(summary = "Read articles paged")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Articles successfully retrieved"),
    })
    @GetMapping("/all")
    public Slice<ArticleDto> readArticlesPaged(
            @ParameterObject
            @PageableDefault(size = 50)
            @SortDefault(sort = "title")
            Pageable pageable
    ) {
        return articleService.getAll(pageable);
    }
}
