package com.bytedance.sdk.openadsdk.kj;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import androidx.core.widget.i0;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    protected static int Jd = 30;
    public static int Mxy = 4;
    protected static long NB = 15360;
    public static int Wyp = 8;
    protected static String icD = null;
    public static int kj = 32;
    protected static String pvs = "images";
    public static int qh = 16;
    public static int sUS = 0;
    public static int so = 2;
    protected static int vG = 1;
    public static int yiw = 1;

    static {
    }

    public static boolean icD(Context r0, String r1) {
        if (i0.a(r0, r1) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected static Bitmap pvs(String r2) {
        byte[] r3 = Base64.decode(r2, 2);
        return BitmapFactory.decodeByteArray(r3, 0, r3.length);
    }

    public static boolean pvs(Context r4) {
        if (Build.VERSION.SDK_INT < 33) goto L11;
        if (i0.a(r4, "android.permission.READ_MEDIA_IMAGES") != 0) goto L7;
        boolean r5 = true;
    L8:
        boolean r0 = r5;
    L9:
        boolean r6 = true;
    L18:
        if (r6 == false) goto L21;
        if (r0 == false) goto L21;
        return true;
    L21:
        return false;
    L7:
        r5 = false;
        goto L8
    L11:
        if (i0.a(r4, "android.permission.READ_EXTERNAL_STORAGE") != 0) goto L13;
        r0 = true;
    L15:
        if (i0.a(r4, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) goto L9;
        r6 = false;
        goto L18
    L13:
        r0 = false;
        goto L15
    }

    public static boolean pvs(Context r5, int r6) {
        if (sUS != 0) goto L30;
        if (Build.VERSION.SDK_INT < 33) goto L7;
        boolean r0 = pvs(r5, "android.permission.READ_MEDIA_IMAGES");
        boolean r2 = true;
    L8:
        boolean r3 = pvs(r5, "android.permission.CAMERA");
        boolean r4 = pvs(r5, "android.permission.RECORD_AUDIO");
        PackageManager r7 = r5.getPackageManager();
        if (r0 == false) goto L12;
        if (r2 == false) goto L12;
        sUS |= yiw;
    L12:
        if (r3 == false) goto L17;
        if (r7.hasSystemFeature("android.hardware.camera") == false) goto L17;
        sUS |= so;
    L17:
        if (r7.hasSystemFeature("android.hardware.sensor.gyroscope") == false) goto L20;
        sUS |= Mxy;
    L20:
        if (r7.hasSystemFeature("android.hardware.sensor.accelerometer") == false) goto L23;
        sUS |= Wyp;
    L23:
        if (r7.hasSystemFeature("android.hardware.sensor.compass") == false) goto L25;
        sUS |= qh;
    L25:
        if (r4 == false) goto L30;
        if (r7.hasSystemFeature("android.hardware.microphone") == false) goto L30;
        sUS |= kj;
        goto L30
    L7:
        r0 = pvs(r5, "android.permission.READ_EXTERNAL_STORAGE");
        r2 = pvs(r5, "android.permission.WRITE_EXTERNAL_STORAGE");
    L30:
        if ((sUS & r6) == 0) goto L32;
        return true;
    L32:
        return false;
    }

    protected static boolean pvs(Context r0, String r1) {
        return false;
    }
}
