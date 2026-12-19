package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class j7 {
    @NotNull
    public static final i7 a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "logLevel");
        i7 r0 = i7.b;
        if (kotlin.text.h.z(r4, "DEBUG", true) == true) goto L16;
        i7 r1 = i7.c;
        if (kotlin.text.h.z(r4, "ERROR", true) == true) goto L17;
        i7 r2 = i7.a;
        if (kotlin.text.h.z(r4, "INFO", true) == true) goto L14;
        r2 = i7.d;
        if (kotlin.text.h.z(r4, "STATE", true) == true) goto L14;
        return r1;
    L14:
        return r2;
    L17:
        return r1;
    L16:
        return r0;
    }
}
