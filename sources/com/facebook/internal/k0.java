package com.facebook.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class k0 {

    @NotNull
    public static final k0 a = null;

    @Nullable
    private static volatile String b;

    static {
        a = new k0();
    }

    private k0() {
    }

    @JvmStatic
    @Nullable
    public static final String a() {
        return b;
    }

    public static final boolean b() {
        String r0 = b;
        Boolean r1 = null;
        if (r0 == null) goto L7;
        r1 = Boolean.valueOf(kotlin.text.h.P(r0, "Unity.", false, 2, null));
    L7:
        return Intrinsics.c(r1, Boolean.TRUE);
    }
}
