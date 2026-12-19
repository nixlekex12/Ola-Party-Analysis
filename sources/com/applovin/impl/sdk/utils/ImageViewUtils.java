package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.StrictMode;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ImageViewUtils {
    public ImageViewUtils() {
    }

    private static /* synthetic */ void a(Uri r8, final ImageView r9) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        int r1 = 1;
        r0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(r8.getPath(), r0);
        int r2 = r9.getHeight();
        int r3 = r9.getWidth();
        if (r2 <= 0) goto L5;
        if (r3 <= 0) goto L5;
    L6:
        int r4 = r0.outHeight;
        int r5 = r0.outWidth;
        if (r4 > r2) goto L9;
        if (r5 > r3) goto L9;
    L14:
        r0.inSampleSize = r1;
        r0.inJustDecodeBounds = false;
        k.A0.L();
        if (t.a() == false) goto L17;
        k.A0.L().a("ImageViewUtils", "Loading image: " + r8.getLastPathSegment() + "...");
    L17:
        final Bitmap r10 = BitmapFactory.decodeFile(r8.getPath(), r0);
        AppLovinSdkUtils.runOnUiThread(new e(r9, r10));
        return;
    L9:
        int r6 = r1 * 2;
        if ((r4 / r6) >= r2) goto L19;
        if ((r5 / r6) < r3) goto L14;
    L19:
        r1 = r6;
    L5:
        Point r7 = x3.b(r9.getContext());
        r2 = Math.min(r7.x, r7.y);
        r3 = r2;
        goto L6
    }

    private static /* synthetic */ void a(ImageView r0, Bitmap r1) {
        r0.setImageBitmap(r1);
    }

    private static /* synthetic */ void a(ImageView r0, Uri r1) {
        setAndDownscaleBitmap(r0, r1);
    }

    private static /* synthetic */ void a(k r2, Bitmap r3, ImageView r4) {
        r2.L();
        if (t.a() == false) goto L5;
        r2.L().a("ImageViewUtils", "Image fetched");
    L5:
        r4.setImageDrawable(new BitmapDrawable(k.k().getResources(), r3));
    }

    private static /* synthetic */ void a(final k r4, String r5, final ImageView r6, Uri r7) {
        if (((Boolean) r4.a(oj.M)).booleanValue() == true) goto L39;
        InputStream r0 = null;
        r0 = new URL(r5).openStream();     // Catch: Throwable -> L24
        final Bitmap r8 = BitmapFactory.decodeStream(r0);     // Catch: Throwable -> L24
        AppLovinSdkUtils.runOnUiThread(new g(r4, r8, r6));     // Catch: Throwable -> L24
    L28:
        zp.a(r0, r4);
        return;
    L24:
        th = move-exception;
        r4.L();     // Catch: Throwable -> L30
        if (t.a() == false) goto L28;
        r4.L().a("ImageViewUtils", "Failed to fetch image: " + r7, th);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        zp.a(r0, r4);
        throw th;
    L39:
        InputStream r9 = new URL(r5).openStream();     // Catch: Throwable -> L16
        final Bitmap r1 = BitmapFactory.decodeStream(r9);     // Catch: Throwable -> L9
        AppLovinSdkUtils.runOnUiThread(new f(r4, r1, r6));     // Catch: Throwable -> L9
        if (r9 == null) goto L42;
        r9.close();     // Catch: Throwable -> L16
        return;
    L42:
        return;
    L9:
        th = move-exception;
        if (r9 != null) goto L35;
    L15:
        throw th;     // Catch: Throwable -> L16
    L35:
        r9.close();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r4.L();
        if (t.a() == false) goto L20;
        r4.L().a("ImageViewUtils", "Failed to fetch image: " + r7, th);
    L20:
        r4.L().a("ImageViewUtils", th);
        r4.B().a("ImageViewUtils", "setImageUri", th);
    }

    public static /* synthetic */ void b(Uri r0, ImageView r1) {
        a(r0, r1);
    }

    private static /* synthetic */ void b(ImageView r1, Uri r2) {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        r1.setImageURI(r2);
        StrictMode.setThreadPolicy(r0);
    }

    private static /* synthetic */ void b(k r2, Bitmap r3, ImageView r4) {
        r2.L();
        if (t.a() == false) goto L5;
        r2.L().a("ImageViewUtils", "Image fetched");
    L5:
        r4.setImageDrawable(new BitmapDrawable(k.k().getResources(), r3));
    }

    public static /* synthetic */ void c(ImageView r0, Bitmap r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void d(k r0, Bitmap r1, ImageView r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void e(ImageView r0, Uri r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void f(ImageView r0, Uri r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void g(k r0, String r1, ImageView r2, Uri r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void h(k r0, Bitmap r1, ImageView r2) {
        b(r0, r1, r2);
    }

    public static void setAndDownscaleBitmap(final ImageView r2, final Uri r3) {
        if (r3 == null) goto L11;
        if (r2 == null) goto L12;
        k r0 = k.A0;
        if (r0 != null) goto L9;
        t.h("ImageViewUtils", "SDK has not been initialized");
        return;
    L9:
        r0.l0().b().execute(new a(r3, r2));
        return;
    L12:
        return;
    }

    public static void setAndDownscaleImageUri(final ImageView r1, final Uri r2) {
        if (r2 == null) goto L13;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.getHeight() > 0) goto L8;
    L11:
        r1.post(new b(r1, r2));
        return;
    L8:
        if (r1.getWidth() <= 0) goto L11;
        setAndDownscaleBitmap(r1, r2);
        return;
    }

    public static void setImageUri(final ImageView r4, final Uri r5, final k r6) {
        if (r4 == null) goto L19;
        if (r5 == null) goto L20;
        final String r0 = r5.toString();
        if (URLUtil.isFileUrl(r0) == false) goto L8;
    L17:
        AppLovinSdkUtils.runOnUiThread(new d(r4, r5));
        return;
    L8:
        if (URLUtil.isContentUrl(r0) == true) goto L17;
        if (r6 != null) goto L12;
        return;
    L12:
        r6.L();
        if (t.a() == false) goto L15;
        r6.L().a("ImageViewUtils", "Fetching image: " + r5);
    L15:
        r6.l0().b().execute(new c(r6, r0, r4, r5));
        return;
    L20:
        return;
    }
}
