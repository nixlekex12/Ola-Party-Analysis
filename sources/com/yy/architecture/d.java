package com.yy.architecture;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final boolean a(@NotNull c<?> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof c.C0796c) == true) goto L5;
    L7:
        return false;
    L5:
        if (((c.C0796c) r1).a() == null) goto L7;
        return true;
    }
}
