package com.google.android.ump;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
public class ConsentRequestParameters {
    private final boolean zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final ConsentDebugSettings zzc;

    public static final class Builder {
        private boolean zza;

        @Nullable
        private String zzb;

        @Nullable
        private ConsentDebugSettings zzc;

        public Builder() {
        }

        static /* bridge */ /* synthetic */ ConsentDebugSettings zza(Builder r0) {
            return r0.zzc;
        }

        static /* bridge */ /* synthetic */ String zzb(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ boolean zzc(Builder r0) {
            return r0.zza;
        }

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this, null);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(@Nullable String r1) {
            this.zzb = r1;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(@Nullable ConsentDebugSettings r1) {
            this.zzc = r1;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean r1) {
            this.zza = r1;
            return this;
        }
    }

    /* synthetic */ ConsentRequestParameters(Builder r1, zzb r2) {
        this.zza = Builder.zzc(r1);
        this.zzb = Builder.zzb(r1);
        this.zzc = Builder.zza(r1);
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.zzc;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.zza;
    }

    @RecentlyNullable
    public final String zza() {
        return this.zzb;
    }
}
