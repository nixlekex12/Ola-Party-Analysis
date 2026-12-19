package com.tencent.tcr.sdk.plugin.utils;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.gson.k;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final com.google.gson.e a = null;

    static {
        a = new com.google.gson.e();
    }

    @Nullable
    public static <T> T a(k r2, Class<T> r3) {
        return (T) a.g(r2, r3);
    L4:
        e = move-exception;
        Log.w("GsonUtils", "fromJson() e=" + e.getMessage() + "\njson=" + r2 + "\nstack=" + a.a());
        return null;
    }

    @Nullable
    public static <T> T a(String r1, Class<T> r2, boolean r3) {
        return (T) a.l(r1, r2);
    L4:
        e = move-exception;
        if (r3 == false) goto L11;
        Log.w("GsonUtils", "fromJson() e=" + e.getMessage() + "\njson=" + r1 + "\nstack=" + a.a());
        return null;
    L11:
        return null;
    }
}
