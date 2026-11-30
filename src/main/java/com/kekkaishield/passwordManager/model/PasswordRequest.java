package com.kekkaishield.passwordManager.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PasswordRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-30T12:01:09.624439053Z[Etc/UTC]", comments = "Generator version: 7.25.0-SNAPSHOT")
public class PasswordRequest {

  private String securityLevel;

  private String passwordKey;

  private String passwordValue;

  public PasswordRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PasswordRequest(String securityLevel, String passwordKey, String passwordValue) {
    this.securityLevel = securityLevel;
    this.passwordKey = passwordKey;
    this.passwordValue = passwordValue;
  }

  public PasswordRequest securityLevel(String securityLevel) {
    this.securityLevel = securityLevel;
    return this;
  }

  /**
   * Get securityLevel
   * @return securityLevel
   */
  @NotNull 
  @Schema(name = "securityLevel", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("securityLevel")
  public String getSecurityLevel() {
    return securityLevel;
  }

  @JsonProperty("securityLevel")
  public void setSecurityLevel(String securityLevel) {
    this.securityLevel = securityLevel;
  }

  public PasswordRequest passwordKey(String passwordKey) {
    this.passwordKey = passwordKey;
    return this;
  }

  /**
   * Get passwordKey
   * @return passwordKey
   */
  @NotNull 
  @Schema(name = "passwordKey", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("passwordKey")
  public String getPasswordKey() {
    return passwordKey;
  }

  @JsonProperty("passwordKey")
  public void setPasswordKey(String passwordKey) {
    this.passwordKey = passwordKey;
  }

  public PasswordRequest passwordValue(String passwordValue) {
    this.passwordValue = passwordValue;
    return this;
  }

  /**
   * Get passwordValue
   * @return passwordValue
   */
  @NotNull 
  @Schema(name = "passwordValue", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("passwordValue")
  public String getPasswordValue() {
    return passwordValue;
  }

  @JsonProperty("passwordValue")
  public void setPasswordValue(String passwordValue) {
    this.passwordValue = passwordValue;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PasswordRequest passwordRequest = (PasswordRequest) o;
    return Objects.equals(this.securityLevel, passwordRequest.securityLevel) &&
        Objects.equals(this.passwordKey, passwordRequest.passwordKey) &&
        Objects.equals(this.passwordValue, passwordRequest.passwordValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(securityLevel, passwordKey, passwordValue);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PasswordRequest {\n");
    sb.append("    securityLevel: ").append(toIndentedString(securityLevel)).append("\n");
    sb.append("    passwordKey: ").append(toIndentedString(passwordKey)).append("\n");
    sb.append("    passwordValue: ").append(toIndentedString(passwordValue)).append("\n");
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

