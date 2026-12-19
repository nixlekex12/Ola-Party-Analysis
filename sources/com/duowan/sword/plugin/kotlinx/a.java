package com.duowan.sword.plugin.kotlinx;

import android.util.Log;
import com.duowan.sword.plugin.s;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {
    public static final boolean a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "soName");
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        com.yy.hiyo.aab.aop.a.d(r3);     // Catch: Throwable -> L5
        Object r4 = Result.m826constructorimpl(Boolean.TRUE);     // Catch: Throwable -> L5
    L7:
        Throwable r1 = Result.m829exceptionOrNullimpl(r4);
        if (r1 == null) goto L11;
        s.b("MonitorSo", r1.getMessage() + "\n" + Log.getStackTraceString(r1), new Object[0]);
    L11:
        if (Result.m829exceptionOrNullimpl(r4) == null) goto L15;
        r4 = Boolean.FALSE;
    L15:
        return ((Boolean) r4).booleanValue();
    L5:
        th = move-exception;
        Result.a r2 = Result.Companion;
        r4 = Result.m826constructorimpl(n.a(th));
        goto L7
    }
}
