package com.hiyo.grace.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class CancelException extends GraceCodeException {
    /* JADX WARN: Multi-variable type inference failed */
    public CancelException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CancelException(@Nullable String r8) {
        super(32, r8, null, 4, null);
    }

    public /* synthetic */ CancelException(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "Canceled";
    L5:
        this(r1);
    }
}
