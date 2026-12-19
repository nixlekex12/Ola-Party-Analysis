package com.hiyo.grace.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NoneCallbackLibException extends GraceCodeException {
    /* JADX WARN: Multi-variable type inference failed */
    public NoneCallbackLibException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NoneCallbackLibException(@Nullable String r9) {
        StringBuilder r0 = new StringBuilder();
        r0.append("request no callback: ");
        if (r9 != null) goto L5;
        r9 = "";
    L5:
        r0.append(r9);
        super(40, r0.toString(), null, 4, null);
    }

    public /* synthetic */ NoneCallbackLibException(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }
}
