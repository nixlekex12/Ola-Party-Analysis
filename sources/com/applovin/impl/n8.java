package com.applovin.impl;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class n8 extends z1 {
    private RandomAccessFile e;
    private Uri f;
    private long g;
    private boolean h;

    private static final class a {
        static /* synthetic */ boolean a(Throwable r0) {
            return b(r0);
        }

        private static boolean b(Throwable r1) {
            if ((r1 instanceof ErrnoException) == true) goto L5;
        L7:
            return false;
        L5:
            if (((ErrnoException) r1).errno != OsConstants.EACCES) goto L7;
            return true;
        }
    }

    public static class b extends h5 {
        public b(String r1, Throwable r2, int r3) {
            super(r1, r2, r3);
        }

        public b(Throwable r1, int r2) {
            super(r1, r2);
        }
    }

    public n8() {
        super(false);
    }

    private static RandomAccessFile a(Uri r6) {
        int r0 = AdError.INTERNAL_ERROR_2006;
        return new RandomAccessFile((String) a1.a(r6.getPath()), "r");
    L11:
        e = move-exception;
        if (TextUtils.isEmpty(r6.getQuery()) == false) goto L25;
        if (TextUtils.isEmpty(r6.getFragment()) == false) goto L25;
        if (yp.a >= 21) goto L19;
    L21:
        r0 = 2005;
    L23:
        throw new b(e, r0);
    L19:
        if (a.a(e.getCause()) == false) goto L21;
    L25:
        throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", new Object[]{r6.getPath(), r6.getQuery(), r6.getFragment()}), e, 1004);
    L8:
        e = move-exception;
        throw new b(e, AdError.INTERNAL_ERROR_2006);
    L5:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r6, int r7, int r8) {
        if (r8 != 0) goto L6;
        return 0;
    L6:
        if (this.g != 0) goto L16;
        return -1;
    L16:
        int r9 = ((RandomAccessFile) yp.a(this.e)).read(r6, r7, (int) Math.min(this.g, r8));     // Catch: IOException -> L13
        if (r9 <= 0) goto L12;
        this.g -= (long) r9;
        d(r9);
    L12:
        return r9;
    L13:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r6) {
        Uri r0 = r6.a;
        this.f = r0;
        b(r6);
        RandomAccessFile r1 = a(r0);
        this.e = r1;
        r1.seek(r6.g);     // Catch: IOException -> L13
        long r2 = r6.h;     // Catch: IOException -> L13
        if (r2 != (-1)) goto L6;
        r2 = this.e.length() - r6.g;     // Catch: IOException -> L13
    L6:
        this.g = r2;     // Catch: IOException -> L13
        if (r2 < 0) goto L12;
        this.h = true;
        c(r6);
        return this.g;
    L12:
        throw new b(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
    L13:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.f;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.f = null;
        RandomAccessFile r2 = this.e;     // Catch: Throwable -> L10 IOException -> L12
        if (r2 == null) goto L6;
        r2.close();     // Catch: Throwable -> L10 IOException -> L12
    L6:
        this.e = null;
        if (this.h == false) goto L22;
        this.h = false;
        g();
        return;
    L22:
        return;
    L12:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.e = null;
        if (this.h == false) goto L18;
        this.h = false;
        g();
    L18:
        throw th;
    }
}
