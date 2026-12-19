package com.google.android.gms.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzfk;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoOptions {
    private final boolean zza;
    private final boolean zzb;
    private final boolean zzc;

    public static final class Builder {
        private boolean zza;
        private boolean zzb;
        private boolean zzc;

        public Builder() {
            this.zza = true;
        }

        static /* bridge */ /* synthetic */ boolean zza(Builder r0) {
            return r0.zzc;
        }

        static /* bridge */ /* synthetic */ boolean zzb(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ boolean zzc(Builder r0) {
            return r0.zza;
        }

        @NonNull
        public VideoOptions build() {
            return new VideoOptions(this, null);
        }

        @NonNull
        public Builder setClickToExpandRequested(boolean r1) {
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setCustomControlsRequested(boolean r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setStartMuted(boolean r1) {
            this.zza = r1;
            return this;
        }
    }

    /* synthetic */ VideoOptions(Builder r1, zzi r2) {
        this.zza = Builder.zzc(r1);
        this.zzb = Builder.zzb(r1);
        this.zzc = Builder.zza(r1);
    }

    public VideoOptions(zzfk r2) {
        this.zza = r2.zza;
        this.zzb = r2.zzb;
        this.zzc = r2.zzc;
    }

    public boolean getClickToExpandRequested() {
        return this.zzc;
    }

    public boolean getCustomControlsRequested() {
        return this.zzb;
    }

    public boolean getStartMuted() {
        return this.zza;
    }
}
