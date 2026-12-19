package com.android.volley;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class i<T> {

    @Nullable
    public final T a;

    @Nullable
    public final com.android.volley.a.C0104a b;

    @Nullable
    public final VolleyError c;
    public boolean d;

    public interface a {
        void onErrorResponse(VolleyError r1);
    }

    public interface b<T> {
        void onResponse(T r1);
    }

    private i(VolleyError r1) {
        this.c = r1;
    }

    private i(@Nullable T r1, @Nullable com.android.volley.a.C0104a r2) {
        this.a = r1;
        this.b = r2;
    }

    public static <T> i<T> a(VolleyError r1) {
        return new i(r1);
    }

    public static <T> i<T> c(@Nullable T r1, @Nullable com.android.volley.a.C0104a r2) {
        return new i(r1, r2);
    }

    public boolean b() {
        if (this.c != null) goto L5;
        return true;
    L5:
        return false;
    }
}
