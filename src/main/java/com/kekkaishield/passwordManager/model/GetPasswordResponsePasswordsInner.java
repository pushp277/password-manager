package com.kekkaishield.passwordManager.model;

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
 * GetPasswordResponsePasswordsInner
 */

@JsonTypeName("GetPasswordResponse_passwords_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-29T13:38:47.581941841Z[Etc/UTC]", comments = "Generator version: 7.25.0-SNAPSHOT")
public class GetPasswordResponsePasswordsInner {

  private @Nullable String passwordId;

  private @Nullable String passwordValue;

  private @Nullable String securityLevel;

  private @Nullable String issuedAt;

  public GetPasswordResponsePasswordsInner passwordId(@Nullable String passwordId) {
    this.passwordId = passwordId;
    return this;
  }

  /**
   * Get passwordId
   * @return passwordId
   */
  
  @Schema(name = "passwordId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("passwordId")
  public @Nullable String getPasswordId() {
    return passwordId;
  }

  @JsonProperty("passwordId")
  public void setPasswordId(@Nullable String passwordId) {
    this.passwordId = passwordId;
  }

  public GetPasswordResponsePasswordsInner passwordValue(@Nullable String passwordValue) {
    this.passwordValue = passwordValue;
    return this;
  }

  /**
   * Get passwordValue
   * @return passwordValue
   */
  
  @Schema(name = "passwordValue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("passwordValue")
  public @Nullable String getPasswordValue() {
    return passwordValue;
  }

  @JsonProperty("passwordValue")
  public void setPasswordValue(@Nullable String passwordValue) {
    this.passwordValue = passwordValue;
  }

  public GetPasswordResponsePasswordsInner securityLevel(@Nullable String securityLevel) {
    this.securityLevel = securityLevel;
    return this;
  }

  /**
   * Get securityLevel
   * @return securityLevel
   */
  
  @Schema(name = "securityLevel", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("securityLevel")
  public @Nullable String getSecurityLevel() {
    return securityLevel;
  }

  @JsonProperty("securityLevel")
  public void setSecurityLevel(@Nullable String securityLevel) {
    this.securityLevel = securityLevel;
  }

  public GetPasswordResponsePasswordsInner issuedAt(@Nullable String issuedAt) {
    this.issuedAt = issuedAt;
    return this;
  }

  /**
   * Get issuedAt
   * @return issuedAt
   */
  
  @Schema(name = "issuedAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("issuedAt")
  public @Nullable String getIssuedAt() {
    return issuedAt;
  }

  @JsonProperty("issuedAt")
  public void setIssuedAt(@Nullable String issuedAt) {
    this.issuedAt = issuedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetPasswordResponsePasswordsInner getPasswordResponsePasswordsInner = (GetPasswordResponsePasswordsInner) o;
    return Objects.equals(this.passwordId, getPasswordResponsePasswordsInner.passwordId) &&
        Objects.equals(this.passwordValue, getPasswordResponsePasswordsInner.passwordValue) &&
        Objects.equals(this.securityLevel, getPasswordResponsePasswordsInner.securityLevel) &&
        Objects.equals(this.issuedAt, getPasswordResponsePasswordsInner.issuedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(passwordId, passwordValue, securityLevel, issuedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetPasswordResponsePasswordsInner {\n");
    sb.append("    passwordId: ").append(toIndentedString(passwordId)).append("\n");
    sb.append("    passwordValue: ").append(toIndentedString(passwordValue)).append("\n");
    sb.append("    securityLevel: ").append(toIndentedString(securityLevel)).append("\n");
    sb.append("    issuedAt: ").append(toIndentedString(issuedAt)).append("\n");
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

