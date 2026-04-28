package home.autoai.automation.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * GetAllAnswersRequest
 */

@JsonTypeName("getAllAnswers_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-28T00:13:29.364598340Z[GMT]", comments = "Generator version: 7.15.0")
public class GetAllAnswersRequest {

  private String question;

  public GetAllAnswersRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public GetAllAnswersRequest(String question) {
    this.question = question;
  }

  public GetAllAnswersRequest question(String question) {
    this.question = question;
    return this;
  }

  /**
   * Get question
   * @return question
   */
  @NotNull 
  @Schema(name = "question", example = "Can I drink coffee?", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("question")
  public String getQuestion() {
    return question;
  }

  public void setQuestion(String question) {
    this.question = question;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetAllAnswersRequest getAllAnswersRequest = (GetAllAnswersRequest) o;
    return Objects.equals(this.question, getAllAnswersRequest.question);
  }

  @Override
  public int hashCode() {
    return Objects.hash(question);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetAllAnswersRequest {\n");
    sb.append("    question: ").append(toIndentedString(question)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

