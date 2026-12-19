package com.hiyo.grace.bridge;

import android.content.Context;
import com.hiyo.grace.DefaultGraceContext;
import com.hiyo.grace.a0;
import com.hiyo.grace.exception.GraceContextNullException;
import com.hiyo.grace.n0;
import com.hiyo.grace.q0;
import com.hiyo.grace.w1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class f {
    public static final void a(@Nullable Object r2) {
        com.hiyo.grace.b r0 = com.hiyo.grace.b.a;
        if ((r2 instanceof Context) == false) goto L5;
        Context r3 = (Context) r2;
    L6:
        r0.b(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    @NotNull
    public static final a0 b(@Nullable Object r9, boolean r10, @Nullable com.hago.kmmbase.g r11, @Nullable w1 r12, @Nullable n0 r13, @Nullable q0 r14, int r15) {
        if ((r9 instanceof Context) == false) goto L5;
        Context r16 = (Context) r9;
    L6:
        Context r1 = r16;
        if (r1 == null) goto L11;
        return new DefaultGraceContext(r1, r10, r11, r12, r13, r14, r15);
    L11:
        throw new GraceContextNullException();
    L5:
        r16 = null;
        goto L6
    }
}
