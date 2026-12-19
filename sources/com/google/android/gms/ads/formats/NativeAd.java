package com.google.android.gms.ads.formats;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class NativeAd {

    @Deprecated
    public static abstract class AdChoicesInfo {
        public AdChoicesInfo() {
        }

        @NonNull
        public abstract List<Image> getImages();

        @NonNull
        public abstract CharSequence getText();
    }

    @Deprecated
    public static abstract class Image {
        public Image() {
        }

        @NonNull
        public abstract Drawable getDrawable();

        public abstract double getScale();

        @NonNull
        public abstract Uri getUri();

        public int zza() {
            return -1;
        }

        public int zzb() {
            return -1;
        }
    }

    public NativeAd() {
    }

    @Deprecated
    public abstract void performClick(@NonNull Bundle r1);

    @Deprecated
    public abstract boolean recordImpression(@NonNull Bundle r1);

    @Deprecated
    public abstract void reportTouchEvent(@NonNull Bundle r1);
}
