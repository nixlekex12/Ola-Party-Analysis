package com.applovin.impl;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends z1 {
    private final AssetManager e;
    private Uri f;
    private InputStream g;
    private long h;
    private boolean i;

    public static final class a extends h5 {
        public a(Throwable r1, int r2) {
            super(r1, r2);
        }
    }

    public b1(Context r2) {
        super(false);
        this.e = r2.getAssets();
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r8, int r9, int r10) {
        if (r10 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.h;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        if (r0 != (-1)) goto L24;
    L13:
        int r11 = ((InputStream) yp.a(this.g)).read(r8, r9, r10);     // Catch: IOException -> L21
        if (r11 != (-1)) goto L16;
        return -1;
    L16:
        long r12 = this.h;
        if (r12 == (-1)) goto L19;
        this.h = r12 - ((long) r11);
    L19:
        d(r11);
        return r11;
    L21:
        e = move-exception;
        throw new a(e, AdError.SERVER_ERROR_CODE);
    L24:
        r10 = (int) Math.min(r0, r10);     // Catch: IOException -> L21
        goto L13
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r9) {
        Uri r0 = r9.a;     // Catch: IOException -> L20 a -> L27
        this.f = r0;     // Catch: IOException -> L20 a -> L27
        String r1 = (String) a1.a(r0.getPath());     // Catch: IOException -> L20 a -> L27
        if (r1.startsWith("/android_asset/") == false) goto L6;
        r1 = r1.substring(15);     // Catch: IOException -> L20 a -> L27
    L8:
        b(r9);     // Catch: IOException -> L20 a -> L27
        InputStream r2 = this.e.open(r1, 1);     // Catch: IOException -> L20 a -> L27
        this.g = r2;     // Catch: IOException -> L20 a -> L27
        if (r2.skip(r9.g) < r9.g) goto L19;
        long r3 = r9.h;     // Catch: IOException -> L20 a -> L27
        if (r3 == (-1)) goto L13;
        this.h = r3;     // Catch: IOException -> L20 a -> L27
    L16:
        this.i = true;
        c(r9);
        return this.h;
    L13:
        long r4 = this.g.available();     // Catch: IOException -> L20 a -> L27
        this.h = r4;     // Catch: IOException -> L20 a -> L27
        if (r4 != 2147483647L) goto L16;
        this.h = -1;     // Catch: IOException -> L20 a -> L27
        goto L16
    L19:
        throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L20 a -> L27
    L6:
        if (r1.startsWith("/") == false) goto L8;
        r1 = r1.substring(1);     // Catch: IOException -> L20 a -> L27
    L27:
        e = move-exception;
        throw e;
    L20:
        e = move-exception;
        if ((e instanceof FileNotFoundException) == false) goto L24;
        int r5 = 2005;
    L26:
        throw new a(e, r5);
    L24:
        r5 = AdError.SERVER_ERROR_CODE;
        goto L26
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.f;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.f = null;
        InputStream r2 = this.g;     // Catch: Throwable -> L10 IOException -> L12
        if (r2 == null) goto L6;
        r2.close();     // Catch: Throwable -> L10 IOException -> L12
    L6:
        this.g = null;
        if (this.i == false) goto L22;
        this.i = false;
        g();
        return;
    L22:
        return;
    L12:
        e = move-exception;
        throw new a(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.g = null;
        if (this.i == false) goto L18;
        this.i = false;
        g();
    L18:
        throw th;
    }
}
