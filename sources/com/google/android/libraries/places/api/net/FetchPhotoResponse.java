package com.google.android.libraries.places.api.net;

import android.graphics.Bitmap;
import androidx.annotation.RecentlyNonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class FetchPhotoResponse {
    public FetchPhotoResponse() {
    }

    @RecentlyNonNull
    public static FetchPhotoResponse newInstance(@RecentlyNonNull Bitmap r1) {
        return new zzd(r1);
    }

    @RecentlyNonNull
    public abstract Bitmap getBitmap();
}
