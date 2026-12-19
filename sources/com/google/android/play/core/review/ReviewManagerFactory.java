package com.google.android.play.core.review;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewManagerFactory {
    private ReviewManagerFactory() {
    }

    @NonNull
    public static ReviewManager create(@NonNull Context r2) {
        Context r0 = r2.getApplicationContext();
        if (r0 == null) goto L6;
        r2 = r0;
    L6:
        return new zzd(new zzi(r2));
    }
}
