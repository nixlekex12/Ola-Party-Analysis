package com.yy.base.imageloader;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class q {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Bitmap.CompressFormat.values().length];
            a = r0;
            r0[Bitmap.CompressFormat.JPEG.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[Bitmap.CompressFormat.PNG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Bitmap.CompressFormat.WEBP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class b {
        public static String a(String r2) {
            String r3 = r2.toLowerCase();
            if (r3.endsWith("jpg") == false) goto L5;
        L15:
            return "image/jpeg";
        L5:
            if (r3.endsWith("jpeg") == true) goto L15;
            if (r3.endsWith("png") == false) goto L12;
            return "image/png";
        L12:
            if (r3.endsWith("gif") == false) goto L15;
            return "image/gif";
        }

        public static final String b(ContentResolver r10, String r11, Bitmap r12, String r13, String r14) {
            ContentValues r1 = new ContentValues();
            r1.put("title", r13);
            r1.put("description", r14);
            r1.put("mime_type", a(r11));
            r1.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            Uri r2 = r10.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, r1);     // Catch: Exception -> L17
            Bitmap.CompressFormat r9 = com.yy.base.utils.e.g(r13);     // Catch: Exception -> L15
            if (r12 == null) goto L13;
            OutputStream r15 = r10.openOutputStream(r2);     // Catch: Exception -> L15
            r12.compress(r9, 100, r15);     // Catch: Throwable -> L10
            r15.close();     // Catch: Exception -> L15
            long r4 = ContentUris.parseId(r2);     // Catch: Exception -> L15
            d(r10, MediaStore.Images.Thumbnails.getThumbnail(r10, r4, 1, null), r4, 50.0f, 50.0f, 3, r9);     // Catch: Exception -> L15
        L23:
            if (r2 != null) goto L25;
            return null;
        L25:
            return r2.toString();
        L10:
            th = move-exception;
            r15.close();     // Catch: Exception -> L15
            throw th;     // Catch: Exception -> L15
        L13:
            com.yy.base.logger.m.d("ViewImage", "Failed to create thumbnail, removing original", new Object[0]);     // Catch: Exception -> L15
            r10.delete(r2, null, null);     // Catch: Exception -> L15
        L22:
            r2 = null;
        L15:
            e = e;
        L19:
            com.yy.base.logger.m.c("ViewImage", "Failed to insert image", e, new Object[0]);
            if (r2 == null) goto L23;
            r10.delete(r2, null, null);
        L17:
            e = e;
            r2 = null;
            goto L19
        }

        public static final String c(ContentResolver r2, String r3, String r4, String r5) {
            FileInputStream r0 = null;
            FileInputStream r1 = new FileInputStream(r3);     // Catch: Throwable -> L12
            Bitmap r6 = x1.d(r3);     // Catch: Throwable -> L10
            String r7 = b(r2, r3, r6, r4, r5);     // Catch: Throwable -> L10
            r6.recycle();     // Catch: Throwable -> L10
            r1.close();     // Catch: IOException -> L7
        L9:
            return r7;
        L7:
            e = move-exception;
            e.printStackTrace();
        L10:
            th = th;
            r0 = r1;
        L29:
            com.yy.base.logger.m.c("ViewImage", "[insertImage]", th, new Object[0]);     // Catch: Throwable -> L20
            if (r0 != null) goto L33;
        L19:
            return "";
        L33:
            r0.close();     // Catch: IOException -> L17
        L17:
            e = move-exception;
            e.printStackTrace();
        L20:
            th = move-exception;
            if (r0 != null) goto L37;
        L26:
            throw th;
        L37:
            r0.close();     // Catch: IOException -> L24
        L24:
            e = move-exception;
            e.printStackTrace();
        L12:
            th = th;
            goto L29
        }

        public static final Bitmap d(ContentResolver r7, Bitmap r8, long r9, float r11, float r12, int r13, Bitmap.CompressFormat r14) {
            Matrix r5 = new Matrix();
            r5.setScale(r11 / r8.getWidth(), r12 / r8.getHeight());
            Bitmap r10 = com.yy.base.memoryrecycle.b.d(r8, 0, 0, r8.getWidth(), r8.getHeight(), r5, true);
            ContentValues r15 = new ContentValues(4);
            r15.put("kind", Integer.valueOf(r13));
            r15.put("image_id", Integer.valueOf((int) r9));
            r15.put("height", Integer.valueOf(r10.getHeight()));
            r15.put("width", Integer.valueOf(r10.getWidth()));
            Uri r16 = r7.insert(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, r15);
            if (r14 != null) goto L41;
            r14 = Bitmap.CompressFormat.JPEG;
        L41:
            OutputStream r17 = r7.openOutputStream(r16);     // Catch: Throwable -> L17
            r10.compress(r14, 100, r17);     // Catch: Throwable -> L15
            if (r17 != null) goto L39;
        L14:
            return r10;
        L39:
            r17.close();     // Catch: IOException -> L12
        L12:
            e = move-exception;
            e.printStackTrace();
        L15:
            th = th;
        L43:
            com.yy.base.logger.m.c("ViewImage", "[StoreThumbnail]", th, new Object[0]);     // Catch: Throwable -> L26
            if (r17 != null) goto L33;
        L25:
            return null;
        L33:
            r17.close();     // Catch: IOException -> L23
        L23:
            e = move-exception;
            e.printStackTrace();
        L26:
            th = move-exception;
            if (r17 != null) goto L35;
        L32:
            throw th;
        L35:
            r17.close();     // Catch: IOException -> L30
        L30:
            e = move-exception;
            e.printStackTrace();
        L17:
            th = th;
            r17 = null;
            goto L43
        }
    }

    public static void a(View r1, Bitmap r2) {
        if (r1 != null) goto L8;
        return;
    L8:
        r1.draw(new Canvas(r2));     // Catch: NullPointerException -> L6
        return;
    L6:
        com.yy.base.logger.m.d("ViewImage", "view is null", new Object[0]);
    }

    @Nullable
    public static Bitmap b(View r1) {
        return d(r1, Bitmap.Config.ARGB_4444);
    }

    public static Bitmap c(View r3, int r4, int r5, Bitmap.Config r6) {
        Bitmap r2 = null;
        if (r3 != null) goto L10;
        com.yy.base.logger.m.d("ViewImage", "[getViewImage] null view", new Object[0]);
        return null;
    L10:
        r2 = com.yy.base.memoryrecycle.b.a(r4, r5, r6);     // Catch: Throwable -> L6
        a(r3, r2);     // Catch: Throwable -> L6
        return r2;
    L6:
        th = move-exception;
        com.yy.base.logger.m.c("ViewImage", "[getViewImage]", th, new Object[0]);
        return r2;
    }

    public static Bitmap d(View r2, Bitmap.Config r3) {
        return c(r2, r2.getMeasuredWidth(), r2.getMeasuredHeight(), r3);
    }

    public static void e(String r7) {
        if (w1.l0(r7) == true) goto L11;
        com.yy.base.logger.m.d("ViewImage", "insert to album error, file not exist", new Object[0]);
        return;
    L11:
        File r0 = new File(r7);     // Catch: Exception -> L8
        b.c(com.yy.base.g.b.getContentResolver(), r0.getAbsolutePath(), r0.getName(), null);     // Catch: Exception -> L8
        com.yy.base.g.b.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + r0.getAbsolutePath())));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("ViewImage", "save to album error", e, new Object[0]);
    }

    @WorkerThread
    public static String f(Bitmap r6, String r7, String r8, boolean r9, Bitmap.CompressFormat r10) {
        if (r10 != null) goto L4;
        r10 = Bitmap.CompressFormat.JPEG;
    L4:
        String r3 = "";
        if (TextUtils.isEmpty(r7) == true) goto L27;
        if (r7.lastIndexOf(".") == (-1)) goto L9;
        String r0 = r7.substring(r7.lastIndexOf("."), r7.length());
    L10:
        int r4 = a.a[r10.ordinal()];
        if (r4 == 1) goto L22;
        if (r4 != 2) goto L14;
        String r5 = ".png";
        if (".png".equals(r0) == true) goto L27;
        StringBuilder r1 = new StringBuilder();
    L25:
        r1.append(r7);
        r1.append(r5);
        r7 = r1.toString();
        goto L27
    L14:
        if (r4 != 3) goto L27;
        r5 = ".webp";
        if (".webp".equals(r0) == true) goto L27;
        r1 = new StringBuilder();
        goto L25
    L22:
        r5 = ".jpg";
        if (".jpg".equals(r0) == true) goto L27;
        r1 = new StringBuilder();
        goto L25
    L9:
        r0 = "";
    L27:
        if (r6 != null) goto L29;
    L55:
        com.yy.base.logger.m.d("ViewImage", "[saveImg] wrong params, bitmap: %s, parentPath: %s", new Object[]{r6, r8});
    L56:
        return r3;
    L29:
        if (r6.isRecycled() == true) goto L55;
        if (r.e(r8) == true) goto L55;
        File r2 = new File(r8);     // Catch: Exception -> L44
        if (r2.exists() == true) goto L36;
        r2.mkdirs();     // Catch: Exception -> L44
    L36:
        File r11 = new File(r2, r7);     // Catch: Exception -> L44
    L42:
        e = e;
    L46:
        com.yy.base.logger.m.c("ViewImage", "save error", e, new Object[0]);
    L47:
        if (r9 == false) goto L56;
        if (TextUtils.isEmpty(r3) == true) goto L56;
        if (r11 == null) goto L56;
        b.c(com.yy.base.g.b.getContentResolver(), r11.getAbsolutePath(), r11.getName(), null);     // Catch: Exception -> L53
        com.yy.base.g.b.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + r3)));     // Catch: Exception -> L53
    L53:
        e = move-exception;
        com.yy.base.logger.m.c("ViewImage", "save to album error", e, new Object[0]);
        goto L56
    L38:
        if (r11.exists() == false) goto L40;
        r11.delete();     // Catch: Exception -> L42
    L40:
        FileOutputStream r12 = new FileOutputStream(r11);     // Catch: Exception -> L42
        r6.compress(r10, 80, r12);     // Catch: Exception -> L42
        r12.flush();     // Catch: Exception -> L42
        r12.close();     // Catch: Exception -> L42
        r3 = r11.getAbsolutePath();     // Catch: Exception -> L42
        com.yy.base.logger.m.o();     // Catch: Exception -> L42
    L44:
        e = e;
        r11 = null;
        goto L46
    }

    @WorkerThread
    public static String g(Bitmap r0, String r1, String r2, Bitmap.CompressFormat r3, boolean r4) {
        return f(r0, r1, r2, r4, r3);
    }

    @WorkerThread
    public static String h(Bitmap r1, String r2, String r3, Bitmap.CompressFormat r4) {
        return f(r1, r2, r3, false, r4);
    }
}
