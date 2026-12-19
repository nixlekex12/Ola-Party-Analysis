package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class AndroidClientInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract AndroidClientInfo build();

        @NonNull
        public abstract Builder setApplicationBuild(@Nullable String r1);

        @NonNull
        public abstract Builder setCountry(@Nullable String r1);

        @NonNull
        public abstract Builder setDevice(@Nullable String r1);

        @NonNull
        public abstract Builder setFingerprint(@Nullable String r1);

        @NonNull
        public abstract Builder setHardware(@Nullable String r1);

        @NonNull
        public abstract Builder setLocale(@Nullable String r1);

        @NonNull
        public abstract Builder setManufacturer(@Nullable String r1);

        @NonNull
        public abstract Builder setMccMnc(@Nullable String r1);

        @NonNull
        public abstract Builder setModel(@Nullable String r1);

        @NonNull
        public abstract Builder setOsBuild(@Nullable String r1);

        @NonNull
        public abstract Builder setProduct(@Nullable String r1);

        @NonNull
        public abstract Builder setSdkVersion(@Nullable Integer r1);
    }

    public AndroidClientInfo() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_AndroidClientInfo.Builder();
    }

    @Nullable
    public abstract String getApplicationBuild();

    @Nullable
    public abstract String getCountry();

    @Nullable
    public abstract String getDevice();

    @Nullable
    public abstract String getFingerprint();

    @Nullable
    public abstract String getHardware();

    @Nullable
    public abstract String getLocale();

    @Nullable
    public abstract String getManufacturer();

    @Nullable
    public abstract String getMccMnc();

    @Nullable
    public abstract String getModel();

    @Nullable
    public abstract String getOsBuild();

    @Nullable
    public abstract String getProduct();

    @Nullable
    public abstract Integer getSdkVersion();
}
