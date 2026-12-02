package app.skim.api.identity.admin;

import app.skim.api.identity.UserRole;
import java.time.Instant;
import java.util.UUID;

public record StaffAccount(UUID id, String email, String firstName, UserRole role, Instant createdAt) {}
