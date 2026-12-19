package com.hiyo.grace.exception;

import com.hiyo.grace.o0;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class GraceCodeException extends IOException {
    private final boolean canRetry;
    private long code;

    @Nullable
    private Object originError;

    public GraceCodeException(long r3, @Nullable String r5, @Nullable Throwable r6) {
        super(r5, r6);
        this.code = r3;
        if (r3 != 99) goto L5;
    L8:
        boolean r4 = true;
    L9:
        this.canRetry = r4;
        return;
    L5:
        if (o0.a.e(r6) == true) goto L8;
        r4 = false;
        goto L9
    }

    public /* synthetic */ GraceCodeException(long r1, String r3, Throwable r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r3, r4);
    }

    public final boolean getCanRetry() {
        return this.canRetry;
    }

    public final long getCode() {
        return this.code;
    }

    @Nullable
    public final Object getOriginError() {
        return this.originError;
    }

    public final void setCode(long r1) {
        this.code = r1;
    }

    public final void setOriginError$grace_release(@Nullable Object r1) {
        this.originError = r1;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "code: " + this.code + ", message: " + getMessage();
    }
}
