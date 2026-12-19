package com.hiyo.hgimage.gif.decoder;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.gif.i;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g<ByteBuffer, pl.droidsonroids.gif.c> {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final C0500b d = null;

    @NotNull
    private final List<ImageHeaderParser> a;

    @NotNull
    private final C0500b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, com.bumptech.glide.load.resource.gif.gifdecoder.b r1, int r2, int r3) {
            return r0.b(r1, r2, r3);
        }

        private final int b(com.bumptech.glide.load.resource.gif.gifdecoder.b r2, int r3, int r4) {
            int r5 = l.f(r2.a() / r4, r2.d() / r3);
            if (r5 != 0) goto L5;
            int r6 = 0;
        L6:
            int r7 = l.c(1, r6);
            if (r7 <= 1) goto L9;
            m.u("GifLibByteBufferDecoder", 3);
        L9:
            return r7;
        L5:
            r6 = Integer.highestOneBit(r5);
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.hiyo.hgimage.gif.decoder.b$b, reason: collision with other inner class name */
    public static final class C0500b {

        @NotNull
        private final Queue<com.bumptech.glide.load.resource.gif.gifdecoder.c> a;

        public C0500b() {
            Queue<com.bumptech.glide.load.resource.gif.gifdecoder.c> r0 = m.g(0);
            Intrinsics.checkNotNullExpressionValue(r0, "createQueue<GifHeaderParser>(0)");
            this.a = r0;
        }

        @NotNull
        public final synchronized com.bumptech.glide.load.resource.gif.gifdecoder.c a(@Nullable ByteBuffer r2) {
            monitor-enter(this);
            com.bumptech.glide.load.resource.gif.gifdecoder.c r0 = this.a.poll();     // Catch: Throwable -> L9
            if (r0 != null) goto L6;
            r0 = new com.bumptech.glide.load.resource.gif.gifdecoder.c();     // Catch: Throwable -> L9
        L6:
            Intrinsics.e(r2);     // Catch: Throwable -> L9
            com.bumptech.glide.load.resource.gif.gifdecoder.c r3 = r0.p(r2);     // Catch: Throwable -> L9
            Intrinsics.checkNotNullExpressionValue(r3, "result.setData(buffer!!)");     // Catch: Throwable -> L9
            monitor-exit(this);
            return r3;
        L9:
            th = move-exception;
            throw th;
        }

        public final synchronized void b(@NotNull com.bumptech.glide.load.resource.gif.gifdecoder.c r2) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "parser");     // Catch: Throwable -> L6
            r2.a();     // Catch: Throwable -> L6
            this.a.offer(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        c = new a(null);
        d = new C0500b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends ImageHeaderParser> r2) {
        Intrinsics.checkNotNullParameter(r2, "parsers");
        this.a = r2;
        this.b = d;
    }

    private final e d(ByteBuffer r2, int r3, int r4, com.bumptech.glide.load.resource.gif.gifdecoder.c r5, com.bumptech.glide.load.f r6) {
        com.bumptech.glide.load.resource.gif.gifdecoder.b r7 = r5.c();     // Catch: Throwable -> L14 IOException -> L17
        Intrinsics.checkNotNullExpressionValue(r7, "parser.parseHeader()");     // Catch: Throwable -> L14 IOException -> L17
        if (r7.b() > 0) goto L6;
    L13:
        return null;
    L6:
        if (r7.c() != 0) goto L13;
        int r8 = a.a(c, r7, r3, r4);     // Catch: Throwable -> L14 IOException -> L17
        pl.droidsonroids.gif.d r9 = new pl.droidsonroids.gif.d();     // Catch: Throwable -> L14 IOException -> L17
        r9.b(r2);     // Catch: Throwable -> L14 IOException -> L17
        r9.d(r8);     // Catch: Throwable -> L14 IOException -> L17
        r9.f(true);     // Catch: Throwable -> L14 IOException -> L17
        pl.droidsonroids.gif.c r10 = r9.a();     // Catch: Throwable -> L14 IOException -> L17
        if (r10.f() > 1) goto L11;
        r10.m(0);     // Catch: Throwable -> L14 IOException -> L17
    L11:
        goto L20
    L16:
        return new e(r10, r2);
    L14:
        th = move-exception;
        throw th;
    L20:
        return null;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(ByteBuffer r1, com.bumptech.glide.load.f r2) {
        return e(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ t<pl.droidsonroids.gif.c> b(ByteBuffer r1, int r2, int r3, com.bumptech.glide.load.f r4, com.bumptech.glide.load.engine.g.b r5) {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<pl.droidsonroids.gif.c> c(@NotNull ByteBuffer r7, int r8, int r9, @NotNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) {
        Intrinsics.checkNotNullParameter(r7, "source");
        Intrinsics.checkNotNullParameter(r10, "options");
        com.bumptech.glide.load.resource.gif.gifdecoder.c r12 = this.b.a(r7);
        e r13 = d(r7, r8, r9, r12, r10);     // Catch: Throwable -> L6
        this.b.b(r12);
        return r13;
    L6:
        th = move-exception;
        this.b.b(r12);
        throw th;
    }

    public boolean e(@NotNull ByteBuffer r4, @NotNull com.bumptech.glide.load.f r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "options");
        Object r6 = r5.c(i.b);
        Intrinsics.e(r6);
        boolean r7 = !((Boolean) r6).booleanValue();
        if (com.bumptech.glide.load.b.g(this.a, r4) != ImageHeaderParser.ImageType.GIF) goto L5;
        boolean r8 = true;
    L6:
        if (r7 == false) goto L9;
        if (r8 == false) goto L9;
        return true;
    L9:
        return false;
    L5:
        r8 = false;
        goto L6
    }
}
