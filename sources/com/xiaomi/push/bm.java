package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
public class bm {
    public static final byte[] a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f209a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f210a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f211a;
    private byte[] b;

    public static class a {
        public static final c a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public static final d f212a = null;

        static {
            a = new c();
            f212a = new d();
        }

        public static byte[] a(byte[] r1) {
            return a(r1, f212a);
        }

        public static byte[] a(byte[] r2, b r3) {
            if (bm.m382a(r2) == false) goto L13;
            bm r4 = bm.a(r2);
            if (bm.a(r4) == 0) goto L12;
            if (bm.a(r4) != r3.a()) goto L12;
            return r3.a(bm.m383a(r4), bm.m381a(r4));
        L12:
            return bm.m383a(r4);
        L13:
            return r2;
        }
    }

    public interface b {
        byte a();

        byte[] a(byte[] r1, int r2);
    }

    public static final class c {
        public c() {
        }
    }

    public static final class d implements b {
        public d() {
        }

        @Override // com.xiaomi.push.bm.b
        public byte a() {
            return 2;
        }

        @Override // com.xiaomi.push.bm.b
        public byte[] a(byte[] r4, int r5) {
            GZIPInputStream r0 = null;
            GZIPInputStream r1 = new GZIPInputStream(new ByteArrayInputStream(r4), r5);     // Catch: Throwable -> L10 IOException -> L14
            byte[] r6 = new byte[r5];     // Catch: Throwable -> L7 IOException -> L9
            r1.read(r6);     // Catch: Throwable -> L7 IOException -> L9
            r1.close();     // Catch: IOException -> L18
        L6:
            return r6;
        L9:
            r0 = r1;
        L7:
            th = th;
            r0 = r1;
        L11:
            if (r0 != null) goto L25;
        L13:
            throw th;
        L25:
            r0.close();     // Catch: IOException -> L19
            goto L13
        L10:
            th = th;
        L15:
            if (r0 != null) goto L21;
        L17:
            return r4;
        L21:
            r0.close();     // Catch: IOException -> L20
            goto L17
        }
    }

    static {
        a = new byte[]{80, 85, 83, 72};
    }

    protected bm(byte r2, int r3, byte[] r4) {
        this(1, r2, r3, r4);
    }

    protected bm(short r1, byte r2, int r3, byte[] r4) {
        this.f211a = r1;
        this.f209a = r2;
        this.f210a = r3;
        this.b = r4;
    }

    static /* synthetic */ byte a(bm r0) {
        return r0.f209a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ int m381a(bm r0) {
        return r0.f210a;
    }

    public static bm a(byte r1, int r2, byte[] r3) {
        return new bm(r1, r2, r3);
    }

    public static bm a(short r1, byte r2, int r3, byte[] r4) {
        return new bm(r1, r2, r3, r4);
    }

    public static bm a(byte[] r4) {
        if (m382a(r4) == false) goto L7;
        ByteBuffer r5 = ByteBuffer.wrap(r4).order(ByteOrder.BIG_ENDIAN);
        r5.getInt();
        short r0 = r5.getShort();
        byte r1 = r5.get();
        int r2 = r5.getInt();
        byte[] r3 = new byte[r5.getInt()];
        r5.get(r3);
        return a(r0, r1, r2, r3);
    L7:
        return a((byte) 0, r4.length, r4);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m382a(byte[] r2) {
        byte[] r0 = a;
        return a(r0, r2, r0.length);
    }

    public static boolean a(byte[] r4, byte[] r5, int r6) {
        if (r4.length >= r6) goto L5;
    L15:
        return false;
    L5:
        if (r5.length < r6) goto L15;
        int r0 = 0;
    L8:
        if (r0 >= r6) goto L13;
        if (r4[r0] != r5[r0]) goto L11;
        r0 = r0 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ byte[] m383a(bm r0) {
        return r0.b;
    }
}
