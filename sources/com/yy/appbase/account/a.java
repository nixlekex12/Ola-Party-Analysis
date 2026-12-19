package com.yy.appbase.account;

import com.yy.base.utils.i1;
import com.yy.base.utils.w;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static volatile long b;

    @Nullable
    private static volatile w c;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public static final w a() {
        if (b.n() == b) goto L5;
        a r0 = a;
        monitor-enter(r0);
        b = b.n();     // Catch: Throwable -> L23
        c = i1.b.a("ACCOUNT_SETTING_" + b);     // Catch: Throwable -> L23
        Unit r1 = Unit.a;     // Catch: Throwable -> L23
    L12:
        monitor-exit(r0);
    L21:
        w r2 = c;
        Intrinsics.e(r2);
        return r2;
    L23:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L21;
        r0 = a;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (c != null) goto L11;
        c = i1.b.a("ACCOUNT_SETTING_" + b);     // Catch: Throwable -> L14
    L11:
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        goto L12
    }
}
