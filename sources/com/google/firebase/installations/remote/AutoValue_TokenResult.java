package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_TokenResult extends TokenResult {
    private final TokenResult.ResponseCode responseCode;
    private final String token;
    private final long tokenExpirationTimestamp;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.AutoValue_TokenResult$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends TokenResult.Builder {
        private TokenResult.ResponseCode responseCode;
        private String token;
        private Long tokenExpirationTimestamp;

        Builder() {
        }

        private Builder(TokenResult r3) {
            this.token = r3.getToken();
            this.tokenExpirationTimestamp = Long.valueOf(r3.getTokenExpirationTimestamp());
            this.responseCode = r3.getResponseCode();
        }

        /* synthetic */ Builder(TokenResult r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult build() {
            String r1 = "";
            if (this.tokenExpirationTimestamp != null) goto L6;
            r1 = " tokenExpirationTimestamp";
        L6:
            if (r1.isEmpty() == false) goto L10;
            return new AutoValue_TokenResult(this.token, this.tokenExpirationTimestamp.longValue(), this.responseCode, null);
        L10:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder setResponseCode(TokenResult.ResponseCode r1) {
            this.responseCode = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder setToken(String r1) {
            this.token = r1;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder setTokenExpirationTimestamp(long r1) {
            this.tokenExpirationTimestamp = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_TokenResult(@Nullable String r1, long r2, @Nullable TokenResult.ResponseCode r4) {
        this.token = r1;
        this.tokenExpirationTimestamp = r2;
        this.responseCode = r4;
    }

    /* synthetic */ AutoValue_TokenResult(String r1, long r2, TokenResult.ResponseCode r4, AnonymousClass1 r5) {
        this(r1, r2, r4);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof TokenResult) == false) goto L25;
        TokenResult r9 = (TokenResult) r8;
        String r1 = this.token;
        if (r1 != null) goto L13;
        if (r9.getToken() == null) goto L15;
    L23:
        return false;
    L15:
        if (this.tokenExpirationTimestamp != r9.getTokenExpirationTimestamp()) goto L23;
        TokenResult.ResponseCode r2 = this.responseCode;
        TokenResult.ResponseCode r10 = r9.getResponseCode();
        if (r2 != null) goto L21;
        if (r10 != null) goto L23;
        return true;
    L21:
        if (r2.equals(r10) == false) goto L23;
        return true;
    L13:
        if (r1.equals(r9.getToken()) == false) goto L23;
    L25:
        return false;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    public TokenResult.ResponseCode getResponseCode() {
        return this.responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    public String getToken() {
        return this.token;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @NonNull
    public long getTokenExpirationTimestamp() {
        return this.tokenExpirationTimestamp;
    }

    public int hashCode() {
        String r0 = this.token;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        long r3 = this.tokenExpirationTimestamp;
        int r4 = (((r2 ^ 1000003) * 1000003) ^ ((int) (r3 ^ (r3 >>> 32)))) * 1000003;
        TokenResult.ResponseCode r5 = this.responseCode;
        if (r5 == null) goto L11;
        r1 = r5.hashCode();
    L11:
        return r4 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public TokenResult.Builder toBuilder() {
        return new Builder(this, null);
    }

    public String toString() {
        return "TokenResult{token=" + this.token + ", tokenExpirationTimestamp=" + this.tokenExpirationTimestamp + ", responseCode=" + this.responseCode + "}";
    }
}
