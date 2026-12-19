package com.yy.base.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.bridge.FrameworkBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class x1 {
    private static final int a = 0;
    private static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 0;
    public static int f;
    private static Bitmap g;
    private static Bitmap h;
    private static Bitmap i;
    private static Bitmap j;
    private static Bitmap k;
    private static int l;
    private static int m;

    static {
        int r0 = w0.i();
        a = r0;
        int r1 = w0.f();
        b = r1;
        int r2 = w0.k(r0);
        c = r2;
        d = w0.k(r1);
        e = r2 / 2;
        f = -1;
        g = null;
        h = null;
        i = null;
        j = null;
        k = null;
        l = -1;
        m = -1;
    }

    public static boolean A(String r6) {
        if (p1.E(r6) == false) goto L6;
        return false;
    L6:
        if (b1.c() == true) goto L28;
    L17:
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.outHeight = 0;
        r0.inJustDecodeBounds = true;
        e(r6, r0);     // Catch: Throwable -> L24
        if (r0.outWidth <= 0) goto L32;
        if (r0.outHeight <= 0) goto L33;
        return true;
    L33:
        return false;
    L32:
        return false;
    L24:
        com.yy.base.logger.m.p();
        return false;
    L28:
        if (B(r6, MediaStore.Images.Media.EXTERNAL_CONTENT_URI) == false) goto L26;
        return true;
    L26:
        if (B(r6, MediaStore.Images.Media.getContentUri("external_primary")) == false) goto L17;
        return true;
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("YYImageUtils", "isImage", e, new Object[0]);
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("YYImageUtils", "isImage", e, new Object[0]);
        goto L26
    }

    private static boolean B(String r8, Uri r9) {
        Cursor r10 = com.yy.base.g.b.getContentResolver().query(r9, new String[]{"_id"}, "_data=? ", new String[]{r8}, null);
        if (r10 != null) goto L5;
    L8:
        return false;
    L5:
        if (r10.moveToFirst() == false) goto L8;
        r10.close();
        return true;
    }

    public static boolean C() {
        if (l != (-1)) goto L6;
        l = "samsung".equalsIgnoreCase(Build.BRAND) ? 1 : 0;
    L6:
        if (l == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static void D() {
        f = -1;
    }

    public static Bitmap E(Bitmap r8, int r9, int r10) {
        if (r8 != null) goto L5;
        return null;
    L5:
        int r4 = r8.getWidth();
        int r5 = r8.getHeight();
        float r11 = Math.min(r9 / r4, r10 / r5);
        Matrix r6 = new Matrix();
        r6.postScale(r11, r11);
        return com.yy.base.memoryrecycle.b.d(r8, 0, 0, r4, r5, r6, true);
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("YYImageUtils", "resizeBitmap OOM %s", e, new Object[0]);
        return null;
    }

    public static boolean F(Bitmap r1, String r2) throws Exception {
        if (r1 == null) goto L7;
        if (r2 == null) goto L8;
        w1 r3 = w1.o0(r2, false);
        boolean r0 = r3.N0(r1, 75);
        r3.l();
        return r0;
    L8:
        return false;
    L7:
        return false;
    }

    private static boolean G(ContentResolver r2, Uri r3) {
        int r4 = q.a(o(r2, r3)).c("Orientation", -1);
        if (r4 != 6) goto L7;
    L8:
        return true;
    L7:
        if (r4 == 8) goto L8;
        return false;
    L10:
        com.yy.base.logger.m.w("YYImageUtils", "could not read exif info of the image: " + r3, new Object[0]);
        return false;
    }

    public static boolean a(String r1) {
        if (r1 != null) goto L4;
    L12:
        return false;
    L4:
        if (r1.startsWith("http") == false) goto L12;
        if (r1.contains("resize,") == true) goto L12;
        if (r1.contains(".svga") == true) goto L12;
        if (r1.contains("format,") == true) goto L12;
        return true;
    }

    public static boolean b() {
        return FrameworkBridge.INSTANCE.canUseWebp();
    }

    public static Rect c(String r3) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        e(r3, r0);
        return new Rect(0, 0, r0.outWidth, r0.outHeight);
    }

    public static Bitmap d(String r1) {
        return e(r1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Bitmap e(String r6, BitmapFactory.Options r7) {
        if (p1.E(r6) == false) goto L31;
        return null;
    L31:
        ?? r2 = w1.e0(r6);     // Catch: OutOfMemoryError -> L28
        if (r2 == 0) goto L38;
        ParcelFileDescriptor r3 = com.yy.base.g.b.getContentResolver().openFileDescriptor(Uri.parse(r6), "r");     // Catch: Throwable -> L17 FileNotFoundException -> L19
        if (r3 != null) goto L32;
        Bitmap r8 = null;
    L15:
        w1.m(r3);     // Catch: OutOfMemoryError -> L28
        return r8;
    L32:
        r8 = com.yy.base.memoryrecycle.b.k(r3.getFileDescriptor(), null, r7);     // Catch: FileNotFoundException -> L12 Throwable -> L23
    L12:
        e = e;
    L21:
        com.yy.base.logger.m.c("ImImageUploader", "openFileDescriptor error: ", e, new Object[0]);     // Catch: Throwable -> L23
        w1.m(r3);     // Catch: OutOfMemoryError -> L28
        return null;
    L19:
        e = e;
        r3 = null;
    L17:
        th = th;
        r2 = 0;
    L24:
        w1.m(r2);     // Catch: OutOfMemoryError -> L28
        throw th;     // Catch: OutOfMemoryError -> L28
    L38:
        return com.yy.base.memoryrecycle.b.j(r6, r7);
    L23:
        th = th;
    L28:
        com.yy.base.logger.m.d("YYImageUtils", "oom: " + r6, new Object[0]);
        return null;
    }

    public static Bitmap f(Context r0, int r1) {
        return com.yy.base.memoryrecycle.b.l(r0.getResources(), r1);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("YYImageUtils", e);
        return null;
    }

    public static Point g(ContentResolver r4, Uri r5) {
        InputStream r0 = null;
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L15 FileNotFoundException -> L17
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L15 FileNotFoundException -> L17
        InputStream r6 = r4.openInputStream(r5);     // Catch: Throwable -> L15 FileNotFoundException -> L17
        com.yy.base.memoryrecycle.b.o(r6, null, r1);     // Catch: Throwable -> L11 FileNotFoundException -> L13
        Point r2 = new Point(r1.outWidth, r1.outHeight);     // Catch: Throwable -> L11 FileNotFoundException -> L13
        if (r6 != null) goto L33;
    L10:
        return r2;
    L33:
        r6.close();     // Catch: IOException -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    L13:
        e = e;
        r0 = r6;
    L18:
        com.yy.base.logger.m.c("YYImageUtils", "getBitmapBound error", e, new Object[0]);     // Catch: Throwable -> L15
        Point r7 = new Point(0, 0);     // Catch: Throwable -> L15
        if (r0 != null) goto L31;
    L24:
        return r7;
    L31:
        r0.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        e.printStackTrace();
    L11:
        th = th;
        r0 = r6;
    L25:
        if (r0 != null) goto L37;
    L30:
        throw th;
    L37:
        r0.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        e.printStackTrace();
    L15:
        th = th;
    L17:
        e = e;
        goto L18
    }

    public static Point h(ContentResolver r3, Uri r4) {
        Point r0 = g(r3, r4);
        int r1 = r0.x;
        int r2 = r0.y;
        if (G(r3, r4) == false) goto L6;
        r1 = r0.y;
        r2 = r0.x;
    L6:
        return new Point(r1, r2);
    }

    public static int i(String r4) {
        int r5 = new ExifInterface(new File(r4).getAbsolutePath()).c("Orientation", 1);     // Catch: Exception -> L14
        if (r5 == 3) goto L21;
        if (r5 == 6) goto L20;
        if (r5 == 8) goto L19;
        return 0;
    L19:
        return 270;
    L20:
        return 90;
    L21:
        return 180;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("YYImageUtils", "getCameraPhotoOrientation error", e, new Object[0]);
        return 0;
    }

    @NonNull
    @Deprecated
    public static String j(int r1) {
        int r2 = a1.f().b(r1);
        return w(r2, r2, true, r2);
    }

    public static String k(int r2, int r3, int r4, int r5) {
        return "?x-oss-process=image/crop,x_" + r2 + ",y_" + r3 + ",w_" + r4 + ",h_" + r5;
    }

    @Deprecated
    public static String l(int r2) {
        return "?x-oss-process=image/resize,m_fill,w_" + r2 + ",h_" + r2 + "/format,webp";
    }

    public static Uri m(Context r10, File r11) {
        String r0 = r11.getAbsolutePath();
        Cursor r1 = r10.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{r0}, null);
        if (r1 == null) goto L9;
        if (r1.moveToFirst() == false) goto L9;
        int r12 = r1.getInt(r1.getColumnIndex("_id"));
        r1.close();
        return Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "" + r12);
    L9:
        if (r11.exists() == true) goto L11;
        return null;
    L11:
        if (b1.c() == false) goto L14;
        ContentResolver r13 = r10.getContentResolver();
        Uri r2 = MediaStore.Images.Media.getContentUri("external_primary");
        ContentValues r3 = new ContentValues();
        r3.put("_display_name", r11.getName());
        r3.put("mime_type", "image/jpeg");
        r3.put("relative_path", "DCIM/" + UUID.randomUUID().toString());
        r3.put("is_pending", 1);
        Uri r14 = r13.insert(r2, r3);
        r3.clear();
        r3.put("is_pending", 0);
        r13.update(r2, r3, null, null);
        return r14;
    L14:
        ContentValues r15 = new ContentValues();
        r15.put("_data", r0);
        return r10.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, r15);
    }

    @NonNull
    public static String n(int r6, int r7, boolean r8) {
        int r9 = (int) (((double) r6) * 0.06d);
        int r0 = 35;
        if (r9 > 35) goto L6;
        r9 = 35;
    L6:
        int r10 = (int) (((double) r7) * 0.06d);
        if (r10 <= 35) goto L9;
        r0 = r10;
    L9:
        if (r8 == true) goto L11;
    L13:
        boolean r11 = false;
    L15:
        if (r11 == false) goto L19;
        StringBuilder r12 = new StringBuilder();
        r12.append("?x-oss-process=image/resize,w_");
        r12.append(r9);
        r12.append(",h_");
        r12.append(r0);
        String r13 = "/quality,Q_20/format,webp";
    L17:
        r12.append(r13);
        return r12.toString();
    L19:
        r12 = new StringBuilder();
        r12.append("?x-oss-process=image/resize,w_");
        r12.append(r9);
        r12.append(",h_");
        r12.append(r0);
        r13 = "/quality,Q_20";
        goto L17
    L11:
        if (b() == false) goto L13;
        r11 = true;
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    public static String o(ContentResolver r9, Uri r10) {
        ?? r1 = 0;
        if (r10 != null) goto L35;
        return null;
    L35:
        if (RemoteMessageConst.Notification.CONTENT.equals(r10.getScheme()) == false) goto L34;
        Cursor r11 = r9.query(r10, new String[]{"_data"}, null, null, null);     // Catch: Throwable -> L20 Exception -> L22
        if (r11 != null) goto L36;
    L17:
        if (r11 == null) goto L19;
        r11.close();
    L19:
        return null;
    L36:
    L15:
        e = e;
    L24:
        e.printStackTrace();     // Catch: Throwable -> L28
        if (r11 == null) goto L27;
        r11.close();
    L27:
        return null;
    L10:
        if (r11.moveToFirst() == false) goto L17;
        String r12 = r11.getString(r11.getColumnIndex("_data"));     // Catch: Exception -> L15 Throwable -> L28
        r11.close();
        return r12;
    L22:
        e = e;
        r11 = null;
    L20:
        th = th;
    L30:
        if (r1 == 0) goto L32;
        r1.close();
    L32:
        throw th;
    L34:
        return r10.getPath();
    L28:
        th = th;
        r1 = r9;
        goto L30
    }

    public static Bitmap p(Bitmap r7) {
        Bitmap r0 = com.yy.base.memoryrecycle.b.a(r7.getWidth(), r7.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        Paint r2 = new Paint();
        Rect r3 = new Rect(0, 0, r7.getWidth(), r7.getHeight());
        RectF r4 = new RectF(r3);
        r2.setAntiAlias(true);
        r1.drawARGB(0, 0, 0, 0);
        r2.setColor(-1);
        r1.drawRoundRect(r4, r7.getWidth() / 2, r7.getHeight() / 2, r2);
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r1.drawBitmap(r7, r3, r3, r2);
        return r0;
    }

    public static String q(int r1, int r2) {
        return v(a1.f().b(r1), a1.f().b(r2), true);
    }

    public static String r() {
        return s(75);
    }

    public static String s(int r1) {
        return t(r1, true);
    }

    public static String t(int r1, boolean r2) {
        int r3 = a1.f().b(r1);
        return v(r3, r3, r2);
    }

    public static String u() {
        int r0 = w0.i() / 2;
        return v(r0, r0, true);
    }

    @NonNull
    @Deprecated
    public static String v(int r2, int r3, boolean r4) {
        if (r4 == true) goto L4;
    L6:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L16;
        if (r2 <= 0) goto L14;
        if (r3 <= 0) goto L21;
        StringBuilder r6 = new StringBuilder();
        r6.append("?x-oss-process=image/resize,w_");
        r6.append(r2);
        r6.append(",h_");
        r6.append(r3);
        r6.append("/format,webp");
    L13:
        return r6.toString();
    L21:
        return "?x-oss-process=image/format,webp";
    L14:
        return "?x-oss-process=image/format,webp";
    L16:
        if (r2 <= 0) goto L19;
        if (r3 <= 0) goto L22;
        r6 = new StringBuilder();
        r6.append("?x-oss-process=image/resize,w_");
        r6.append(r2);
        r6.append(",h_");
        r6.append(r3);
        goto L13
    L22:
        return "";
    L19:
        return "";
    L4:
        if (b() == false) goto L6;
        r5 = true;
        goto L8
    }

    @Deprecated
    public static String w(int r4, int r5, boolean r6, int r7) {
        if (r6 == true) goto L4;
    L6:
        boolean r0 = false;
    L8:
        if (r0 == true) goto L10;
        if (r4 <= 0) goto L24;
        if (r5 <= 0) goto L26;
        if (r6 == false) goto L23;
        if (r7 <= 0) goto L23;
        return "?x-oss-process=image/resize,w_" + r4 + ",h_" + r5 + "/circle,r_" + r7 + "/format,png";
    L23:
        return "?x-oss-process=image/resize,w_" + r4 + ",h_" + r5 + "/circle,r_" + r7;
    L26:
        return "";
    L24:
        return "";
    L10:
        if (r4 <= 0) goto L15;
        if (r5 <= 0) goto L15;
        return "?x-oss-process=image/resize,w_" + r4 + ",h_" + r5 + "/circle,r_" + r7 + "/format,webp";
    L15:
        return "?x-oss-process=image/circle,r_" + r7 + "/format,webp";
    L4:
        if (b() == false) goto L6;
        r0 = true;
        goto L8
    }

    public static boolean x() {
        if (m != (-1)) goto L10;
        if (Build.VERSION.SDK_INT != 28) goto L7;
        int r0 = 1;
    L8:
        m = r0;
        goto L10
    L7:
        r0 = 0;
    L10:
        if (m != 1) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean y(String r1) {
        if (p1.G(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (r1.startsWith("http") == false) goto L7;
        return true;
    }

    public static boolean z(File r0) {
        if (r0 != null) goto L6;
        return false;
    L6:
        return A(r0.getPath());
    }
}
