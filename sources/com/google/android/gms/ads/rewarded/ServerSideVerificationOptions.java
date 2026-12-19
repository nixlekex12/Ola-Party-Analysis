package com.google.android.gms.ads.rewarded;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class ServerSideVerificationOptions {
    private final String zza;
    private final String zzb;

    public static final class Builder {
        private String zza;
        private String zzb;

        public Builder() {
            this.zza = "";
            this.zzb = "";
        }

        static /* bridge */ /* synthetic */ String zza(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ String zzb(Builder r0) {
            return r0.zza;
        }

        @NonNull
        public ServerSideVerificationOptions build() {
            return new ServerSideVerificationOptions(this, null);
        }

        @NonNull
        public Builder setCustomData(@NonNull String r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setUserId(@NonNull String r1) {
            this.zza = r1;
            return this;
        }
    }

    /* synthetic */ ServerSideVerificationOptions(Builder r1, zzd r2) {
        this.zza = Builder.zzb(r1);
        this.zzb = Builder.zza(r1);
    }

    @NonNull
    public String getCustomData() {
        return this.zzb;
    }

    @NonNull
    public String getUserId() {
        return this.zza;
    }
}
