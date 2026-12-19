package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class InstallationResponse {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract InstallationResponse build();

        @NonNull
        public abstract Builder setAuthToken(@NonNull TokenResult r1);

        @NonNull
        public abstract Builder setFid(@NonNull String r1);

        @NonNull
        public abstract Builder setRefreshToken(@NonNull String r1);

        @NonNull
        public abstract Builder setResponseCode(@NonNull ResponseCode r1);

        @NonNull
        public abstract Builder setUri(@NonNull String r1);
    }

    public static final enum ResponseCode extends Enum<ResponseCode> {
        private static final /* synthetic */ ResponseCode[] $VALUES = null;
        public static final ResponseCode BAD_CONFIG = null;
        public static final ResponseCode OK = null;

        static {
            ResponseCode r0 = new ResponseCode("OK", 0);
            OK = r0;
            ResponseCode r1 = new ResponseCode("BAD_CONFIG", 1);
            BAD_CONFIG = r1;
            $VALUES = new ResponseCode[]{r0, r1};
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

    public InstallationResponse() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_InstallationResponse.Builder();
    }

    @Nullable
    public abstract TokenResult getAuthToken();

    @Nullable
    public abstract String getFid();

    @Nullable
    public abstract String getRefreshToken();

    @Nullable
    public abstract ResponseCode getResponseCode();

    @Nullable
    public abstract String getUri();

    @NonNull
    public abstract Builder toBuilder();
}
