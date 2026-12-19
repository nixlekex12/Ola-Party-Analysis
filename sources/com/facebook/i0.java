package com.facebook;

import android.os.Handler;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class i0 extends FilterOutputStream implements j0 {

    @NotNull
    private final b0 a;

    @NotNull
    private final Map<GraphRequest, l0> b;
    private final long c;
    private final long d;
    private long f;
    private long g;

    @Nullable
    private l0 h;

    public i0(@NotNull OutputStream r2, @NotNull b0 r3, @NotNull Map<GraphRequest, l0> r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "out");
        Intrinsics.checkNotNullParameter(r3, "requests");
        Intrinsics.checkNotNullParameter(r4, "progressMap");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = w.B();
    }

    public static /* synthetic */ void b(b0.a r0, i0 r1) {
        h(r0, r1);
    }

    private final void c(long r5) {
        l0 r0 = this.h;
        if (r0 == null) goto L6;
        r0.b(r5);
    L6:
        long r1 = this.f + r5;
        this.f = r1;
        if (r1 < (this.g + this.d)) goto L9;
    L10:
        g();
        return;
    L9:
        if (r1 >= this.c) goto L10;
    }

    private final void g() {
        if (this.f <= this.g) goto L24;
        Iterator<b0.a> r0 = this.a.l().iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        final b0.a r1 = r0.next();
        if ((r1 instanceof b0.c) == false) goto L6;
        Handler r2 = this.a.k();
        if (r2 != null) goto L12;
        Boolean r3 = null;
    L13:
        if (r3 != null) goto L6;
        ((b0.c) r1).b(this.a, this.f, this.c);
        goto L6
    L12:
        r3 = Boolean.valueOf(r2.post(new h0(r1, this)));
        goto L13
    L15:
        this.g = this.f;
        return;
    }

    private static final void h(b0.a r7, i0 r8) {
        Intrinsics.checkNotNullParameter(r7, "$callback");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ((b0.c) r7).b(r8.a, r8.d(), r8.e());
    }

    @Override // com.facebook.j0
    public void a(@Nullable GraphRequest r2) {
        if (r2 == null) goto L4;
        l0 r3 = this.b.get(r2);
    L5:
        this.h = r3;
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator<l0> r0 = this.b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    L6:
        g();
    }

    public final long d() {
        return this.f;
    }

    public final long e() {
        return this.c;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r3) throws IOException {
        ((FilterOutputStream) this).out.write(r3);
        c(1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@NotNull byte[] r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "buffer");
        ((FilterOutputStream) this).out.write(r3);
        c(r3.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@NotNull byte[] r2, int r3, int r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "buffer");
        ((FilterOutputStream) this).out.write(r2, r3, r4);
        c(r4);
    }
}
