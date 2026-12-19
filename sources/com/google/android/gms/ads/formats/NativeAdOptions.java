package com.google.android.gms.ads.formats;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class NativeAdOptions {

    @Deprecated
    public static final int ORIENTATION_ANY = 0;

    @Deprecated
    public static final int ORIENTATION_LANDSCAPE = 2;

    @Deprecated
    public static final int ORIENTATION_PORTRAIT = 1;
    private final boolean zza;
    private final int zzb;
    private final int zzc;
    private final boolean zzd;
    private final int zze;
    private final VideoOptions zzf;
    private final boolean zzg;

    public @interface AdChoicesPlacement {
    }

    public static final class Builder {
        private boolean zza;
        private int zzb;
        private int zzc;
        private boolean zzd;
        private VideoOptions zze;
        private int zzf;
        private boolean zzg;

        public Builder() {
            this.zzb = -1;
            this.zzf = 1;
        }

        static /* bridge */ /* synthetic */ int zza(Builder r0) {
            return r0.zzf;
        }

        static /* bridge */ /* synthetic */ int zzb(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ int zzc(Builder r0) {
            return r0.zzc;
        }

        static /* bridge */ /* synthetic */ VideoOptions zzd(Builder r0) {
            return r0.zze;
        }

        static /* bridge */ /* synthetic */ boolean zze(Builder r0) {
            return r0.zzd;
        }

        static /* bridge */ /* synthetic */ boolean zzf(Builder r0) {
            return r0.zza;
        }

        static /* bridge */ /* synthetic */ boolean zzg(Builder r0) {
            return r0.zzg;
        }

        @NonNull
        public NativeAdOptions build() {
            return new NativeAdOptions(this, null);
        }

        @NonNull
        public Builder setAdChoicesPlacement(@AdChoicesPlacement int r1) {
            this.zzf = r1;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setImageOrientation(int r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setMediaAspectRatio(@NativeMediaAspectRatio int r1) {
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setRequestCustomMuteThisAd(boolean r1) {
            this.zzg = r1;
            return this;
        }

        @NonNull
        public Builder setRequestMultipleImages(boolean r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public Builder setReturnUrlsForImageAssets(boolean r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setVideoOptions(@NonNull VideoOptions r1) {
            this.zze = r1;
            return this;
        }
    }

    public @interface NativeMediaAspectRatio {
    }

    /* synthetic */ NativeAdOptions(Builder r1, zzd r2) {
        this.zza = Builder.zzf(r1);
        this.zzb = Builder.zzb(r1);
        this.zzc = Builder.zzc(r1);
        this.zzd = Builder.zze(r1);
        this.zze = Builder.zza(r1);
        this.zzf = Builder.zzd(r1);
        this.zzg = Builder.zzg(r1);
    }

    public int getAdChoicesPlacement() {
        return this.zze;
    }

    @Deprecated
    public int getImageOrientation() {
        return this.zzb;
    }

    public int getMediaAspectRatio() {
        return this.zzc;
    }

    @Nullable
    public VideoOptions getVideoOptions() {
        return this.zzf;
    }

    public boolean shouldRequestMultipleImages() {
        return this.zzd;
    }

    public boolean shouldReturnUrlsForImageAssets() {
        return this.zza;
    }

    public final boolean zza() {
        return this.zzg;
    }
}
