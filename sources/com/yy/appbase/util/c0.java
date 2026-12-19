package com.yy.appbase.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Vibrator;
import com.yy.base.utils.q1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    @NotNull
    public static final c0 a = null;

    static {
        a = new c0();
    }

    private c0() {
    }

    @SuppressLint({"MissingPermission"})
    public final void a(long r4) {
        Vibrator r0 = q1.p(com.yy.base.g.b);     // Catch: Exception -> L9
        if (r0 != null) goto L5;
    L12:
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        b0.a(r0, a0.a(r4, -1));     // Catch: Exception -> L9
        goto L12
    L7:
        r0.vibrate(r4);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("SystemShakeUtils", e);
    }
}
