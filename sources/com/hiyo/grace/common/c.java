package com.hiyo.grace.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {
    public static final boolean a(@Nullable Object[] r6, @Nullable Object[] r7) {
        if (r6 != r7) goto L6;
        return true;
    L6:
        if (r6 == null) goto L24;
        if (r7 == null) goto L24;
        int r2 = r6.length;
        if (r7.length == r2) goto L12;
        return false;
    L12:
        int r3 = 0;
    L13:
        if (r3 >= r2) goto L23;
        Object r4 = r6[r3];
        Object r5 = r7[r3];
        if (r4 != null) goto L19;
        if (r5 != null) goto L18;
        boolean r8 = true;
    L20:
        if (r8 == false) goto L21;
        r3 = r3 + 1;
        goto L13
    L21:
        return false;
    L18:
        r8 = false;
        goto L20
    L19:
        r8 = Intrinsics.c(r4, r5);
        goto L20
    L23:
        return true;
    L24:
        return false;
    }

    @NotNull
    public static final String b(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return ByteString.Companion.encodeUtf8(r1).md5().toString();
    }
}
