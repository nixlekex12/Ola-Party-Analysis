package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class wa {
    public static final int a(@NotNull va r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int r2 = r1.ordinal();
        if (r2 != 0) goto L5;
        return 0;
    L5:
        if (r2 != 1) goto L7;
        return 90;
    L7:
        if (r2 != 2) goto L9;
        return 180;
    L9:
        if (r2 != 3) goto L12;
        return 270;
    L12:
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final va a(byte r1) {
        if (r1 != 1) goto L6;
    L15:
        return va.a;
    L6:
        if (r1 != 2) goto L9;
        return va.c;
    L9:
        if (r1 != 3) goto L12;
        return va.b;
    L12:
        if (r1 != 4) goto L15;
        return va.d;
    }

    public static final boolean b(@NotNull va r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1 != va.b) goto L5;
    L8:
        return true;
    L5:
        if (r1 == va.d) goto L8;
        return false;
    }
}
