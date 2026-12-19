package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ev extends el {
    private static int b = 10000;
    private static int c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public static class a extends el.a {
        public a() {
            super(false, true);
        }

        public a(boolean r1, boolean r2, int r3) {
            super(r1, r2, r3);
        }

        @Override // com.xiaomi.push.el.a, com.xiaomi.push.er
        public ep a(ey r4) {
            ev r0 = new ev(r4, this.f593a, this.b);
            int r5 = this.a;
            if (r5 == 0) goto L5;
            r0.b(r5);
        L5:
            return r0;
        }
    }

    static {
    }

    public ev(ey r1, boolean r2, boolean r3) {
        super(r1, r2, r3);
    }

    @Override // com.xiaomi.push.el, com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public en mo568a() {
        byte r0 = a();
        int r1 = mo565a();
        if (r1 > c) goto L7;
        return new en(r0, r1);
    L7:
        throw new eq(3, "Thrift list size " + r1 + " out of range!");
    }

    @Override // com.xiaomi.push.el, com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public eo mo569a() {
        byte r0 = a();
        byte r1 = a();
        int r2 = mo565a();
        if (r2 > b) goto L7;
        return new eo(r0, r1, r2);
    L7:
        throw new eq(3, "Thrift map size " + r2 + " out of range!");
    }

    @Override // com.xiaomi.push.el, com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public et mo570a() {
        byte r0 = a();
        int r1 = mo565a();
        if (r1 > d) goto L7;
        return new et(r0, r1);
    L7:
        throw new eq(3, "Thrift set size " + r1 + " out of range!");
    }

    @Override // com.xiaomi.push.el, com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public String mo572a() {
        int r0 = mo565a();
        if (r0 > e) goto L13;
        if (this.a.b() < r0) goto L11;
        String r1 = new String(this.a.mo579a(), this.a.a(), r0, "UTF-8");     // Catch: UnsupportedEncodingException -> L8
        this.a.a(r0);     // Catch: UnsupportedEncodingException -> L8
        return r1;
    L9:
        throw new ej("JVM DOES NOT SUPPORT UTF-8");
    L11:
        return a(r0);
    L13:
        throw new eq(3, "Thrift string size " + r0 + " out of range!");
    }

    @Override // com.xiaomi.push.el, com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo573a() {
        int r0 = mo565a();
        if (r0 > f) goto L11;
        c(r0);
        if (this.a.b() < r0) goto L8;
        ByteBuffer r1 = ByteBuffer.wrap(this.a.mo579a(), this.a.a(), r0);
        this.a.a(r0);
        return r1;
    L8:
        byte[] r2 = new byte[r0];
        this.a.b(r2, 0, r0);
        return ByteBuffer.wrap(r2);
    L11:
        throw new eq(3, "Thrift binary size " + r0 + " out of range!");
    }
}
