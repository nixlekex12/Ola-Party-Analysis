package com.google.ads.mediation.pangle;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class PangleConstants {

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    @NonNull
    public static AdError a(int r2, @NonNull String r3) {
        return new AdError(r2, r3, "com.google.ads.mediation.pangle");
    }

    @NonNull
    public static AdError b(int r2, @NonNull String r3) {
        return new AdError(r2, r3, "com.pangle.ads");
    }
}
