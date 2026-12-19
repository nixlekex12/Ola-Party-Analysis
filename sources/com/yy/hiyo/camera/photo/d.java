package com.yy.hiyo.camera.photo;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.q;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.io.File;
import java.io.OutputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.a) == true) goto L25;
            File r0 = null;
            String r1 = UUID.randomUUID().toString() + d.b(this.a);
        L20:
            e = move-exception;
            m.c("ImgDownloader", "download image url: " + this.a + ", saveTo: " + r0 + ", fileName: " + r1, e, new Object[0]);
            return;
        L6:
            if (b1.c() == false) goto L8;
        L15:
            com.yy.base.imageloader.g.p0(this.a, r0, r1);     // Catch: Exception -> L20
            if (b1.c() == true) goto L18;
            com.yy.base.g.b.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + r0.getAbsolutePath())));     // Catch: Exception -> L20
        L18:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.toast_save_success), 0);     // Catch: Exception -> L20
            return;
        L8:
            if (Build.BRAND.equals("Xiaomi") == false) goto L10;
            File r3 = new File(Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera");     // Catch: Exception -> L20
        L12:
            if (r3.exists() == true) goto L14;
            r3.mkdirs();     // Catch: Exception -> L20
        L14:
            r0 = new File(r3 + "/" + r1);     // Catch: Exception -> L20
            goto L15
        L10:
            r3 = new File(Environment.getExternalStorageDirectory().getPath() + "/DCIM");     // Catch: Exception -> L20
            goto L12
        }
    }

    class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        b(Context r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(Context r0, Bitmap r1, String r2, String r3) {
            b(r0, r1, r2, r3);
        }

        private static /* synthetic */ void b(Context r0, Bitmap r1, String r2, String r3) {
            d.c(r0, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            ToastUtils.q(this.a, x0.k(R.string.network_error), 0);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(final Bitmap r5) {
            if (r5 != null) goto L5;
            m.d("ImgDownloader", "downloadImgWithMark onResourceReady bitmap is null", new Object[0]);
            ToastUtils.q(this.a, x0.k(R.string.network_error), 0);
            return;
        L5:
            final Context r0 = this.a;
            final String r1 = this.b;
            final String r2 = this.c;
            u.q(new e(r0, r5, r1, r2));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public static /* synthetic */ void a(ContentResolver r0, Uri r1, Bitmap r2, Context r3) {
        j(r0, r1, r2, r3);
    }

    static /* synthetic */ String b(String r0) {
        return i(r0);
    }

    static /* synthetic */ void c(Context r0, Bitmap r1, String r2, String r3) {
        d(r0, r1, r2, r3);
    }

    @WorkerThread
    private static void d(@NonNull Context r24, @NonNull Bitmap r25, @NonNull String r26, @Nullable String r27) {
        m.l("ImgDownloader", "addWaterMark from %d x %d, url: %s", new Object[]{Integer.valueOf(r25.getWidth()), Integer.valueOf(r25.getHeight()), r26});
        Bitmap r3 = null;
        Bitmap r7 = Bitmap.createBitmap(r25.getWidth(), r25.getHeight(), Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L25
        Canvas r8 = new Canvas(r7);     // Catch: Throwable -> L23
        r8.drawBitmap(r25, 0.0f, 0.0f, null);     // Catch: Throwable -> L23
        if (r25.getWidth() >= 360) goto L7;
    L15:
        int r9 = 0;
    L17:
        if (TextUtils.isEmpty(r27) == true) goto L21;
        m.l("ImgDownloader", "addWaterMark nick: " + r27, new Object[0]);     // Catch: Throwable -> L23
        Paint r14 = new Paint(5);     // Catch: Throwable -> L23
        r14.setColor(-1);     // Catch: Throwable -> L23
        r14.setTextSize(w0.n(12.0f));     // Catch: Throwable -> L23
        String r0 = "@" + r27;     // Catch: Throwable -> L23
        int r6 = w0.d(10.0f);     // Catch: Throwable -> L23
        int r11 = r14.breakText(r0, 0, r0.length(), true, ((r25.getWidth() - r9) - w0.d(10.0f)) - r6, new float[1]);     // Catch: Throwable -> L23
        m.l("ImgDownloader", "addWaterMark measuredCount: " + r11, new Object[0]);     // Catch: Throwable -> L23
        if (r11 <= 1) goto L28;
        r8.drawText(r0, 0, r11, r6, r25.getHeight() - w0.d(11.0f), r14);     // Catch: Throwable -> L23
    L28:
        if (r7 != null) goto L31;
        ToastUtils.q(r24, x0.k(R.string.tips_unknown_error), 0);
        return;
    L31:
        k(r24, r26, r7);
        return;
    L21:
        m.d("ImgDownloader", "addWaterMark watermark nick is null", new Object[0]);     // Catch: Throwable -> L23
        goto L28
    L7:
        if (r25.getHeight() < 360) goto L15;
        int r10 = w0.d(50.0f);     // Catch: Throwable -> L23
        int r15 = 50;
        int r16 = (r25.getWidth() * 110) / 360;     // Catch: Throwable -> L23
        if (r16 <= r10) goto L11;
        r15 = r10;
    L14:
        int r13 = (int) ((r15 * 34.0f) / 110.0f);     // Catch: Throwable -> L23
        int r17 = w0.d(10.0f);     // Catch: Throwable -> L23
        int r12 = (r25.getWidth() - r15) - r17;     // Catch: Throwable -> L23
        int r18 = (r25.getHeight() - r13) - r17;     // Catch: Throwable -> L23
        Rect r4 = new Rect(r12, r18, r15 + r12, r13 + r18);     // Catch: Throwable -> L23
        Bitmap r19 = BitmapFactory.decodeResource(r24.getResources(), R.drawable.hago_mark_logo);     // Catch: Throwable -> L23
        m.l("ImgDownloader", "markBitmap size: " + r19.getWidth() + " x " + r19.getHeight() + ", maxWidth: " + r10 + ", actualRect: " + r4, new Object[0]);     // Catch: Throwable -> L23
        r9 = r4.width() + r17;     // Catch: Throwable -> L23
        r8.drawBitmap(r19, null, r4, new Paint(5));     // Catch: Throwable -> L23
        goto L17
    L11:
        if (r16 < 50) goto L14;
        r15 = r16;
    L23:
        th = th;
        r3 = r7;
    L27:
        m.d("ImgDownloader", "addWaterMark error: " + Log.getStackTraceString(th), new Object[0]);
        r7 = r3;
    L25:
        th = th;
        goto L27
    }

    private static void e(String r1) {
        u.q(new a(r1));
    }

    public static void f(@NonNull String r1, boolean r2, @Nullable String r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        g(com.yy.base.g.b, r1, r3);
        return;
    L7:
        e(r1);
    }

    private static void g(@NonNull Context r4, @Nullable String r5, @Nullable String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        m.d("ImgDownloader", "downloadImgWithMark url is empty", new Object[0]);
        ToastUtils.q(r4, x0.k(R.string.tips_unknown_error), 0);
        return;
    L6:
        m.l("ImgDownloader", "downloadImgWithMark url: " + r5, new Object[0]);
        com.yy.base.imageloader.g.H(r4, r5, new b(r4, r5, r6));
    }

    private static String h() {
        StringBuilder r0 = new StringBuilder();
        r0.append("getImageDir brand: ");
        String r1 = Build.BRAND;
        r0.append(r1);
        m.l("ImgDownloader", r0.toString(), new Object[0]);
        if (r1.equalsIgnoreCase("Xiaomi") == false) goto L5;
        File r2 = new File(Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera");
    L14:
    L10:
        e = move-exception;
        m.d("ImgDownloader", "getImageDir mkdirs error: " + Log.getStackTraceString(e), new Object[0]);
    L13:
        return r2.getAbsolutePath();
    L7:
        if (r2.exists() == true) goto L13;
        r2.mkdirs();     // Catch: Exception -> L10
        goto L13
    L5:
        r2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        goto L14
    }

    private static String i(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L17;
        String r3 = r2.toLowerCase();
        if (r3.endsWith("jpg") == true) goto L17;
        if (r3.endsWith("jpeg") == true) goto L17;
        if (r3.endsWith("png") == false) goto L14;
        return ".png";
    L14:
        if (r3.endsWith("gif") == false) goto L17;
        return ".gif";
    L17:
        return ".jpg";
    }

    private static /* synthetic */ void j(ContentResolver r17, Uri r18, Bitmap r19, Context r20) {
        OutputStream r14 = null;
        OutputStream r8 = r17.openOutputStream(r18);     // Catch: Throwable -> L30 Exception -> L32
        r19.compress(Bitmap.CompressFormat.JPEG, 100, r8);     // Catch: Throwable -> L25 Exception -> L28
        long r3 = ContentUris.parseId(r18);     // Catch: Throwable -> L25 Exception -> L28
        m.l("ImgDownloader", "saveBitmapWithWaterMark parseUri id: " + r3, new Object[0]);     // Catch: Throwable -> L25 Exception -> L28
        OutputStream r16 = r8;
        q.b.d(r17, MediaStore.Images.Thumbnails.getThumbnail(r17, r3, 1, null), r3, 50.0f, 50.0f, 3, null);     // Catch: Throwable -> L21 Exception -> L23
        String r0 = l(Uri.parse(r18.toString()), r20);     // Catch: Throwable -> L21 Exception -> L23
        if (TextUtils.isEmpty(r0) == false) goto L15;
        m.d("ImgDownloader", "saveBitmapWithWaterMark filePath is null", new Object[0]);     // Catch: Throwable -> L21 Exception -> L23
        ToastUtils.q(r20, x0.k(R.string.tips_unknown_error), 0);     // Catch: Throwable -> L21 Exception -> L23
        if (r16 == null) goto L64;
        r16.close();     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        m.d("ImgDownloader", "saveBitmapWithWaterMark imageOut close error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L64:
        return;
    L15:
        m.l("ImgDownloader", "saveBitmapWithWaterMark filePath: " + r0, new Object[0]);     // Catch: Throwable -> L21 Exception -> L23
        r20.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(r0))));     // Catch: Throwable -> L21 Exception -> L23
        ToastUtils.q(r20, x0.k(R.string.toast_save_success), 0);     // Catch: Throwable -> L21 Exception -> L23
        if (r16 == null) goto L66;
        r16.close();     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        m.d("ImgDownloader", "saveBitmapWithWaterMark imageOut close error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L66:
        return;
    L23:
        e = e;
        r8 = r16;
    L53:
        m.d("ImgDownloader", "saveBitmapWithWaterMark imageOut error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L41
        r17.delete(r18, null, null);     // Catch: Throwable -> L41
        ToastUtils.q(r20, x0.k(R.string.tips_unknown_error), 0);     // Catch: Throwable -> L41
        if (r8 == null) goto L68;
        r8.close();     // Catch: Exception -> L38
        return;
    L38:
        e = move-exception;
        m.d("ImgDownloader", "saveBitmapWithWaterMark imageOut close error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L68:
        return;
    L41:
        th = move-exception;
        Throwable r1 = th;
        r14 = r8;
    L43:
        if (r14 == null) goto L71;
        r14.close();     // Catch: Exception -> L46
        throw r1;
    L46:
        e = move-exception;
        m.d("ImgDownloader", "saveBitmapWithWaterMark imageOut close error: " + Log.getStackTraceString(e), new Object[0]);
        throw r1;
    L71:
        throw r1;
    L21:
        th = th;
    L27:
        r1 = th;
        r14 = r16;
        goto L43
    L28:
        e = e;
    L25:
        th = th;
        r16 = r8;
        goto L27
    L32:
        e = e;
        r8 = null;
    L30:
        th = move-exception;
        r1 = th;
        goto L43
    }

    private static void k(@NonNull final Context r8, @NonNull String r9, @NonNull final Bitmap r10) {
        String r11 = "HAGO_" + Math.abs(r9.hashCode()) + ".jpg";
        String r0 = h();
        m.l("ImgDownloader", "saveBitmapWithWaterMark name: " + r11 + ", path: " + r0, new Object[0]);
        final ContentResolver r1 = r8.getContentResolver();
        ContentValues r5 = new ContentValues();     // Catch: Exception -> L8
        r5.put("title", r11);     // Catch: Exception -> L8
        r5.put("description", "");     // Catch: Exception -> L8
        r5.put("mime_type", q.b.a(r0 + "/" + r11));     // Catch: Exception -> L8
        r5.put("datetaken", Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L8
        final Uri r12 = r1.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, r5);     // Catch: Exception -> L8
        m.l("ImgDownloader", "saveBitmapWithWaterMark uri: " + r12.toString(), new Object[0]);     // Catch: Exception -> L6
    L13:
        if (r12 != null) goto L15;
    L19:
        ToastUtils.q(r8, x0.k(R.string.tips_unknown_error), 0);
        return;
    L15:
        if (TextUtils.isEmpty(r12.toString()) == true) goto L19;
        u.r(new c(r1, r12, r10, r8), 2000);
        return;
    L6:
        e = e;
    L10:
        m.d("ImgDownloader", "saveBitmapWithWaterMark cr error: " + Log.getStackTraceString(e), new Object[0]);
        if (r12 == null) goto L13;
        r1.delete(r12, null, null);
    L8:
        e = e;
        r12 = null;
        goto L10
    }

    @Nullable
    public static String l(@NonNull Uri r11, @NonNull Context r12) {
    L29:
        e = move-exception;
        m.d("ImgDownloader", "uriToFile error: " + Log.getStackTraceString(e), new Object[0]);
    L31:
        return null;
    L4:
        if ("file".equals(r11.getScheme()) == false) goto L19;
        String r13 = r11.getEncodedPath();     // Catch: Exception -> L29
        if (TextUtils.isEmpty(r13) == false) goto L9;
        m.d("ImgDownloader", "uriToFile error getEncodedPath null", new Object[0]);     // Catch: Exception -> L29
        return null;
    L9:
        String r14 = Uri.decode(r13);     // Catch: Exception -> L29
        if (TextUtils.isEmpty(r14) == false) goto L13;
        m.d("ImgDownloader", "uriToFile error decode null", new Object[0]);     // Catch: Exception -> L29
        return null;
    L13:
        m.l("ImgDownloader", "uriToFile file path: " + r14, new Object[0]);     // Catch: Exception -> L29
        if (new File(r14).exists() == false) goto L16;
        return r14;
    L16:
        m.d("ImgDownloader", "uriToFile file path not exist : " + r14, new Object[0]);     // Catch: Exception -> L29
        return null;
    L19:
        if (RemoteMessageConst.Notification.CONTENT.equals(r11.getScheme()) == false) goto L27;
        Cursor r15 = r12.getContentResolver().query(r11, new String[]{"_data"}, null, null, null);     // Catch: Exception -> L29
        if (r15.moveToFirst() == false) goto L26;
        String r16 = r15.getString(r15.getColumnIndexOrThrow("_data"));     // Catch: Exception -> L29
        m.l("ImgDownloader", "uriToFile cursor path: " + r16, new Object[0]);     // Catch: Exception -> L29
        r15.close();     // Catch: Exception -> L29
        if (new File(r16).exists() == false) goto L25;
        return r16;
    L25:
        m.d("ImgDownloader", "uriToFile cursor path not exist : " + r16, new Object[0]);     // Catch: Exception -> L29
    L26:
        return null;
    L27:
        m.d("ImgDownloader", "unknown Uri Scheme:" + r11.getScheme(), new Object[0]);     // Catch: Exception -> L29
        goto L31
    }
}
