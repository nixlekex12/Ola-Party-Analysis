package com.yy.appbase.extension;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final boolean a(@Nullable Boolean r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (Intrinsics.c(r1, Boolean.FALSE) == true) goto L6;
        return true;
    }

    public static final boolean b(@Nullable Boolean r0, boolean r1) {
        if (r0 != null) goto L5;
        return r1;
    L5:
        return r0.booleanValue();
    }
}
