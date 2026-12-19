package com.hago.kmmbase;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class n {
    public static final boolean a(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length != 0) goto L5;
        return true;
    L5:
        return false;
    }
}
