package com.yy.socialplatform.platform.facebook;

import android.content.Context;
import com.facebook.w;
import com.yy.base.logger.m;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    public static final void a() {
    L6:
        th = move-exception;
        m.c("FixFbSdkInit", "fixInit", th, new Object[0]);
        return;
    L3:
        if (w.H() == true) goto L11;
        Context r0 = com.yy.base.g.b;     // Catch: Throwable -> L6
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");     // Catch: Throwable -> L6
        w.O(r0);     // Catch: Throwable -> L6
        return;
    }
}
