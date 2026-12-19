package com.inmobi.media;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b8 {
    public final int a;
    public final int b;
    public final int c;

    @Nullable
    public final Integer d;

    @Nullable
    public final Integer e;

    public b8(int r1, int r2, int r3, @Nullable Integer r4, @Nullable Integer r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ b8(int r8, int r9, int r10, Integer r11, Integer r12, int r13) {
        Integer r0 = 0;
        if ((r13 & 8) == 0) goto L5;
        Integer r5 = r0;
    L7:
        if ((r13 & 16) != 0) goto L10;
        r0 = null;
    L10:
        this(r8, r9, r10, r5, r0);
        return;
    L5:
        r5 = r11;
        goto L7
    }
}
