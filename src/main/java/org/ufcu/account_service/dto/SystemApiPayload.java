package org.ufcu.account_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemApiPayload {

    @JsonProperty("MessageId")
    private String messageId;

    @JsonProperty("NameFields")
    private NameFields nameFields;

    @JsonProperty("Password")
    private String password;

    @JsonProperty("DeviceInformation")
    private DeviceInformation deviceInformation;

    @JsonProperty("AccountFields")
    private AccountFields accountFields;

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class NameFields {
        @JsonProperty("First")              private String first;
        @JsonProperty("Last")               private String last;
        @JsonProperty("Middle")             private String middle;
        @JsonProperty("Email")              private String email;
        @JsonProperty("HomePhone")          private String homePhone;
        @JsonProperty("MobilePhone")        private String mobilePhone;
        @JsonProperty("WorkPhone")          private String workPhone;
        @JsonProperty("WorkPhoneExtension") private String workPhoneExtension;
        @JsonProperty("Street")             private String street;
        @JsonProperty("City")               private String city;
        @JsonProperty("State")              private String state;
        @JsonProperty("Suffix")             private String suffix;
        @JsonProperty("Title")              private String title;
        @JsonProperty("Occupation")         private String occupation;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class DeviceInformation {
        @JsonProperty("DeviceType")   private String deviceType;
        @JsonProperty("DeviceNumber") private String deviceNumber;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class AccountFields {
        @JsonProperty("Branch")            private String branch;
        @JsonProperty("CreatedAtBranch")   private String createdAtBranch;
        @JsonProperty("CreatedByUser")     private String createdByUser;
        @JsonProperty("MemberGroup")       private String memberGroup;
        @JsonProperty("Type")              private String type;
        @JsonProperty("WarningCode")       private List<WarningCode> warningCode;
        @JsonProperty("WarningExpiration") private List<WarningExpiration> warningExpiration;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class WarningCode {
        @JsonProperty("EntryId")     private String entryId;
        @JsonProperty("WarningCode") private String warningCode;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class WarningExpiration {
        @JsonProperty("EntryId")           private String entryId;
        @JsonProperty("WarningExpiration") private String warningExpiration;
    }
}