package com.google.firebase.installations.remote;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_InstallationResponse extends InstallationResponse {
    private final TokenResult authToken;
    private final String fid;
    private final String refreshToken;
    private final InstallationResponse.ResponseCode responseCode;
    private final String uri;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.AutoValue_InstallationResponse$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends InstallationResponse.Builder {
        private TokenResult authToken;
        private String fid;
        private String refreshToken;
        private InstallationResponse.ResponseCode responseCode;
        private String uri;

        Builder() {
        }

        private Builder(InstallationResponse r2) {
            this.uri = r2.getUri();
            this.fid = r2.getFid();
            this.refreshToken = r2.getRefreshToken();
            this.authToken = r2.getAuthToken();
            this.responseCode = r2.getResponseCode();
        }

        /* synthetic */ Builder(InstallationResponse r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse build() {
            return new AutoValue_InstallationResponse(this.uri, this.fid, this.refreshToken, this.authToken, this.responseCode, null);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder setAuthToken(TokenResult r1) {
            this.authToken = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder setFid(String r1) {
            this.fid = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder setRefreshToken(String r1) {
            this.refreshToken = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder setResponseCode(InstallationResponse.ResponseCode r1) {
            this.responseCode = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder setUri(String r1) {
            this.uri = r1;
            return this;
        }
    }

    private AutoValue_InstallationResponse(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable TokenResult r4, @Nullable InstallationResponse.ResponseCode r5) {
        this.uri = r1;
        this.fid = r2;
        this.refreshToken = r3;
        this.authToken = r4;
        this.responseCode = r5;
    }

    /* synthetic */ AutoValue_InstallationResponse(String r1, String r2, String r3, TokenResult r4, InstallationResponse.ResponseCode r5, AnonymousClass1 r6) {
        this(r1, r2, r3, r4, r5);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InstallationResponse) == false) goto L44;
        InstallationResponse r6 = (InstallationResponse) r5;
        String r1 = this.uri;
        if (r1 != null) goto L13;
        if (r6.getUri() == null) goto L14;
    L42:
        return false;
    L14:
        String r2 = this.fid;
        if (r2 != null) goto L20;
        if (r6.getFid() != null) goto L42;
    L21:
        String r3 = this.refreshToken;
        if (r3 != null) goto L27;
        if (r6.getRefreshToken() != null) goto L42;
    L28:
        TokenResult r4 = this.authToken;
        if (r4 != null) goto L34;
        if (r6.getAuthToken() != null) goto L42;
    L35:
        InstallationResponse.ResponseCode r7 = this.responseCode;
        InstallationResponse.ResponseCode r8 = r6.getResponseCode();
        if (r7 != null) goto L40;
        if (r8 != null) goto L42;
        return true;
    L40:
        if (r7.equals(r8) == false) goto L42;
        return true;
    L34:
        if (r4.equals(r6.getAuthToken()) == false) goto L42;
    L27:
        if (r3.equals(r6.getRefreshToken()) == false) goto L42;
    L20:
        if (r2.equals(r6.getFid()) == false) goto L42;
    L13:
        if (r1.equals(r6.getUri()) == false) goto L42;
    L44:
        return false;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public TokenResult getAuthToken() {
        return this.authToken;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public String getFid() {
        return this.fid;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public String getRefreshToken() {
        return this.refreshToken;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public InstallationResponse.ResponseCode getResponseCode() {
        return this.responseCode;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public String getUri() {
        return this.uri;
    }

    public int hashCode() {
        String r0 = this.uri;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r2 ^ 1000003) * 1000003;
        String r4 = this.fid;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 ^ r5) * 1000003;
        String r7 = this.refreshToken;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 ^ r8) * 1000003;
        TokenResult r10 = this.authToken;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 ^ r11) * 1000003;
        InstallationResponse.ResponseCode r13 = this.responseCode;
        if (r13 == null) goto L23;
        r1 = r13.hashCode();
    L23:
        return r12 ^ r1;
    L17:
        r11 = r10.hashCode();
        goto L18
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

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public InstallationResponse.Builder toBuilder() {
        return new Builder(this, null);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.uri + ", fid=" + this.fid + ", refreshToken=" + this.refreshToken + ", authToken=" + this.authToken + ", responseCode=" + this.responseCode + "}";
    }
}
