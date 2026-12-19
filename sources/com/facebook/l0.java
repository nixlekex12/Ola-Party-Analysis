package com.facebook;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l0 {

    @Nullable
    private final Handler a;

    @NotNull
    private final GraphRequest b;
    private final long c;
    private long d;
    private long e;
    private long f;

    public l0(@Nullable Handler r2, @NotNull GraphRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        this.a = r2;
        this.b = r3;
        this.c = w.B();
    }

    public static /* synthetic */ void a(GraphRequest.b r0, long r1, long r3) {
        e(r0, r1, r3);
    }

    private static final void e(GraphRequest.b r0, long r1, long r3) {
        ((GraphRequest.f) r0).b(r1, r3);
    }

    public final void b(long r5) {
        long r0 = this.d + r5;
        this.d = r0;
        if (r0 < (this.e + this.c)) goto L5;
    L6:
        d();
        return;
    L5:
        if (r0 >= this.f) goto L6;
    }

    public final void c(long r3) {
        this.f += r3;
    }

    public final void d() {
        if (this.d <= this.e) goto L16;
        final GraphRequest.b r0 = this.b.o();
        final long r7 = this.f;
        if (r7 > 0) goto L7;
        return;
    L7:
        if ((r0 instanceof GraphRequest.f) == false) goto L18;
        final long r9 = this.d;
        Handler r11 = this.a;
        if (r11 != null) goto L11;
        Boolean r1 = null;
    L12:
        if (r1 != null) goto L14;
        ((GraphRequest.f) r0).b(r9, r7);
    L14:
        this.e = this.d;
        return;
    L11:
        r1 = Boolean.valueOf(r11.post(new k0(r0, r9, r7)));
        goto L12
    L18:
        return;
    }
}
