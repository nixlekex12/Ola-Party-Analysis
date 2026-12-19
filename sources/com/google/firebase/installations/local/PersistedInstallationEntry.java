package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class PersistedInstallationEntry {

    @NonNull
    public static PersistedInstallationEntry INSTANCE;

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract PersistedInstallationEntry build();

        @NonNull
        public abstract Builder setAuthToken(@Nullable String r1);

        @NonNull
        public abstract Builder setExpiresInSecs(long r1);

        @NonNull
        public abstract Builder setFirebaseInstallationId(@NonNull String r1);

        @NonNull
        public abstract Builder setFisError(@Nullable String r1);

        @NonNull
        public abstract Builder setRefreshToken(@Nullable String r1);

        @NonNull
        public abstract Builder setRegistrationStatus(@NonNull PersistedInstallation.RegistrationStatus r1);

        @NonNull
        public abstract Builder setTokenCreationEpochInSecs(long r1);
    }

    static {
        INSTANCE = builder().build();
    }

    public PersistedInstallationEntry() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_PersistedInstallationEntry.Builder().setTokenCreationEpochInSecs(0).setRegistrationStatus(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).setExpiresInSecs(0);
    }

    @Nullable
    public abstract String getAuthToken();

    public abstract long getExpiresInSecs();

    @Nullable
    public abstract String getFirebaseInstallationId();

    @Nullable
    public abstract String getFisError();

    @Nullable
    public abstract String getRefreshToken();

    @NonNull
    public abstract PersistedInstallation.RegistrationStatus getRegistrationStatus();

    public abstract long getTokenCreationEpochInSecs();

    public boolean isErrored() {
        if (getRegistrationStatus() != PersistedInstallation.RegistrationStatus.REGISTER_ERROR) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isNotGenerated() {
        if (getRegistrationStatus() != PersistedInstallation.RegistrationStatus.NOT_GENERATED) goto L5;
    L8:
        return true;
    L5:
        if (getRegistrationStatus() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) goto L8;
        return false;
    }

    public boolean isRegistered() {
        if (getRegistrationStatus() != PersistedInstallation.RegistrationStatus.REGISTERED) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isUnregistered() {
        if (getRegistrationStatus() != PersistedInstallation.RegistrationStatus.UNREGISTERED) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean shouldAttemptMigration() {
        if (getRegistrationStatus() != PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    public abstract Builder toBuilder();

    @NonNull
    public PersistedInstallationEntry withAuthToken(@NonNull String r2, long r3, long r5) {
        return toBuilder().setAuthToken(r2).setExpiresInSecs(r3).setTokenCreationEpochInSecs(r5).build();
    }

    @NonNull
    public PersistedInstallationEntry withClearedAuthToken() {
        return toBuilder().setAuthToken(null).build();
    }

    @NonNull
    public PersistedInstallationEntry withFisError(@NonNull String r2) {
        return toBuilder().setFisError(r2).setRegistrationStatus(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).build();
    }

    @NonNull
    public PersistedInstallationEntry withNoGeneratedFid() {
        return toBuilder().setRegistrationStatus(PersistedInstallation.RegistrationStatus.NOT_GENERATED).build();
    }

    @NonNull
    public PersistedInstallationEntry withRegisteredFid(@NonNull String r2, @NonNull String r3, long r4, @Nullable String r6, long r7) {
        return toBuilder().setFirebaseInstallationId(r2).setRegistrationStatus(PersistedInstallation.RegistrationStatus.REGISTERED).setAuthToken(r6).setRefreshToken(r3).setExpiresInSecs(r7).setTokenCreationEpochInSecs(r4).build();
    }

    @NonNull
    public PersistedInstallationEntry withUnregisteredFid(@NonNull String r2) {
        return toBuilder().setFirebaseInstallationId(r2).setRegistrationStatus(PersistedInstallation.RegistrationStatus.UNREGISTERED).build();
    }
}
