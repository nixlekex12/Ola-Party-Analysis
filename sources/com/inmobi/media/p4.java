package com.inmobi.media;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p4 {
    @NotNull
    public static final <T> fa a(@NotNull gc<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        fa r0 = new fa();
        byte[] r1 = r2.c;
        if (r1 == null) goto L6;
        r0.a(r1);
    L6:
        r0.e = r2.b;
        r0.d = r2.e;
        r0.c = r2.a;
        return r0;
    }

    public static final void a(@NotNull Thread r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "name");
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.inmobi.media.p4").start();     // Catch: InternalError -> L5
        return;
    L5:
        e = move-exception;
        e.toString();
    }

    public static final <K, V> void a(@NotNull Map<K, V> r1, @Nullable Pair<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == null) goto L7;
        r1.put(r2.getFirst(), r2.getSecond());
        return;
    }

    public static final boolean a(int r1, @NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (r1 >= 0) goto L5;
    L7:
        return false;
    L5:
        if (r1 >= r2.size()) goto L7;
        return true;
    }

    public static final boolean a(@Nullable String r5) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (kotlin.text.h.f1(r5).toString().length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return true;
    L11:
        if (kotlin.text.h.P(r5, "http://", false, 2, null) == false) goto L13;
    L15:
        return false;
    L13:
        if (kotlin.text.h.P(r5, "https://", false, 2, null) == true) goto L15;
        return true;
    L8:
        r2 = false;
        goto L9
    }
}
