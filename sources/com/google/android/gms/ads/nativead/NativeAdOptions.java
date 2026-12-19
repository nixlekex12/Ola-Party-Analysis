package com.google.android.gms.ads.nativead;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAdOptions {
    private final boolean zza;
    private final int zzb;
    private final boolean zzc;
    private final int zzd;
    private final VideoOptions zze;
    private final boolean zzf;
    private final boolean zzg;
    private final int zzh;
    private final int zzi;

    public @interface AdChoicesPlacement {
    }

    public static final class Builder {
        private boolean zza;
        private int zzb;
        private boolean zzc;
        private VideoOptions zzd;
        private int zze;
        private boolean zzf;
        private boolean zzg;
        private int zzh;
        private int zzi;

        public Builder() {
            this.zze = 1;
            this.zzi = 1;
        }

        static /* bridge */ /* synthetic */ int zza(Builder r0) {
            return r0.zze;
        }

        static /* bridge */ /* synthetic */ int zzb(Builder r0) {
            return r0.zzh;
        }

        static /* bridge */ /* synthetic */ int zzc(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ VideoOptions zzd(Builder r0) {
            return r0.zzd;
        }

        static /* bridge */ /* synthetic */ boolean zze(Builder r0) {
            return r0.zzg;
        }

        static /* bridge */ /* synthetic */ boolean zzf(Builder r0) {
            return r0.zzc;
        }

        static /* bridge */ /* synthetic */ boolean zzg(Builder r0) {
            return r0.zza;
        }

        static /* bridge */ /* synthetic */ boolean zzh(Builder r0) {
            return r0.zzf;
        }

        static /* bridge */ /* synthetic */ int zzj(Builder r0) {
            return r0.zzi;
        }

        @NonNull
        public NativeAdOptions build() {
            return new NativeAdOptions(this, null);
        }

        @NonNull
        public Builder enableCustomClickGestureDirection(@SwipeGestureDirection int r1, boolean r2) {
            this.zzg = r2;
            this.zzh = r1;
            return this;
        }

        @NonNull
        public Builder setAdChoicesPlacement(@AdChoicesPlacement int r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public Builder setMediaAspectRatio(@NativeMediaAspectRatio int r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setRequestCustomMuteThisAd(boolean r1) {
            this.zzf = r1;
            return this;
        }

        @NonNull
        public Builder setRequestMultipleImages(boolean r1) {
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setReturnUrlsForImageAssets(boolean r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setVideoOptions(@NonNull VideoOptions r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public final Builder zzi(int r1) {
            this.zzi = r1;
            return this;
        }
    }

    public @interface NativeMediaAspectRatio {
    }

    public @interface SwipeGestureDirection {
    }

    /* synthetic */ NativeAdOptions(Builder r1, zza r2) {
        this.zza = Builder.zzg(r1);
        this.zzb = Builder.zzc(r1);
        this.zzc = Builder.zzf(r1);
        this.zzd = Builder.zza(r1);
        this.zze = Builder.zzd(r1);
        this.zzf = Builder.zzh(r1);
        this.zzg = Builder.zze(r1);
        this.zzh = Builder.zzb(r1);
        this.zzi = Builder.zzj(r1);
    }

    public int getAdChoicesPlacement() {
        return this.zzd;
    }

    public int getMediaAspectRatio() {
        return this.zzb;
    }

    @Nullable
    public VideoOptions getVideoOptions() {
        return this.zze;
    }

    public boolean shouldRequestMultipleImages() {
        return this.zzc;
    }

    public boolean shouldReturnUrlsForImageAssets() {
        return this.zza;
    }

    public final int zza() {
        return this.zzh;
    }

    public final boolean zzb() {
        return this.zzg;
    }

    public final boolean zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzi;
    }
}
