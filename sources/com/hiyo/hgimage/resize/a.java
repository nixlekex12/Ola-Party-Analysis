package com.hiyo.hgimage.resize;

import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {
    private final int a;
    private final int b;
    private final int c;

    public a(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.hiyo.hgimage.resize.b
    public boolean a(@NotNull ImageData<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "formatInfo");
        int r0 = this.b;
        int r1 = this.c;
        int r5 = r4.G();
        if (r0 > r5) goto L7;
        if (r5 > r1) goto L8;
        return true;
    L8:
        return false;
    L7:
        return false;
    }

    @Override // com.hiyo.hgimage.resize.b
    public void b(@NotNull ImageData<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "formatInfo");
        j r0 = RuntimeContextKt.e();
        if (r0 == null) goto L5;
        r0.debug("ImageResize", "transform size to " + this.a + " and origin is " + r4.G());
    L5:
        r4.o0(this.a);
        r4.V(this.a);
    }
}
