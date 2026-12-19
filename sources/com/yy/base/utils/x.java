package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
class x {
    private static File a() {
        return new File(com.yy.base.utils.filestorage.b.l().u(), "tempFile.jpg");
    }

    private static File b(InputStream r5) throws IOException {
        if (r5 == null) goto L12;
        byte[] r0 = new byte[Segment.SIZE];
        File r1 = a();
        FileOutputStream r2 = new FileOutputStream(r1);
    L4:
        int r3 = r5.read(r0);
        if (r3 == (-1)) goto L7;
        r2.write(r0, 0, r3);
        goto L4
    L7:
        r2.flush();
        r2.close();     // Catch: IOException -> L10
        return r1;
    L10:
        e = move-exception;
        e.printStackTrace();
        return r1;
    L12:
        return null;
    }

    private static String c(Context r7, Uri r8, String r9, String[] r10) {
        String r0 = r8.getPath();
        ContentResolver r1 = r7.getContentResolver();
        String[] r11 = {"_data"};
        Cursor r12 = r1.query(r8, r11, r9, r10, null);
        if (r12 == null) goto L20;
        if (r12.moveToFirst() == false) goto L20;
        int r13 = r12.getColumnIndexOrThrow(r11[0]);     // Catch: Throwable -> L12 IllegalArgumentException -> L14
        if (r13 == (-1)) goto L11;
        r0 = r12.getString(r13);     // Catch: Throwable -> L12 IllegalArgumentException -> L14
        goto L11
    L11:
        r12.close();
    L14:
        e = move-exception;
        com.yy.base.a.d("ImageUriComp", e);     // Catch: Throwable -> L12
        r12.close();
        r0 = null;
    L12:
        th = move-exception;
        r12.close();
        throw th;
    L20:
        if (TextUtils.isEmpty(r0) == false) goto L22;
    L23:
        String r14 = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (r0.startsWith(r14) == true) goto L30;
        int r15 = r0.indexOf(File.separator, 1);
        if (r15 != (-1)) goto L34;
        return null;
    L34:
        return r14 + r0.substring(r15);
    L30:
        return r0;
    L22:
        if (new File(r0).exists() == true) goto L30;
        goto L23
    }

    private static String d(Context r2, Uri r3) {
        String r1 = null;
        r1 = null;
        r1 = null;
        InputStream r4 = null;
        r1 = null;
        if (r3.getAuthority() != null) goto L30;
    L22:
        return r1;
    L30:
        InputStream r5 = r2.getContentResolver().openInputStream(r3);     // Catch: Throwable -> L12 IOException -> L18 FileNotFoundException -> L20
    L32:
        r1 = b(r5).getPath();     // Catch: Throwable -> L10 IOException -> L23 FileNotFoundException -> L24
        r5.close();     // Catch: IOException -> L8
    L27:
        goto L22
    L10:
        th = th;
        r4 = r5;
    L25:
        r4.close();     // Catch: IOException -> L15
    L17:
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();
    L21:
        r5.close();     // Catch: IOException -> L8
    L19:
        r5.close();     // Catch: IOException -> L8
    L20:
        r5 = null;
    L18:
        r5 = null;
    L12:
        th = th;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L22
    }

    @SuppressLint({"NewApi"})
    public static String e(Context r8, Uri r9) {
        Uri r1 = null;
        if (DocumentsContract.isDocumentUri(r8, r9) == false) goto L28;
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isDocumentUri", new Object[0]);
        if (h(r9) == false) goto L11;
        String[] r10 = DocumentsContract.getDocumentId(r9).split(":");
        if ("primary".equalsIgnoreCase(r10[0]) == false) goto L56;
        String r11 = Environment.getExternalStorageDirectory() + "/" + r10[1];
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isDocumentUri  type = primary path = " + r11, new Object[0]);
        return r11;
    L56:
        com.yy.base.a.l("ImageUriComp", "isKitKat = true以上方法都不是 path null", new Object[0]);
        return null;
    L11:
        if (g(r9) == false) goto L15;
        String r12 = c(r8, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(r9)).longValue()), null, null);
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isDownloadsDocument  path = " + r12, new Object[0]);
        return r12;
    L15:
        if (l(r9) == false) goto L56;
        String[] r13 = DocumentsContract.getDocumentId(r9).split(":");
        String r0 = r13[0];
        if ("image".equals(r0) == false) goto L20;
        r1 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L25:
        String r14 = c(r8, r1, "_id=?", new String[]{r13[1]});
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isMediaDocument  path = " + r14, new Object[0]);
        return r14;
    L20:
        if ("video".equals(r0) == false) goto L23;
        r1 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L25
    L23:
        if ("audio".equals(r0) == false) goto L25;
        r1 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L25
    L28:
        if (RemoteMessageConst.Notification.CONTENT.equalsIgnoreCase(r9.getScheme()) == false) goto L53;
        if (i(r9) == false) goto L34;
        String r15 = r9.getLastPathSegment();
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isGooglePhotosUri  path = " + r15, new Object[0]);
        return r15;
    L34:
        if (j(r9) == false) goto L38;
        String r16 = d(r8, r9);
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  isGooglePlayPhotosUri  uri = " + r9 + "  path = " + r16, new Object[0]);
        return r16;
    L38:
        if (k(r9) == true) goto L40;
        String r17 = f(r8, r9);     // Catch: Exception -> L49
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  android4.4以下获取图片path方法  path = " + r17, new Object[0]);     // Catch: Exception -> L49
        return r17;
    L49:
        e = move-exception;
        String r18 = r9.getPath();
        com.yy.base.a.c("ImageUriComp", e.getMessage(), new Object[0]);
        return r18;
    L40:
        if (p1.E(r9.getPath()) == false) goto L42;
        String r19 = r9.getPath();
    L44:
        if (r19.startsWith("/root") == false) goto L56;
        return r19.replace("/root", "");
    L42:
        r19 = r9.toString();
        goto L44
    L53:
        if ("file".equalsIgnoreCase(r9.getScheme()) == false) goto L56;
        String r20 = r9.getPath();
        com.yy.base.a.l("ImageUriComp", "isKitKat = true  uri.getScheme() = " + r9.getScheme() + "  path = " + r20, new Object[0]);
        return r20;
    }

    private static String f(Context r1, Uri r2) {
        return c(r1, r2, null, null);
    }

    private static boolean g(Uri r1) {
        return "com.android.providers.downloads.documents".equals(r1.getAuthority());
    }

    private static boolean h(Uri r1) {
        return "com.android.externalstorage.documents".equals(r1.getAuthority());
    }

    private static boolean i(Uri r1) {
        return "com.google.android.apps.photos.content".equals(r1.getAuthority());
    }

    private static boolean j(Uri r1) {
        return "com.google.android.apps.photos.contentprovider".equals(r1.getAuthority());
    }

    private static boolean k(Uri r1) {
        return "com.huawei.hidisk.fileprovider".equals(r1.getAuthority());
    }

    private static boolean l(Uri r1) {
        return "com.android.providers.media.documents".equals(r1.getAuthority());
    }
}
