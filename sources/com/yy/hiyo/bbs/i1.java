package com.yy.hiyo.bbs;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 {
    public static final boolean a(@NotNull h1 r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.c() != 0) goto L5;
        return true;
    L5:
        if (r2.c() == 1) goto L10;
        return false;
    L10:
        return true;
    }
}
