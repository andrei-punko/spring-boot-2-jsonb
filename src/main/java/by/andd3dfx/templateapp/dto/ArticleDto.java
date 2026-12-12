package by.andd3dfx.templateapp.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Null;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonInclude(Include.NON_NULL)
public class ArticleDto {

    @Null(message = "Article id shouldn't be present")
    @Schema(description = "The database generated article ID")
    private Long id;

    @NotNull(message = "Title should be populated")
    @Size(min = 1, max = 100, message = "Title length must be between 1 and 100")
    @Schema(description = "Article's title", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @Size(max = 255, message = "Summary length shouldn't be greater than 255")
    @Schema(description = "Article's summary")
    private String summary;

    @NotNull(message = "Text should be populated")
    @Size(min = 1, message = "Text length should be 1 at least")
    @Schema(description = "Article's text", requiredMode = Schema.RequiredMode.REQUIRED)
    private String text;

    @NotNull(message = "Author should be populated")
    @Schema(description = "Article's author", requiredMode = Schema.RequiredMode.REQUIRED)
    private String author;

    @Schema(description = "Article's location")
    private LocationDto location;

    @Null(message = "DateCreated shouldn't be populated")
    @Schema(description = "Date & time of article creation")
    private LocalDateTime dateCreated;

    @Null(message = "DateUpdated shouldn't be populated")
    @Schema(description = "Date & time of article update")
    private LocalDateTime dateUpdated;
}
