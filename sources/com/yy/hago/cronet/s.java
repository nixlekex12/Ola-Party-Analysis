package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.io.Closeable;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s implements Closeable {
    private static final ByteString a = null;
    private static final ByteString b = null;
    private static final ByteString c = null;
    private static final ByteString d = null;
    private static final ByteString f = null;
    private static final Charset g = null;
    private static final Charset h = null;

    static class a extends s {
        final /* synthetic */ k i;
        final /* synthetic */ long j;
        final /* synthetic */ BufferedSource k;

        a(k r1, long r2, BufferedSource r4) {
            this.i = r1;
            this.j = r2;
            this.k = r4;
        }

        @Override // com.yy.hago.cronet.s
        public long a() {
            return this.j;
        }

        @Override // com.yy.hago.cronet.s
        @Nullable
        public k b() {
            return this.i;
        }

        @Override // com.yy.hago.cronet.s
        public BufferedSource e() {
            return this.k;
        }
    }

    static {
        a = ByteString.decodeHex("efbbbf");
        b = ByteString.decodeHex("feff");
        c = ByteString.decodeHex("fffe");
        d = ByteString.decodeHex("0000ffff");
        f = ByteString.decodeHex("ffff0000");
        g = Charset.forName("UTF-32BE");
        h = Charset.forName("UTF-32LE");
    }

    public s() {
    }

    public static s c(@Nullable k r1, long r2, BufferedSource r4) {
        if (r4 == null) goto L6;
        return new a(r1, r2, r4);
    L6:
        throw new NullPointerException("source == null");
    }

    public static s d(@Nullable k r3, byte[] r4) {
        return c(r3, r4.length, new Buffer().write(r4));
    }

    public abstract long a();

    @Nullable
    public abstract k b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e().close();     // Catch: Exception -> L4
        return;
    }

    public abstract BufferedSource e();
}
