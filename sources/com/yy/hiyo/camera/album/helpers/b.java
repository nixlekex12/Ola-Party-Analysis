package com.yy.hiyo.camera.album.helpers;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public b() {
    }

    private final String b(String r4, int r5, int r6) {
        StringBuilder r0 = new StringBuilder();
        char r1 = r4.charAt(r6);
        r0.append(r1);
        int r7 = r6 + 1;
        if (c(r1) == false) goto L9;
    L4:
        if (r7 >= r5) goto L14;
        char r2 = r4.charAt(r7);
        if (c(r2) == false) goto L14;
        r0.append(r2);
        r7 = r7 + 1;
    L14:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "chunk.toString()");
        return r8;
    L9:
        if (r7 >= r5) goto L14;
        char r3 = r4.charAt(r7);
        if (c(r3) == true) goto L14;
        r0.append(r3);
        r7 = r7 + 1;
        goto L9
    }

    private final boolean c(char r3) {
        if ('0' <= r3) goto L5;
        return false;
    L5:
        if (r3 >= ':') goto L9;
        return true;
    L9:
        return false;
    }

    public final int a(@NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r12, "string1");
        Intrinsics.checkNotNullParameter(r13, "string2");
        int r0 = r12.length();
        int r1 = r13.length();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r0) goto L21;
        if (r4 >= r1) goto L21;
        String r5 = b(r12, r0, r3);
        r3 = r3 + r5.length();
        String r6 = b(r13, r1, r4);
        r4 = r4 + r6.length();
        if (c(r5.charAt(0)) == true) goto L8;
    L17:
        int r8 = r5.compareTo(r6);
    L18:
        if (r8 == 0) goto L3;
        return r8;
    L8:
        if (c(r6.charAt(0)) == false) goto L17;
        int r7 = r5.length();
        r8 = r7 - r6.length();
        if (r8 != 0) goto L18;
        int r9 = 0;
    L12:
        if (r9 >= r7) goto L18;
        r8 = r5.charAt(r9) - r6.charAt(r9);
        if (r8 != 0) goto L15;
        r9 = r9 + 1;
        goto L12
    L15:
        return r8;
    L21:
        return r0 - r1;
    }
}
