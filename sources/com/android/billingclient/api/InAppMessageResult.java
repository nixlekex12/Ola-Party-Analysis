package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class InAppMessageResult {
    private final int a;

    @Nullable
    private final String b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageResponseCode {
    }

    public InAppMessageResult(int r1, @Nullable String r2) {
        this.a = r1;
        this.b = r2;
    }
}
