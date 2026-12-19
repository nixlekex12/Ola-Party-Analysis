package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class TokenResult {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract TokenResult build();

        @NonNull
        public abstract Builder setResponseCode(@NonNull ResponseCode r1);

        @NonNull
        public abstract Builder setToken(@NonNull String r1);

        @NonNull
        public abstract Builder setTokenExpirationTimestamp(long r1);
    }

    public static final enum ResponseCode extends Enum<ResponseCode> {
        private static final /* synthetic */ ResponseCode[] $VALUES = null;
        public static final ResponseCode AUTH_ERROR = null;
        public static final ResponseCode BAD_CONFIG = null;
        public static final ResponseCode OK = null;

        static {
            ResponseCode r0 = new ResponseCode("OK", 0);
            OK = r0;
            ResponseCode r1 = new ResponseCode("BAD_CONFIG", 1);
            BAD_CONFIG = r1;
            ResponseCode r3 = new ResponseCode("AUTH_ERROR", 2);
            AUTH_ERROR = r3;
            $VALUES = new ResponseCode[]{r0, r1, r3};
        }

        private ResponseCode(String r1, int r2) {
            super(r1, r2);
        }

        public static ResponseCode valueOf(String r1) {
            return (ResponseCode) Enum.valueOf(ResponseCode.class, r1);
        }

        public static ResponseCode[] values() {
            return (ResponseCode[]) $VALUES.clone();
        }
    }

    public TokenResult() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_TokenResult.Builder().setTokenExpirationTimestamp(0);
    }

    @Nullable
    public abstract ResponseCode getResponseCode();

    @Nullable
    public abstract String getToken();

    @NonNull
    public abstract long getTokenExpirationTimestamp();

    @NonNull
    public abstract Builder toBuilder();
}
