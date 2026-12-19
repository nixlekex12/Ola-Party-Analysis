package com.yy.hiyo.login.changebind;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    @NotNull
    public static final t a = null;

    static {
        a = new t();
    }

    private t() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(t r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = kotlin.collections.j0.h();
    L5:
        r0.a(r1, r2);
    }

    public final void a(@NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "func");
        Intrinsics.checkNotNullParameter(r4, "params");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133256").p("function_id", r3).q(r4));
    }
}
