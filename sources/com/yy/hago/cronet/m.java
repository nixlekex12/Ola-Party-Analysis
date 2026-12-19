package com.yy.hago.cronet;

import java.io.IOException;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: classes5.dex */
public class m extends o {
    private final o a;
    private final l b;

    class a extends ForwardingSink {
        long a;
        long b;
        int c;
        final /* synthetic */ m d;

        a(m r1, Sink r2) {
            this.d = r1;
            super(r2);
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer r9, long r10) throws IOException {
            super.write(r9, r10);
            if (this.b != 0) goto L5;
            this.b = this.d.b();
        L5:
            long r4 = this.a + r10;
            this.a = r4;
            long r6 = this.b;
            int r3 = (int) ((100 * r4) / r6);
            if (r3 <= this.c) goto L9;
            this.c = r3;
            m.g(this.d, r3, r4, r6);
            return;
        }
    }

    public m(o r1, l r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ void g(m r0, int r1, long r2, long r4) {
        r0.k(r1, r2, r4);
    }

    private Sink j(Sink r2) {
        return new a(this, r2);
    }

    private void k(int r7, long r8, long r10) {
        l r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r7, r8, r10);
        return;
    }

    @Override // com.yy.hago.cronet.o
    public long b() throws IOException {
        return this.a.b();
    }

    @Override // com.yy.hago.cronet.o
    public k c() {
        return this.a.c();
    }

    @Override // com.yy.hago.cronet.o
    public void f(BufferedSink r3) throws IOException {
        if ((r3 instanceof Buffer) == false) goto L5;
    L8:
        this.a.f(r3);
        return;
    L5:
        if (r3.toString().contains("com.android.tools.profiler.support.network.HttpTracker$OutputStreamTracker") == true) goto L8;
        BufferedSink r4 = Okio.buffer(j(r3));
        this.a.f(r4);
        r4.close();
    }

    public l h() {
        return this.b;
    }

    public o i() {
        return this.a;
    }
}
