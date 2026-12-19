package com.hiyo.hgimage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    public static final boolean b(@Nullable Context r3) {
        if (r3 != null) goto L14;
        return true;
    L14:
        Object r4 = r3.getApplicationContext().getSystemService("connectivity");     // Catch: Exception -> L13
        Intrinsics.f(r4, "null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L13
        NetworkInfo r5 = ((ConnectivityManager) r4).getActiveNetworkInfo();     // Catch: Exception -> L13
        if (r5 == null) goto L11;
        if (r5.isAvailable() == false) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean a() {
        return Intrinsics.c(Looper.myLooper(), Looper.getMainLooper());
    }

    public final boolean c(int r2) {
        if (r2 <= 0) goto L4;
    L7:
        return true;
    L4:
        if (r2 == Integer.MIN_VALUE) goto L7;
        return false;
    }

    public final boolean d(int r1, int r2) {
        if (c(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (c(r2) == false) goto L7;
        return true;
    }
}
