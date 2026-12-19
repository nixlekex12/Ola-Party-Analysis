package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class g7 {

    @NotNull
    public final String a;
    public final long b;
    public final int c;
    public final long d;
    public final boolean e;
    public final int f;

    public g7(@NotNull String r2, long r3, int r5, long r6, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r2, "fileName");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r8;
        this.f = r9;
    }

    public /* synthetic */ g7(String r12, long r13, int r15, long r16, boolean r18, int r19, int r20) {
        if ((r20 & 4) == 0) goto L5;
        int r6 = 0;
    L7:
        if ((r20 & 8) == 0) goto L9;
        long r7 = 0;
    L11:
        if ((r20 & 16) == 0) goto L13;
        boolean r9 = false;
    L15:
        if ((r20 & 32) == 0) goto L17;
        int r10 = 0;
    L18:
        this(r12, r13, r6, r7, r9, r10);
        return;
    L17:
        r10 = r19;
        goto L18
    L13:
        r9 = r18;
        goto L15
    L9:
        r7 = r16;
        goto L11
    L5:
        r6 = r15;
        goto L7
    }
}
