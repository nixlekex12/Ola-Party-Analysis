package com.duowan.sword.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m {

    @NotNull
    public static final m a = null;

    static {
        a = new m();
    }

    private m() {
    }

    public final boolean a(@Nullable String r8) {
        if (r8 == null) goto L25;
        int r2 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r2) goto L21;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L21;
        r2 = r2 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r2;
    L21:
        if (r8.subSequence(r3, r2 + 1).toString().length() != 0) goto L23;
        boolean r9 = true;
    L24:
        if (r9 == true) goto L25;
        return false;
    L23:
        r9 = false;
    L25:
        return true;
    }

    @NotNull
    public final String b(@NotNull Exception r7) {
        Intrinsics.checkNotNullParameter(r7, "e");
        StackTraceElement[] r0 = r7.getStackTrace();
        if (r0 != null) goto L6;
        return "";
    L6:
        StringBuilder r1 = new StringBuilder(r7.toString());
        int r8 = 2;
        int r2 = r0.length;
    L7:
        if (r8 >= r2) goto L9;
        r1.append('[');
        r1.append(r0[r8].getClassName());
        r1.append(':');
        r1.append(r0[r8].getMethodName());
        r1.append("(" + r0[r8].getLineNumber() + ")]");
        r1.append("\n");
        r8 = r8 + 1;
        goto L7
    L9:
        String r9 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "t.toString()");
        return r9;
    }
}
