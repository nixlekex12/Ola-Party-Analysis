package com.hiyo.grace.exception;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class UnknownException extends GraceCodeException {
    public UnknownException(@Nullable Throwable r4) {
        if (r4 == null) goto L5;
        String r0 = r4.getMessage();
        if (r0 == null) goto L5;
    L6:
        super(31, r0, r4);
        return;
    L5:
        r0 = "unknown";
        goto L6
    }
}
