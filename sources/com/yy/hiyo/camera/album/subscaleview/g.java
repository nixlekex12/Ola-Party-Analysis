package com.yy.hiyo.camera.album.subscaleview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import com.yy.hiyo.camera.album.helpers.k;
import java.io.InputStream;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements d {

    @Nullable
    private BitmapRegionDecoder a;

    @NotNull
    private final ReentrantReadWriteLock b;

    public g() {
        this.b = new ReentrantReadWriteLock(true);
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    public synchronized void a() {
        monitor-enter(this);
        this.b.writeLock().lock();     // Catch: Throwable -> L14
        BitmapRegionDecoder r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == null) goto L7;
        r0.recycle();     // Catch: Throwable -> L11
    L7:
        this.a = null;     // Catch: Throwable -> L11
        this.b.writeLock().unlock();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        this.b.writeLock().unlock();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    @NotNull
    public Point b(@NotNull Context r6, @NotNull Uri r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "uri");
        String r0 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "uri.toString()");
        InputStream r4 = null;
        if (h.P(r0, "file:///android_asset/", false, 2, null) == false) goto L28;
        String r8 = r0.substring(22);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        int r1 = Build.VERSION.SDK_INT;
        InputStream r9 = r6.getAssets().open(r8, 1);
        if (r1 < 31) goto L7;
        BitmapRegionDecoder r10 = k.a(r9);
    L8:
        this.a = r10;
    L18:
        BitmapRegionDecoder r11 = this.a;
        Intrinsics.e(r11);
        int r12 = r11.getWidth();
        BitmapRegionDecoder r2 = this.a;
        Intrinsics.e(r2);
        return new Point(r12, r2.getHeight());
    L7:
        r10 = BitmapRegionDecoder.newInstance(r9, false);
        goto L8
    L28:
        r4 = r6.getContentResolver().openInputStream(r7);     // Catch: Throwable -> L20
        if (r4 != null) goto L12;
    L16:
        if (r4 == null) goto L18;
        r4.close();     // Catch: Exception -> L24
        goto L18
    L12:
        if (Build.VERSION.SDK_INT < 31) goto L14;
        BitmapRegionDecoder r13 = k.a(r4);     // Catch: Throwable -> L20
    L15:
        this.a = r13;     // Catch: Throwable -> L20
        goto L16
    L14:
        r13 = BitmapRegionDecoder.newInstance(r4, false);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        if (r4 != null) goto L26;
    L23:
        throw th;
    L26:
        r4.close();     // Catch: Exception -> L25
        goto L23
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    @NotNull
    public Bitmap c(@NotNull Rect r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "sRect");
        this.b.readLock().lock();
        BitmapRegionDecoder r0 = this.a;     // Catch: Throwable -> L17
        boolean r1 = false;
        if (r0 != null) goto L6;
    L8:
        if (r1 == false) goto L16;
        BitmapFactory.Options r2 = new BitmapFactory.Options();     // Catch: Throwable -> L17
        r2.inSampleSize = r4;     // Catch: Throwable -> L17
        r2.inPreferredConfig = Bitmap.Config.RGB_565;     // Catch: Throwable -> L17
        BitmapRegionDecoder r5 = this.a;     // Catch: Throwable -> L17
        Intrinsics.e(r5);     // Catch: Throwable -> L17
        Bitmap r6 = r5.decodeRegion(r3, r2);     // Catch: Throwable -> L17
        if (r6 == null) goto L14;
        this.b.readLock().unlock();
        return r6;
    L14:
        throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");     // Catch: Throwable -> L17
    L16:
        throw new IllegalStateException("Cannot decode region after decoder has been recycled");     // Catch: Throwable -> L17
    L6:
        if (r0.isRecycled() == true) goto L8;
        r1 = true;
    L17:
        th = move-exception;
        this.b.readLock().unlock();
        throw th;
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.d
    public synchronized boolean isReady() {
        monitor-enter(this);
        BitmapRegionDecoder r0 = this.a;     // Catch: Throwable -> L10
        boolean r1 = false;
        if (r0 == null) goto L8;
        if (r0.isRecycled() == true) goto L8;
        r1 = true;
    L8:
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }
}
