package com.applovin.impl;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class hi extends z1 {
    private final Resources e;
    private final String f;
    private Uri g;
    private AssetFileDescriptor h;
    private InputStream i;
    private long j;
    private boolean k;

    public static class a extends h5 {
        public a(String r1, Throwable r2, int r3) {
            super(r1, r2, r3);
        }
    }

    public hi(Context r2) {
        super(false);
        this.e = r2.getResources();
        this.f = r2.getPackageName();
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r10, int r11, int r12) {
        if (r12 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.j;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        if (r0 != (-1)) goto L28;
    L13:
        int r13 = ((InputStream) yp.a(this.i)).read(r10, r11, r12);     // Catch: IOException -> L25
        if (r13 == (-1)) goto L16;
        long r14 = this.j;
        if (r14 == (-1)) goto L23;
        this.j = r14 - ((long) r13);
    L23:
        d(r13);
        return r13;
    L16:
        if (this.j != (-1)) goto L19;
        return -1;
    L19:
        throw new a("End of stream reached having not read sufficient data.", new EOFException(), AdError.SERVER_ERROR_CODE);
    L25:
        e = move-exception;
        throw new a(null, e, AdError.SERVER_ERROR_CODE);
    L28:
        r12 = (int) Math.min(r0, r12);     // Catch: IOException -> L25
        goto L13
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r18) {
        Uri r2 = r18.a;
        this.g = r2;
        if (TextUtils.equals("rawresource", r2.getScheme()) == false) goto L5;
    L84:
        int r3 = Integer.parseInt((String) a1.a(r2.getLastPathSegment()));     // Catch: NumberFormatException -> L80
    L28:
        b(r18);
        AssetFileDescriptor r4 = this.e.openRawResourceFd(r3);     // Catch: Resources.NotFoundException -> L77
        this.h = r4;
        if (r4 == null) goto L76;
        long r8 = r4.getLength();
        FileInputStream r5 = new FileInputStream(r4.getFileDescriptor());
        this.i = r5;
        if (r8 != (-1)) goto L86;
    L39:
        long r13 = r4.getStartOffset();     // Catch: IOException -> L70 a -> L73
        long r6 = r5.skip(r18.g + r13) - r13;     // Catch: IOException -> L70 a -> L73
        if (r6 != r18.g) goto L69;
        if (r8 != (-1)) goto L51;
        FileChannel r7 = r5.getChannel();     // Catch: IOException -> L70 a -> L73
        if (r7.size() != 0) goto L46;
        this.j = -1;     // Catch: IOException -> L70 a -> L73
    L54:
        long r9 = r18.h;
        if (r9 == (-1)) goto L61;
        long r10 = this.j;
        if (r10 == (-1)) goto L60;
        r9 = Math.min(r10, r9);
    L60:
        this.j = r9;
    L61:
        this.k = true;
        c(r18);
        long r11 = r18.h;
        if (r11 == (-1)) goto L65;
        return r11;
    L65:
        return this.j;
    L46:
        long r12 = r7.size() - r7.position();     // Catch: IOException -> L70 a -> L73
        this.j = r12;     // Catch: IOException -> L70 a -> L73
        if (r12 >= 0) goto L54;
        throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L70 a -> L73
    L51:
        long r14 = r8 - r6;     // Catch: IOException -> L70 a -> L73
        this.j = r14;     // Catch: IOException -> L70 a -> L73
        if (r14 >= 0) goto L54;
        throw new h5(AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L70 a -> L73
    L69:
        throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L70 a -> L73
    L86:
    L73:
        e = move-exception;
        throw e;
    L70:
        e = move-exception;
        throw new a(null, e, AdError.SERVER_ERROR_CODE);
    L35:
        if (r18.g <= r8) goto L39;
        throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L70 a -> L73
    L76:
        throw new a("Resource is compressed: " + r2, null, AdError.SERVER_ERROR_CODE);
    L77:
        e = move-exception;
        throw new a(null, e, 2005);
    L81:
        throw new a("Resource identifier must be an integer.", null, 1004);
    L5:
        if (TextUtils.equals("android.resource", r2.getScheme()) == false) goto L12;
        if (r2.getPathSegments().size() != 1) goto L12;
        if (((String) a1.a(r2.getLastPathSegment())).matches("\\d+") == true) goto L84;
    L12:
        if (TextUtils.equals("android.resource", r2.getScheme()) == false) goto L26;
        String r15 = (String) a1.a(r2.getPath());
        if (r15.startsWith("/") == false) goto L16;
        r15 = r15.substring(1);
    L16:
        String r16 = r2.getHost();
        StringBuilder r17 = new StringBuilder();
        if (TextUtils.isEmpty(r16) == false) goto L19;
        String r19 = "";
    L20:
        r17.append(r19);
        r17.append(r15);
        r3 = this.e.getIdentifier(r17.toString(), "raw", this.f);
        if (r3 != 0) goto L28;
        throw new a("Resource not found.", null, 2005);
    L19:
        r19 = r16 + ":";
        goto L20
    L26:
        throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.g;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.g = null;
        InputStream r3 = this.i;     // Catch: Throwable -> L23 IOException -> L25
        if (r3 == null) goto L6;
        r3.close();     // Catch: Throwable -> L23 IOException -> L25
    L6:
        this.i = null;
        AssetFileDescriptor r4 = this.h;     // Catch: Throwable -> L14 IOException -> L16
        if (r4 == null) goto L10;
        r4.close();     // Catch: Throwable -> L14 IOException -> L16
    L10:
        this.h = null;
        if (this.k == false) goto L53;
        this.k = false;
        g();
        return;
    L53:
        return;
    L14:
        th = move-exception;
        this.h = null;
        if (this.k == false) goto L22;
        this.k = false;
        g();
    L22:
        throw th;
    L16:
        e = move-exception;
        throw new a(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
    L25:
        e = move-exception;
        throw new a(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        this.i = null;
        AssetFileDescriptor r5 = this.h;     // Catch: Throwable -> L36 IOException -> L38
        if (r5 == null) goto L32;
        r5.close();     // Catch: Throwable -> L36 IOException -> L38
    L32:
        this.h = null;
        if (this.k == false) goto L35;
        this.k = false;
        g();
    L35:
        throw th;
    L38:
        e = move-exception;
        throw new a(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        this.h = null;
        if (this.k == false) goto L44;
        this.k = false;
        g();
    L44:
        throw th;
    }
}
