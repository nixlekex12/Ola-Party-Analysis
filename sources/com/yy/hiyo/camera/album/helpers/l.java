package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements com.yy.hiyo.camera.album.subscaleview.d {
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;

    @Nullable
    private BitmapRegionDecoder e;

    @NotNull
    private final Object f;

    public l(boolean r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = new Object();
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    public void a() {
        BitmapRegionDecoder r0 = this.e;
        Intrinsics.e(r0);
        r0.recycle();
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    @NotNull
    public Point b(@NotNull Context r14, @NotNull Uri r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "uri");
        String r1 = r15.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "uri.toString()");
        Uri r16 = Uri.parse(kotlin.text.h.J(kotlin.text.h.J(r1, "%", "%25", false, 4, null), "#", "%23", false, 4, null));
        InputStream r0 = null;
        r0 = r14.getContentResolver().openInputStream(r16);     // Catch: Throwable -> L21
        int r17 = 0;
        if (r0 != null) goto L6;
    L10:
        if (r0 != null) goto L27;
    L12:
        BitmapRegionDecoder r2 = this.e;
        if (r2 == null) goto L15;
        int r3 = r2.getWidth();
    L16:
        BitmapRegionDecoder r4 = this.e;
        if (r4 == null) goto L20;
        r17 = r4.getHeight();
    L20:
        return new Point(r3, r17);
    L15:
        r3 = 0;
        goto L16
    L27:
        r0.close();     // Catch: Exception -> L25
        goto L12
    L6:
        if (Build.VERSION.SDK_INT < 31) goto L8;
        BitmapRegionDecoder r18 = k.a(r0);     // Catch: Throwable -> L21
    L9:
        this.e = r18;     // Catch: Throwable -> L21
        goto L10
    L8:
        r18 = BitmapRegionDecoder.newInstance(r0, false);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        if (r0 != null) goto L29;
    L24:
        throw th;
    L29:
        r0.close();     // Catch: Exception -> L26
        goto L24
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    @NotNull
    public Bitmap c(@NotNull Rect r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "rect");
        Object r0 = this.f;
        monitor-enter(r0);
    L31:
        th = move-exception;
        throw th;
    L5:
        if (this.a == false) goto L7;
    L21:
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L31
        r1.inSampleSize = r5;     // Catch: Throwable -> L31
        if (this.a == false) goto L24;
        Bitmap.Config r6 = Bitmap.Config.ARGB_8888;     // Catch: Throwable -> L31
    L25:
        r1.inPreferredConfig = r6;     // Catch: Throwable -> L31
        BitmapRegionDecoder r7 = this.e;     // Catch: Throwable -> L31
        Intrinsics.e(r7);     // Catch: Throwable -> L31
        Bitmap r8 = r7.decodeRegion(r4, r1);     // Catch: Throwable -> L31
        if (r8 == null) goto L30;
        monitor-exit(r0);
        return r8;
    L30:
        throw new RuntimeException("Region decoder returned null bitmap - image format may not be supported");     // Catch: Throwable -> L31
    L24:
        r6 = Bitmap.Config.RGB_565;     // Catch: Throwable -> L31
        goto L25
    L7:
        if (this.d != 160) goto L21;
        if (r4.width() <= r4.height()) goto L13;
        if (this.b <= this.c) goto L13;
    L17:
        if ((r4.width() / r5) <= this.b) goto L19;
    L20:
        r5 = r5 * 2;     // Catch: Throwable -> L31
        goto L21
    L19:
        if ((r4.height() / r5) <= this.c) goto L21;
    L13:
        if (r4.height() <= r4.width()) goto L21;
        if (this.c <= this.b) goto L21;
        goto L21
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    public boolean isReady() {
        BitmapRegionDecoder r0 = this.e;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.isRecycled() == true) goto L7;
        return true;
    L7:
        return false;
    }
}
