package com.yy.hiyo.camera.audio.util;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    private static String a(Context r8, Uri r9, String r10, String[] r11) {
        Cursor r7 = null;
        Cursor r12 = r8.getContentResolver().query(r9, new String[]{"_data"}, r10, r11, null);     // Catch: Throwable -> L14 Exception -> L16
        if (r12 != null) goto L27;
    L12:
        if (r12 != null) goto L20;
    L21:
        return null;
    L20:
        r12.close();
        goto L21
    L27:
    L10:
        e = e;
    L18:
        e.printStackTrace();     // Catch: Throwable -> L22
        if (r12 == null) goto L21;
    L22:
        th = th;
        r7 = r12;
    L24:
        if (r7 == null) goto L26;
        r7.close();
    L26:
        throw th;
    L6:
        if (r12.moveToFirst() == false) goto L12;
        DatabaseUtils.dumpCursor(r12);     // Catch: Exception -> L10 Throwable -> L22
        String r13 = r12.getString(r12.getColumnIndexOrThrow("_data"));     // Catch: Exception -> L10 Throwable -> L22
        r12.close();
        return r13;
    L16:
        e = e;
        r12 = null;
    L14:
        th = th;
        goto L24
    }

    public static String b(Context r5, Uri r6) {
        Uri r1 = null;
        if (DocumentsContract.isDocumentUri(r5, r6) == false) goto L28;
        if (d(r6) == false) goto L11;
        String[] r7 = DocumentsContract.getDocumentId(r6).split(":");
        if ("primary".equalsIgnoreCase(r7[0]) == true) goto L9;
    L39:
        return null;
    L9:
        return Environment.getExternalStorageDirectory() + "/" + r7[1];
    L11:
        if (c(r6) == false) goto L15;
        return a(r5, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(r6)).longValue()), null, null);
    L15:
        if (f(r6) == false) goto L39;
        String[] r8 = DocumentsContract.getDocumentId(r6).split(":");
        String r0 = r8[0];
        if ("image".equals(r0) == false) goto L20;
        r1 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L26:
        return a(r5, r1, "_id=?", new String[]{r8[1]});
    L20:
        if ("video".equals(r0) == false) goto L23;
        r1 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L26
    L23:
        if ("audio".equals(r0) == false) goto L26;
        r1 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L26
    L28:
        if (RemoteMessageConst.Notification.CONTENT.equalsIgnoreCase(r6.getScheme()) == false) goto L36;
        if (e(r6) == false) goto L34;
        return r6.getLastPathSegment();
    L34:
        return a(r5, r6, null, null);
    L36:
        if ("file".equalsIgnoreCase(r6.getScheme()) == false) goto L39;
        return r6.getPath();
    }

    private static boolean c(Uri r1) {
        return "com.android.providers.downloads.documents".equals(r1.getAuthority());
    }

    private static boolean d(Uri r1) {
        return "com.android.externalstorage.documents".equals(r1.getAuthority());
    }

    private static boolean e(Uri r1) {
        return "com.google.android.apps.photos.content".equals(r1.getAuthority());
    }

    private static boolean f(Uri r1) {
        return "com.android.providers.media.documents".equals(r1.getAuthority());
    }
}
