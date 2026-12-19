package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzcl;
import com.google.android.gms.internal.consent_sdk.zzct;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ConsentDebugSettings {
    private final boolean zza;
    private final int zzb;

    public static class Builder {
        private final List zza;
        private final Context zzb;
        private int zzc;
        private boolean zzd;

        public Builder(@RecentlyNonNull Context r2) {
            this.zza = new ArrayList();
            this.zzc = 0;
            this.zzb = r2.getApplicationContext();
        }

        static /* bridge */ /* synthetic */ int zza(Builder r0) {
            return r0.zzc;
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String r2) {
            this.zza.add(r2);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean r0 = true;
            if (zzct.zza(true) == true) goto L12;
            if (this.zza.contains(zzcl.zza(this.zzb)) == true) goto L12;
            if (this.zzd == true) goto L12;
            r0 = false;
        L12:
            return new ConsentDebugSettings(r0, this, null);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int r1) {
            this.zzc = r1;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean r1) {
            this.zzd = r1;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
    }

    /* synthetic */ ConsentDebugSettings(boolean r1, Builder r2, zza r3) {
        this.zza = r1;
        this.zzb = Builder.zza(r2);
    }

    public int getDebugGeography() {
        return this.zzb;
    }

    public boolean isTestDevice() {
        return this.zza;
    }
}
