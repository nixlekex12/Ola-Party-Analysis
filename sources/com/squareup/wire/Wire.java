package com.squareup.wire;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@JvmName
public final class Wire {
    public static final <T> T get(@Nullable T r0, T r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }
}
