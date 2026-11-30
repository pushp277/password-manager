package com.kekkaishield.passwordManager.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.kekkaishield.passwordManager.model.GetPasswordResponsePasswordsInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * GetPasswordResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-30T12:01:09.624439053Z[Etc/UTC]", comments = "Generator version: 7.25.0-SNAPSHOT")
public class GetPasswordResponse {

  private List<@Valid GetPasswordResponsePasswordsInner> passwords = new ArrayList<>();

  public GetPasswordResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public GetPasswordResponse(List<@Valid GetPasswordResponsePasswordsInner> passwords) {
    this.passwords = passwords;
  }

  public GetPasswordResponse passwords(List<@Valid GetPasswordResponsePasswordsInner> passwords) {
    this.passwords = passwords;
    return this;
  }

  public GetPasswordResponse addPasswordsItem(GetPasswordResponsePasswordsInner passwordsItem) {
    if (this.passwords == null) {
      this.passwords = new ArrayList<>();
    }
    this.passwords.add(passwordsItem);
    return this;
  }

  /**
   * Get passwords
   * @return passwords
   */
  @NotNull @Valid 
  @Schema(name = "passwords", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("passwords")
  public List<@Valid GetPasswordResponsePasswordsInner> getPasswords() {
    return passwords;
  }

  @JsonProperty("passwords")
  public void setPasswords(List<@Valid GetPasswordResponsePasswordsInner> passwords) {
    this.passwords = passwords;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetPasswordResponse getPasswordResponse = (GetPasswordResponse) o;
    return Objects.equals(this.passwords, getPasswordResponse.passwords);
  }

  @Override
  public int hashCode() {
    return Objects.hash(passwords);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetPasswordResponse {\n");
    sb.append("    passwords: ").append(toIndentedString(passwords)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

