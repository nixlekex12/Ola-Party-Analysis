package com.yy.hiyo.videorecord.utils;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "func");
        b(r2, null);
    }

    public final void b(@NotNull String r3, @Nullable List<Pair<String, String>> r4) {
        Intrinsics.checkNotNullParameter(r3, "func");
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3);
        if (r4 == null) goto L8;
        Iterator<T> r6 = r4.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Pair r0 = (Pair) r6.next();
        r5.p((String) r0.getFirst(), (String) r0.getSecond());
    L8:
        i.O(r5);
    }
}
