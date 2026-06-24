package com.chitkara.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response DTO for the /bfhl endpoint.
 */
public class BfhlResponse {

    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("email")
    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    @JsonProperty("alphabets")
    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    @JsonProperty("sum")
    private String sum;

    @JsonProperty("concat_string")
    private String concatString;

    // ── private constructor – use Builder ────────────────────────────────────
    private BfhlResponse() {}

    // ── Builder ───────────────────────────────────────────────────────────────
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final BfhlResponse instance = new BfhlResponse();

        public Builder isSuccess(boolean v)             { instance.isSuccess = v;          return this; }
        public Builder userId(String v)                 { instance.userId = v;             return this; }
        public Builder email(String v)                  { instance.email = v;              return this; }
        public Builder rollNumber(String v)             { instance.rollNumber = v;         return this; }
        public Builder oddNumbers(List<String> v)       { instance.oddNumbers = v;         return this; }
        public Builder evenNumbers(List<String> v)      { instance.evenNumbers = v;        return this; }
        public Builder alphabets(List<String> v)        { instance.alphabets = v;          return this; }
        public Builder specialCharacters(List<String> v){ instance.specialCharacters = v;  return this; }
        public Builder sum(String v)                    { instance.sum = v;                return this; }
        public Builder concatString(String v)           { instance.concatString = v;       return this; }

        public BfhlResponse build()                     { return instance; }
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    @JsonIgnore
    public boolean isSuccess()               { return isSuccess; }
    public String getUserId()                { return userId; }
    public String getEmail()                 { return email; }
    public String getRollNumber()            { return rollNumber; }
    public List<String> getOddNumbers()      { return oddNumbers; }
    public List<String> getEvenNumbers()     { return evenNumbers; }
    public List<String> getAlphabets()       { return alphabets; }
    public List<String> getSpecialCharacters(){ return specialCharacters; }
    public String getSum()                   { return sum; }
    public String getConcatString()          { return concatString; }
}
