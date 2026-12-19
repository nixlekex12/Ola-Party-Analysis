package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i5 {

    @NotNull
    public static final i5 a = null;

    static {
        a = new i5();
    }

    public i5() {
    }

    @NotNull
    public final String a(@Nullable String r4) {
        if (r4 != null) goto L6;
    L10:
        return "activity";
    L6:
        if (Intrinsics.c(r4, "activity") == true) goto L10;
        if (Intrinsics.c(r4, "others") == false) goto L10;
        return "others";
    }
}
