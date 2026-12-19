package com.applovin.impl;

import android.net.Uri;
import android.util.Base64;
import com.applovin.exoplayer2.common.base.Charsets;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class f5 extends z1 {
    private j5 e;
    private byte[] f;
    private int g;
    private int h;

    public f5() {
        super(false);
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r0 = this.h;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        int r6 = Math.min(r5, r0);
        System.arraycopy(yp.a(this.f), this.g, r3, r4, r6);
        this.g += r6;
        this.h -= r6;
        d(r6);
        return r6;
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r8) {
        b(r8);
        this.e = r8;
        Uri r0 = r8.a;
        String r1 = r0.getScheme();
        a1.a(RemoteMessageConst.DATA.equals(r1), "Unsupported scheme: " + r1);
        String[] r2 = yp.a(r0.getSchemeSpecificPart(), ",");
        if (r2.length != 2) goto L25;
        String r3 = r2[1];
        if (r2[0].contains(";base64") == true) goto L26;
        this.f = yp.c(URLDecoder.decode(r3, Charsets.US_ASCII.name()));
    L12:
        long r4 = r8.g;
        byte[] r5 = this.f;
        if (r4 > r5.length) goto L22;
        int r6 = (int) r4;
        this.g = r6;
        int r7 = r5.length - r6;
        this.h = r7;
        long r9 = r8.h;
        if (r9 == (-1)) goto L17;
        this.h = (int) Math.min(r7, r9);
    L17:
        c(r8);
        long r10 = r8.h;
        if (r10 == (-1)) goto L21;
        return r10;
    L21:
        return this.h;
    L22:
        this.f = null;
        throw new h5(AdError.REMOTE_ADS_SERVICE_ERROR);
    L26:
        this.f = Base64.decode(r3, 0);     // Catch: IllegalArgumentException -> L8
    L8:
        e = move-exception;
        throw ah.b("Error while parsing Base64 encoded string: " + r3, e);
    L25:
        throw ah.b("Unexpected URI format: " + r0, null);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        j5 r0 = this.e;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        if (this.f == null) goto L5;
        this.f = null;
        g();
    L5:
        this.e = null;
    }
}
