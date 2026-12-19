package com.yy.base.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    private static Pattern a;
    private static float b;
    private static float c;
    private static float d;
    private static int e;
    private static int f;

    static {
        a = Pattern.compile("[a-zA-Z_0-9\\.\\-\\(\\)\\%]+");
        b = -1.0f;
        c = -1.0f;
        d = -1.0f;
        e = -1;
        f = -1;
    }

    public static int a(BitmapFactory.Options r5, int r6, int r7) {
        int r0 = r5.outHeight;
        int r8 = r5.outWidth;
        int r1 = 1;
        if (r0 > r7) goto L5;
        if (r8 > r6) goto L5;
    L18:
        return r1;
    L5:
        int r2 = Math.round(r0 / r7);
        int r3 = Math.round(r8 / r6);
        if (r2 < r3) goto L9;
        r2 = r3;
    L9:
        if (r2 <= 0) goto L12;
        r1 = r2;
    L12:
        float r4 = r8 * r0;
        float r9 = (r6 * r7) * 2;
    L14:
        if ((r4 / (r1 * r1)) > r9) goto L19;
        if (k(r1, r8, r0) == false) goto L18;
    L19:
        r1 = r1 + 1;
        goto L14
    }

    public static Bitmap b(String r1, d r2) {
        return c(r1, r2, false);
    }

    public static Bitmap c(String r4, d r5, boolean r6) {
        Bitmap r0 = null;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length() != 0) goto L14;
        return null;
    L14:
        BitmapFactory.Options r2 = new BitmapFactory.Options();     // Catch: OutOfMemoryError -> L10
        r2.inPreferredConfig = r5.d().a();     // Catch: OutOfMemoryError -> L10
        r2.inJustDecodeBounds = true;     // Catch: OutOfMemoryError -> L10
        x1.e(r4, r2);     // Catch: OutOfMemoryError -> L10
        r2.inSampleSize = a(r2, r5.c().b(), r5.c().a());     // Catch: OutOfMemoryError -> L10
        r2.inJustDecodeBounds = false;     // Catch: OutOfMemoryError -> L10
        r0 = x1.e(r4, r2);     // Catch: OutOfMemoryError -> L10
    L11:
        if (r6 == true) goto L13;
        return r0;
    L13:
        return t(r4, r0);
    L10:
        com.yy.base.logger.m.d("ImageUtil", "Decode file oom.", new Object[0]);
        System.gc();
        goto L11
    }

    public static Bitmap d(Context r2, int r3, int r4, int r5, d r6) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        if (r6 == null) goto L5;
        Bitmap.Config r7 = r6.d().a();
    L6:
        r0.inPreferredConfig = r7;
        com.yy.base.memoryrecycle.b.m(r2.getResources(), r3, r0);
        r0.inSampleSize = a(r0, r4, r5);
        r0.inJustDecodeBounds = false;
        return com.yy.base.memoryrecycle.b.m(r2.getResources(), r3, r0);
    L9:
        com.yy.base.logger.m.d("ImageUtil", "decodeSampledBitmapFromResourceId oom.", new Object[0]);
        System.gc();
        return null;
    L5:
        r7 = Bitmap.Config.RGB_565;
        goto L6
    }

    public static Bitmap e(Context r2, int r3, d r4) {
        return d(r2, r3, r4.c().b(), r4.c().a(), r4);
    }

    public static String f(String r6) {
        SystemClock.elapsedRealtime();
        if (TextUtils.isEmpty(r6) == true) goto L23;
        int r0 = r6.lastIndexOf(35);
        boolean r1 = false;
        if (r0 <= 0) goto L7;
        r6 = r6.substring(0, r0);
    L7:
        int r2 = r6.lastIndexOf(63);
        if (r2 <= 0) goto L10;
        r6 = r6.substring(0, r2);
    L10:
        int r3 = r6.lastIndexOf(47);
        if (r3 < 0) goto L14;
        r6 = r6.substring(r3 + 1);
    L14:
        if (r6.isEmpty() == true) goto L23;
        int r4 = r6.lastIndexOf(46);
        if (r4 < 0) goto L23;
        r1 = a.matcher(r6).matches();     // Catch: Exception -> L19
    L21:
        if (r1 == false) goto L23;
        return r6.substring(r4 + 1);
    L19:
        e = move-exception;
        com.yy.base.logger.m.c("ImageUtil", "getFileExtensionFromUrl", e, new Object[0]);
    L23:
        return "";
    }

    private static float g() {
        float r0 = c;
        if (r0 <= 0.0f) goto L5;
        return r0;
    L5:
        int r1 = d1.l("image_scale_switch", 0);
        int r2 = d1.l("image_global_scale_switch", 0);
        if (r1 == 1) goto L21;
        if (r2 == 1) goto L21;
        c = 1.0f;
        if (com.yy.base.g.c() == false) goto L14;
        float r3 = 0.5f;
    L12:
        c = r3;
    L20:
        return c;
    L14:
        if (com.yy.base.g.e != 2) goto L20;
        if (w0.i() > 720) goto L18;
        r3 = 0.95f;
        goto L12
    L18:
        r3 = 0.9f;
    L21:
        return 1.0f;
    }

    public static int h() {
        int r0 = f;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        int r1 = s(a1.f().e(), true);
        f = r1;
        return r1;
    }

    public static int i() {
        int r0 = e;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        int r1 = s(a1.f().m(), true);
        e = r1;
        return r1;
    }

    private static float j() {
        float r0 = b;
        if (r0 <= 0.0f) goto L5;
        return r0;
    L5:
        int r1 = d1.l("image_scale_switch", 0);
        int r2 = d1.l("image_global_scale_switch", 0);
        if (r1 == 1) goto L18;
        if (r2 == 1) goto L18;
        b = 1.0f;
        if (com.yy.base.g.c() == false) goto L14;
        float r3 = 0.4f;
    L12:
        b = r3;
    L17:
        return b;
    L14:
        if (com.yy.base.g.e != 2) goto L17;
        r3 = 0.5f;
    L18:
        return 1.0f;
    }

    public static boolean k(int r1, int r2, int r3) {
        if (r1 <= 2) goto L6;
        r1 = (r1 / 2) * 2;
    L6:
        if ((r2 / r1) <= 4096) goto L8;
        return true;
    L8:
        if ((r3 / r1) > 4096) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean l(String r0) {
        return m(r0);
    }

    public static boolean m(String r1) {
        return p(r1, "gif");
    }

    public static boolean n(String r1) {
        if (o(r1) == false) goto L5;
    L10:
        return true;
    L5:
        if (q(r1) == true) goto L10;
        if (l(r1) == true) goto L10;
        return false;
    }

    public static boolean o(String r1) {
        if (p(r1, "jpg") == false) goto L5;
    L8:
        return true;
    L5:
        if (p(r1, "jpeg") == true) goto L8;
        return false;
    }

    private static boolean p(String r0, String r1) {
        return p1.n(r1, f(r0));
    }

    public static boolean q(String r1) {
        return p(r1, "png");
    }

    public static boolean r(String r2) {
        if (p1.E(r2) == false) goto L6;
        return false;
    L6:
        if (r2.contains("webp") == true) goto L8;
    L11:
        return false;
    L8:
        if (r2.contains("anim") == false) goto L11;
        return true;
    }

    public static int s(int r0, boolean r1) {
        if (r0 > 0) goto L4;
        return r0;
    L4:
        if (r1 == false) goto L6;
        float r2 = g();
    L8:
        return Math.round(r2 * r0);
    L6:
        r2 = j();
        goto L8
    }

    public static Bitmap t(String r8, Bitmap r9) {
        int r10 = new ExifInterface(r8).c("Orientation", 1);     // Catch: Throwable -> L18
        Matrix r6 = new Matrix();     // Catch: Throwable -> L18
        if (r10 != 3) goto L6;
        int r11 = 180;
    L16:
        r6.postRotate(r11);     // Catch: Throwable -> L18
        return com.yy.base.memoryrecycle.b.d(r9, 0, 0, r9.getWidth(), r9.getHeight(), r6, false);
    L6:
        if (r10 != 8) goto L8;
        r11 = 270;
        goto L16
    L8:
        if (r10 != 5) goto L10;
        r11 = 45;
        goto L16
    L10:
        if (r10 == 6) goto L12;
        r11 = 0;
        goto L16
    L12:
        r11 = 90;
    L18:
        com.yy.base.logger.m.d("ImageUtil", "RotateBitmap error", new Object[0]);
        return r9;
    }
}
