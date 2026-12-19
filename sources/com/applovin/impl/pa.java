package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class pa implements g5 {
    private final g5 a;
    private final int b;
    private final a c;
    private final byte[] d;
    private int e;

    public interface a {
        void a(yg r1);
    }

    public pa(g5 r3, int r4, a r5) {
        if (r4 <= 0) goto L5;
        boolean r1 = true;
    L6:
        a1.a(r1);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = new byte[1];
        this.e = r4;
        return;
    L5:
        r1 = false;
        goto L6
    }

    private boolean g() {
        if (this.a.a(this.d, 0, 1) != (-1)) goto L5;
        return false;
    L5:
        int r0 = (this.d[0] & 255) << 4;
        if (r0 != 0) goto L8;
        return true;
    L8:
        byte[] r4 = new byte[r0];
        int r5 = r0;
        int r6 = 0;
    L9:
        if (r5 <= 0) goto L14;
        int r7 = this.a.a(r4, r6, r5);
        if (r7 == (-1)) goto L12;
        r6 = r6 + r7;
        r5 = r5 - r7;
        goto L9
    L12:
        return false;
    L14:
        if (r0 <= 0) goto L18;
        if (r4[r0 - 1] != 0) goto L18;
        r0 = r0 - 1;
    L18:
        if (r0 <= 0) goto L20;
        this.c.a(new yg(r4, r0));
    L20:
        return true;
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r4, int r5, int r6) {
        if (this.e == 0) goto L5;
    L8:
        int r7 = this.a.a(r4, r5, Math.min(this.e, r6));
        if (r7 == (-1)) goto L11;
        this.e -= r7;
    L11:
        return r7;
    L5:
        if (g() == false) goto L7;
        this.e = this.b;
        goto L8
    L7:
        return -1;
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.g5
    public void a(yo r2) {
        a1.a(r2);
        this.a.a(r2);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.a.c();
    }

    @Override // com.applovin.impl.g5
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.g5
    public Map e() {
        return this.a.e();
    }
}
