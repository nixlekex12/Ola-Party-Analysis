package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ApplicationMediaCapabilities$Builder;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class q4 extends z1 {
    private final ContentResolver e;
    private Uri f;
    private AssetFileDescriptor g;
    private FileInputStream h;
    private long i;
    private boolean j;

    private static final class a {
        public static void a(Bundle r2) {
            r2.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", v20.a(u20.a(u20.a(u20.a(u20.a(t20.a(new ApplicationMediaCapabilities$Builder(), "video/hevc"), "android.media.feature.hdr.dolby_vision"), "android.media.feature.hdr.hdr10"), "android.media.feature.hdr.hdr10_plus"), "android.media.feature.hdr.hlg")));
        }
    }

    public static class b extends h5 {
        public b(IOException r1, int r2) {
            super(r1, r2);
        }
    }

    public q4(Context r2) {
        super(false);
        this.e = r2.getContentResolver();
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r8, int r9, int r10) {
        if (r10 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.i;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        if (r0 != (-1)) goto L24;
    L13:
        int r11 = ((FileInputStream) yp.a(this.h)).read(r8, r9, r10);     // Catch: IOException -> L21
        if (r11 != (-1)) goto L16;
        return -1;
    L16:
        long r12 = this.i;
        if (r12 == (-1)) goto L19;
        this.i = r12 - ((long) r11);
    L19:
        d(r11);
        return r11;
    L21:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);
    L24:
        r10 = (int) Math.min(r0, r10);     // Catch: IOException -> L21
        goto L13
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r15) {
        int r0 = AdError.SERVER_ERROR_CODE;
        Uri r1 = r15.a;     // Catch: IOException -> L52 b -> L58
        this.f = r1;     // Catch: IOException -> L52 b -> L58
        b(r15);     // Catch: IOException -> L52 b -> L58
        if (RemoteMessageConst.Notification.CONTENT.equals(r15.a.getScheme()) == false) goto L9;
        Bundle r2 = new Bundle();     // Catch: IOException -> L52 b -> L58
        if (yp.a < 31) goto L8;
        a.a(r2);     // Catch: IOException -> L52 b -> L58
    L8:
        AssetFileDescriptor r3 = this.e.openTypedAssetFileDescriptor(r1, "*/*", r2);     // Catch: IOException -> L52 b -> L58
    L10:
        this.g = r3;     // Catch: IOException -> L52 b -> L58
        if (r3 == null) goto L51;
        long r4 = r3.getLength();     // Catch: IOException -> L52 b -> L58
        FileInputStream r5 = new FileInputStream(r3.getFileDescriptor());     // Catch: IOException -> L52 b -> L58
        this.h = r5;     // Catch: IOException -> L52 b -> L58
        if (r4 != (-1)) goto L15;
    L19:
        long r10 = r3.getStartOffset();     // Catch: IOException -> L52 b -> L58
        long r12 = r5.skip(r15.g + r10) - r10;     // Catch: IOException -> L52 b -> L58
        if (r12 != r15.g) goto L49;
        if (r4 != (-1)) goto L31;
        FileChannel r6 = r5.getChannel();     // Catch: IOException -> L52 b -> L58
        long r7 = r6.size();     // Catch: IOException -> L52 b -> L58
        if (r7 != 0) goto L26;
        this.i = -1;     // Catch: IOException -> L52 b -> L58
    L34:
        long r8 = r15.h;
        if (r8 == (-1)) goto L41;
        long r9 = this.i;
        if (r9 == (-1)) goto L40;
        r8 = Math.min(r9, r8);
    L40:
        this.i = r8;
    L41:
        this.j = true;
        c(r15);
        long r11 = r15.h;
        if (r11 == (-1)) goto L45;
        return r11;
    L45:
        return this.i;
    L26:
        long r13 = r7 - r6.position();     // Catch: IOException -> L52 b -> L58
        this.i = r13;     // Catch: IOException -> L52 b -> L58
        if (r13 >= 0) goto L34;
        throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L52 b -> L58
    L31:
        long r14 = r4 - r12;     // Catch: IOException -> L52 b -> L58
        this.i = r14;     // Catch: IOException -> L52 b -> L58
        if (r14 >= 0) goto L34;
        throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L52 b -> L58
    L49:
        throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L52 b -> L58
    L15:
        if (r15.g <= r4) goto L19;
        throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L52 b -> L58
    L51:
        throw new b(new IOException("Could not open file descriptor for: " + r1), AdError.SERVER_ERROR_CODE);     // Catch: IOException -> L52 b -> L58
    L9:
        r3 = this.e.openAssetFileDescriptor(r1, "r");     // Catch: IOException -> L52 b -> L58
    L58:
        e = move-exception;
        throw e;
    L52:
        e = move-exception;
        if ((e instanceof FileNotFoundException) == false) goto L57;
        r0 = 2005;
    L57:
        throw new b(e, r0);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.f;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.f = null;
        FileInputStream r3 = this.h;     // Catch: Throwable -> L23 IOException -> L25
        if (r3 == null) goto L6;
        r3.close();     // Catch: Throwable -> L23 IOException -> L25
    L6:
        this.h = null;
        AssetFileDescriptor r4 = this.g;     // Catch: Throwable -> L14 IOException -> L16
        if (r4 == null) goto L10;
        r4.close();     // Catch: Throwable -> L14 IOException -> L16
    L10:
        this.g = null;
        if (this.j == false) goto L53;
        this.j = false;
        g();
        return;
    L53:
        return;
    L14:
        th = move-exception;
        this.g = null;
        if (this.j == false) goto L22;
        this.j = false;
        g();
    L22:
        throw th;
    L16:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
    L25:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        this.h = null;
        AssetFileDescriptor r5 = this.g;     // Catch: Throwable -> L36 IOException -> L38
        if (r5 == null) goto L32;
        r5.close();     // Catch: Throwable -> L36 IOException -> L38
    L32:
        this.g = null;
        if (this.j == false) goto L35;
        this.j = false;
        g();
    L35:
        throw th;
    L38:
        e = move-exception;
        throw new b(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        this.g = null;
        if (this.j == false) goto L44;
        this.j = false;
        g();
    L44:
        throw th;
    }
}
