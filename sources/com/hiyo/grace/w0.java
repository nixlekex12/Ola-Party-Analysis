package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class w0 extends d {

    @NotNull
    private final d b;

    @Nullable
    private final a c;

    @Metadata
    public interface a {
        void a(int r1, long r2, long r4);
    }

    @Metadata
    public static final class b extends ForwardingSink {
        private long a;
        private long b;
        private int c;
        final /* synthetic */ w0 d;

        b(Sink r1, w0 r2) {
            this.d = r2;
            super(r1);
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(@NotNull Buffer r9, long r10) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "source");
            super.write(r9, r10);
            if (this.b != 0) goto L5;
            this.b = this.d.a();
        L5:
            long r4 = this.a + r10;
            this.a = r4;
            long r6 = this.b;
            int r3 = (int) ((((long) 100) * r4) / r6);
            if (r3 <= this.c) goto L9;
            this.c = r3;
            w0.e(this.d, r3, r4, r6);
            return;
        }
    }

    public static final /* synthetic */ void e(w0 r0, int r1, long r2, long r4) {
        r0.i(r1, r2, r4);
    }

    private final Sink h(Sink r2) {
        return new b(r2, this);
    }

    private final void i(int r7, long r8, long r10) {
        a r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r7, r8, r10);
        return;
    }

    @Override // com.hiyo.grace.d
    public long a() throws IOException {
        return this.b.a();
    }

    @Override // com.hiyo.grace.d
    @Nullable
    public k0 b() {
        return this.b.b();
    }

    @Override // com.hiyo.grace.d
    public void d(@NotNull BufferedSink r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "sink");
        if ((r6 instanceof Buffer) == false) goto L5;
    L8:
        this.b.d(r6);
        return;
    L5:
        if (kotlin.text.h.U(r6.toString(), "com.android.tools.profiler.support.network.HttpTracker$OutputStreamTracker", false, 2, null) == true) goto L8;
        BufferedSink r7 = Okio.buffer(h(r6));
        this.b.d(r7);
        r7.close();
    }

    @Nullable
    public final a f() {
        return this.c;
    }

    @NotNull
    public final d g() {
        return this.b;
    }
}
