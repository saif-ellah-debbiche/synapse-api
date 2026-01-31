package com.saifdebbiche.synapse.project.domain;

import java.util.Objects;
import java.util.regex.Pattern;

public record MemberEmail(String email) {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public MemberEmail {
        Objects.requireNonNull(email, "Email is required");

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
}