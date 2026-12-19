package com.hiyo.netlibbase;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @Nullable
    public final String a(@Nullable String r9) {
        if (r9 != null) goto L6;
        return null;
    L6:
        if (kotlin.text.h.D(r9, 0, "ws:", 0, 3, true) == false) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("http:");
        int r2 = 3;
    L8:
        String r10 = r9.substring(r2);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
        r0.append(r10);
        return r0.toString();
    L10:
        if (kotlin.text.h.D(r9, 0, "wss:", 0, 4, true) == false) goto L13;
        r0 = new StringBuilder();
        r0.append("https:");
        r2 = 4;
        goto L8
    L13:
        return r9;
    }
}
