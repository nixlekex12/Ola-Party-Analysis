package com.hiyo.netquality.detect.recorder;

import com.hiyo.grace.i0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a implements i0 {

    @NotNull
    private final b a;

    @NotNull
    private final b b;

    public a(int r2) {
        this.a = new b(r2);
        this.b = new b(r2);
    }

    @Override // com.hiyo.grace.i0
    public void a(int r2, int r3) {
        if (r3 != 0) goto L4;
        b r0 = this.a;
    L8:
        r0.b(r3, r2);
        return;
    L4:
        if (r3 != 1) goto L10;
        r0 = this.b;
        goto L8
    }

    public final int b(int r2) {
        if (r2 != 0) goto L4;
        b r0 = this.b;
    L9:
        return r0.a(r2);
    L4:
        if (r2 == 1) goto L6;
        return 0;
    L6:
        r0 = this.a;
        goto L9
    }
}
