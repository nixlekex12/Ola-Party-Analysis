package com.yy.hiyo.channel.plugins.audiopk;

import com.yy.appbase.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static int b;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r9, long r10, boolean r12, long r13) {
        Intrinsics.checkNotNullParameter(r9, "key");
        h.a.a(r9, r10, r12, r13);
    }

    public final void b(int r19, int r20) {
        if (r19 != r20) goto L6;
        return;
    L6:
        if (r19 == 16) goto L10;
        b = 0;
        return;
    L10:
        if (r20 == 10) goto L12;
    L14:
        a("audiopk/aborted", 0, false, b);
    L15:
        b = 0;
        return;
    L12:
        if (b != 500) goto L14;
        a("audiopk/aborted", 0, true, 0);
        goto L15
    }

    public final void c(int r1) {
        b = r1;
    }
}
