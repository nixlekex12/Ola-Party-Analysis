package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class ClientInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract ClientInfo build();

        @NonNull
        public abstract Builder setAndroidClientInfo(@Nullable AndroidClientInfo r1);

        @NonNull
        public abstract Builder setClientType(@Nullable ClientType r1);
    }

    public static final enum ClientType extends Enum<ClientType> {
        private static final /* synthetic */ ClientType[] $VALUES = null;
        public static final ClientType ANDROID_FIREBASE = null;
        public static final ClientType UNKNOWN = null;
        private final int value;

        static {
            ClientType r0 = new ClientType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            UNKNOWN = r0;
            ClientType r1 = new ClientType("ANDROID_FIREBASE", 1, 23);
            ANDROID_FIREBASE = r1;
            $VALUES = new ClientType[]{r0, r1};
        }

        private ClientType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static ClientType valueOf(String r1) {
            return (ClientType) Enum.valueOf(ClientType.class, r1);
        }

        public static ClientType[] values() {
            return (ClientType[]) $VALUES.clone();
        }
    }

    public ClientInfo() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_ClientInfo.Builder();
    }

    @Nullable
    public abstract AndroidClientInfo getAndroidClientInfo();

    @Nullable
    public abstract ClientType getClientType();
}
