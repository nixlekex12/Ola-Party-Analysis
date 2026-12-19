package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g0 extends OutputStream implements j0 {

    @Nullable
    private final Handler a;

    @NotNull
    private final Map<GraphRequest, l0> b;

    @Nullable
    private GraphRequest c;

    @Nullable
    private l0 d;
    private int f;

    public g0(@Nullable Handler r1) {
        this.a = r1;
        this.b = new HashMap();
    }

    @Override // com.facebook.j0
    public void a(@Nullable GraphRequest r2) {
        this.c = r2;
        if (r2 == null) goto L5;
        l0 r3 = this.b.get(r2);
    L6:
        this.d = r3;
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void b(long r4) {
        GraphRequest r0 = this.c;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.d != null) goto L8;
        l0 r1 = new l0(this.a, r0);
        this.d = r1;
        this.b.put(r0, r1);
    L8:
        l0 r2 = this.d;
        if (r2 == null) goto L12;
        r2.c(r4);
    L12:
        this.f += (int) r4;
    }

    public final int c() {
        return this.f;
    }

    @NotNull
    public final Map<GraphRequest, l0> d() {
        return this.b;
    }

    @Override // java.io.OutputStream
    public void write(int r3) {
        b(1);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "buffer");
        b(r3.length);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "buffer");
        b(r3);
    }
}
