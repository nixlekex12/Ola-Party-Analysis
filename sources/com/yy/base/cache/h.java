package com.yy.base.cache;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    private final Object[] a;
    private final String b;

    private h(@NonNull Object... r2) {
        this.a = r2;
        this.b = TextUtils.join(",", r2);
    }

    public static h a(@NonNull Object... r1) {
        return new h(r1);
    }

    public <T> T b(int r2) {
        return (T) this.a[r2];
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof h) == true) goto L7;
        return false;
    L7:
        return this.b.equals(((h) r2).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @NonNull
    public String toString() {
        return this.b;
    }
}
