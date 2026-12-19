package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {
    private final String authToken;
    private final long expiresInSecs;
    private final String firebaseInstallationId;
    private final String fisError;
    private final String refreshToken;
    private final PersistedInstallation.RegistrationStatus registrationStatus;
    private final long tokenCreationEpochInSecs;

    /* JADX INFO: renamed from: com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends PersistedInstallationEntry.Builder {
        private String authToken;
        private Long expiresInSecs;
        private String firebaseInstallationId;
        private String fisError;
        private String refreshToken;
        private PersistedInstallation.RegistrationStatus registrationStatus;
        private Long tokenCreationEpochInSecs;

        Builder() {
        }

        private Builder(PersistedInstallationEntry r3) {
            this.firebaseInstallationId = r3.getFirebaseInstallationId();
            this.registrationStatus = r3.getRegistrationStatus();
            this.authToken = r3.getAuthToken();
            this.refreshToken = r3.getRefreshToken();
            this.expiresInSecs = Long.valueOf(r3.getExpiresInSecs());
            this.tokenCreationEpochInSecs = Long.valueOf(r3.getTokenCreationEpochInSecs());
            this.fisError = r3.getFisError();
        }

        /* synthetic */ Builder(PersistedInstallationEntry r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry build() {
            String r1 = "";
            if (this.registrationStatus != null) goto L6;
            r1 = " registrationStatus";
        L6:
            if (this.expiresInSecs != null) goto L9;
            r1 = r1 + " expiresInSecs";
        L9:
            if (this.tokenCreationEpochInSecs != null) goto L12;
            r1 = r1 + " tokenCreationEpochInSecs";
        L12:
            if (r1.isEmpty() == false) goto L16;
            return new AutoValue_PersistedInstallationEntry(this.firebaseInstallationId, this.registrationStatus, this.authToken, this.refreshToken, this.expiresInSecs.longValue(), this.tokenCreationEpochInSecs.longValue(), this.fisError, null);
        L16:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setAuthToken(@Nullable String r1) {
            this.authToken = r1;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setExpiresInSecs(long r1) {
            this.expiresInSecs = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setFirebaseInstallationId(String r1) {
            this.firebaseInstallationId = r1;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setFisError(@Nullable String r1) {
            this.fisError = r1;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setRefreshToken(@Nullable String r1) {
            this.refreshToken = r1;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setRegistrationStatus(PersistedInstallation.RegistrationStatus r2) {
            if (r2 == null) goto L6;
            this.registrationStatus = r2;
            return this;
        L6:
            throw new NullPointerException("Null registrationStatus");
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setTokenCreationEpochInSecs(long r1) {
            this.tokenCreationEpochInSecs = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_PersistedInstallationEntry(@Nullable String r1, PersistedInstallation.RegistrationStatus r2, @Nullable String r3, @Nullable String r4, long r5, long r7, @Nullable String r9) {
        this.firebaseInstallationId = r1;
        this.registrationStatus = r2;
        this.authToken = r3;
        this.refreshToken = r4;
        this.expiresInSecs = r5;
        this.tokenCreationEpochInSecs = r7;
        this.fisError = r9;
    }

    /* synthetic */ AutoValue_PersistedInstallationEntry(String r1, PersistedInstallation.RegistrationStatus r2, String r3, String r4, long r5, long r7, String r9, AnonymousClass1 r10) {
        this(r1, r2, r3, r4, r5, r7, r9);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof PersistedInstallationEntry) == false) goto L43;
        PersistedInstallationEntry r9 = (PersistedInstallationEntry) r8;
        String r1 = this.firebaseInstallationId;
        if (r1 != null) goto L13;
        if (r9.getFirebaseInstallationId() == null) goto L15;
    L41:
        return false;
    L15:
        if (this.registrationStatus.equals(r9.getRegistrationStatus()) == false) goto L41;
        String r2 = this.authToken;
        if (r2 != null) goto L22;
        if (r9.getAuthToken() != null) goto L41;
    L23:
        String r3 = this.refreshToken;
        if (r3 != null) goto L29;
        if (r9.getRefreshToken() != null) goto L41;
    L31:
        if (this.expiresInSecs != r9.getExpiresInSecs()) goto L41;
        if (this.tokenCreationEpochInSecs != r9.getTokenCreationEpochInSecs()) goto L41;
        String r4 = this.fisError;
        String r10 = r9.getFisError();
        if (r4 != null) goto L39;
        if (r10 != null) goto L41;
        return true;
    L39:
        if (r4.equals(r10) == false) goto L41;
        return true;
    L29:
        if (r3.equals(r9.getRefreshToken()) == false) goto L41;
    L22:
        if (r2.equals(r9.getAuthToken()) == false) goto L41;
    L13:
        if (r1.equals(r9.getFirebaseInstallationId()) == false) goto L41;
    L43:
        return false;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getAuthToken() {
        return this.authToken;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getExpiresInSecs() {
        return this.expiresInSecs;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getFirebaseInstallationId() {
        return this.firebaseInstallationId;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getFisError() {
        return this.fisError;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getRefreshToken() {
        return this.refreshToken;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @NonNull
    public PersistedInstallation.RegistrationStatus getRegistrationStatus() {
        return this.registrationStatus;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getTokenCreationEpochInSecs() {
        return this.tokenCreationEpochInSecs;
    }

    public int hashCode() {
        String r0 = this.firebaseInstallationId;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (((r2 ^ 1000003) * 1000003) ^ this.registrationStatus.hashCode()) * 1000003;
        String r4 = this.authToken;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 ^ r5) * 1000003;
        String r7 = this.refreshToken;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 ^ r8) * 1000003;
        long r10 = this.expiresInSecs;
        int r11 = (r9 ^ ((int) (r10 ^ (r10 >>> 32)))) * 1000003;
        long r12 = this.tokenCreationEpochInSecs;
        int r13 = (r11 ^ ((int) (r12 ^ (r12 >>> 32)))) * 1000003;
        String r14 = this.fisError;
        if (r14 == null) goto L19;
        r1 = r14.hashCode();
    L19:
        return r13 ^ r1;
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public PersistedInstallationEntry.Builder toBuilder() {
        return new Builder(this, null);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.firebaseInstallationId + ", registrationStatus=" + this.registrationStatus + ", authToken=" + this.authToken + ", refreshToken=" + this.refreshToken + ", expiresInSecs=" + this.expiresInSecs + ", tokenCreationEpochInSecs=" + this.tokenCreationEpochInSecs + ", fisError=" + this.fisError + "}";
    }
}
