package com.yy.hiyo.relation.proto;

import com.yy.base.taskexecutor.u;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    public static /* synthetic */ void a(com.yy.appbase.callback.b r0, int r1, String r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(com.yy.appbase.callback.b r0, Object r1, Object[] r2) {
        f(r0, r1, r2);
    }

    private static final void d(com.yy.appbase.callback.b r1, int r2, String r3) {
        r1.W8(r2, r3, new Object[0]);
    }

    private static final void f(com.yy.appbase.callback.b r1, Object r2, Object[] r3) {
        Intrinsics.checkNotNullParameter(r3, "$ext");
        r1.O1(r2, Arrays.copyOf(r3, r3.length));
    }

    public final void c(@Nullable final com.yy.appbase.callback.b<?> r2, final int r3, @Nullable final String r4) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r2.W8(r3, r4, new Object[0]);
        return;
    L7:
        u.W(new a(r2, r3, r4));
    }

    public final <T> void e(@Nullable final com.yy.appbase.callback.b<T> r2, final T r3, @NotNull final Object... r4) {
        Intrinsics.checkNotNullParameter(r4, "ext");
        if (r2 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r2.O1(r3, Arrays.copyOf(r4, r4.length));
        return;
    L8:
        u.W(new b(r2, r3, r4));
    }
}
