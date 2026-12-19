package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.io.IOException;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o {

    static class a extends o {
        final /* synthetic */ k a;
        final /* synthetic */ int b;
        final /* synthetic */ byte[] c;
        final /* synthetic */ int d;

        a(k r1, int r2, byte[] r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hago.cronet.o
        public long b() {
            return this.b;
        }

        @Override // com.yy.hago.cronet.o
        @Nullable
        public k c() {
            return this.a;
        }

        @Override // com.yy.hago.cronet.o
        public void f(BufferedSink r4) throws IOException {
            r4.write(this.c, this.d, this.b);
        }
    }

    public o() {
    }

    private static void a(long r5, long r7, long r9) {
        if ((r7 | r9) < 0) goto L10;
        if (r7 > r5) goto L10;
        if ((r5 - r7) < r9) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException();
    }

    public static o d(@Nullable k r2, byte[] r3) {
        return e(r2, r3, 0, r3.length);
    }

    public static o e(@Nullable k r7, byte[] r8, int r9, int r10) {
        if (r8 == null) goto L6;
        a(r8.length, r9, r10);
        return new a(r7, r10, r8, r9);
    L6:
        throw new NullPointerException("content == null");
    }

    public long b() throws IOException {
        return -1;
    }

    @Nullable
    public abstract k c();

    public abstract void f(BufferedSink r1) throws IOException;
}
