package org.chromium.base;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ContentUriUtils {
    private static a a;
    private static final Object b = null;

    public interface a {
        Uri a(File r1);
    }

    static {
        b = new Object();
    }

    private ContentUriUtils() {
    }

    private static AssetFileDescriptor a(String r11) {
        ContentResolver r0 = c.d().getContentResolver();
        Uri r1 = Uri.parse(r11);
    L23:
        e = move-exception;
        h.g("ContentUriUtils", "Cannot open content uri: %s", new Object[]{r11, e});
    L25:
        return null;
    L4:
        if (e(r1) == false) goto L19;
        String[] r4 = r0.getStreamTypes(r1, "*/*");     // Catch: Exception -> L23
        if (r4 == null) goto L25;
        if (r4.length <= 0) goto L25;
        AssetFileDescriptor r2 = r0.openTypedAssetFileDescriptor(r1, r4[0], null);     // Catch: Exception -> L23
        if (r2 != null) goto L13;
    L18:
        return r2;
    L13:
        if (r2.getStartOffset() == 0) goto L18;
        r2.close();     // Catch: IOException -> L26 Exception -> L23
    L17:
        throw new SecurityException("Cannot open files with non-zero offset type.");     // Catch: Exception -> L23
    L19:
        ParcelFileDescriptor r6 = r0.openFileDescriptor(r1, "r");     // Catch: Exception -> L23
        if (r6 == null) goto L25;
        return new AssetFileDescriptor(r6, 0, -1);
    }

    public static Uri b(File r2) {
        Object r0 = b;
        monitor-enter(r0);
        a r1 = a;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        Uri r3 = r1.a(r2);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r3;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public static String c(Uri r7, Context r8, String r9) {
        if (r7 != null) goto L5;
        return "";
    L5:
        ContentResolver r10 = r8.getContentResolver();
        Cursor r1 = r10.query(r7, null, null, null, null);     // Catch: NullPointerException -> L35
        if (r1 != null) goto L36;
    L32:
        if (r1 == null) goto L34;
        r1.close();     // Catch: NullPointerException -> L35
        goto L34
    L36:
    L26:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L29
    L31:
        throw th;     // Catch: NullPointerException -> L35
    L29:
        th = move-exception;
        th.addSuppressed(th);     // Catch: NullPointerException -> L35
        goto L31
    L9:
        if (r1.getCount() < 1) goto L32;
        r1.moveToFirst();     // Catch: Throwable -> L26
        int r11 = r1.getColumnIndex(r9);     // Catch: Throwable -> L26
        if (r11 != (-1)) goto L15;
        r1.close();     // Catch: NullPointerException -> L35
        return "";
    L15:
        String r12 = r1.getString(r11);     // Catch: Throwable -> L26
        if (d(r1) == false) goto L24;
        String[] r13 = r10.getStreamTypes(r7, "*/*");     // Catch: Throwable -> L26
        if (r13 == null) goto L24;
        if (r13.length <= 0) goto L24;
        String r14 = MimeTypeMap.getSingleton().getExtensionFromMimeType(r13[0]);     // Catch: Throwable -> L26
        if (r14 == null) goto L24;
        r12 = r12 + "." + r14;     // Catch: Throwable -> L26
    L24:
        r1.close();     // Catch: NullPointerException -> L35
        return r12;
    L34:
        return "";
    }

    @CalledByNative
    public static boolean contentUriExists(String r1) {
        AssetFileDescriptor r2 = a(r1);     // Catch: Throwable -> L9
        if (r2 == null) goto L5;
        boolean r0 = true;
    L6:
        if (r2 != null) goto L12;
    L8:
        return r0;
    L12:
        r2.close();     // Catch: IOException -> L11
        goto L8
    L5:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    private static boolean d(Cursor r6) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return false;
    L5:
        int r0 = r6.getColumnIndex("flags");
        if (r0 > (-1)) goto L8;
        return false;
    L8:
        if ((r6.getLong(r0) & 512) == 0) goto L12;
        return true;
    L12:
        return false;
    }

    @CalledByNative
    public static boolean delete(String r2) {
        Uri r3 = Uri.parse(r2);
        if (c.d().getContentResolver().delete(r3, null, null) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean e(Uri r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (DocumentsContract.isDocumentUri(c.d(), r8) == true) goto L30;
        return false;
    L30:
        Cursor r9 = c.d().getContentResolver().query(r8, null, null, null, null);     // Catch: NullPointerException -> L25
        if (r9 != null) goto L26;
    L22:
        if (r9 == null) goto L24;
        r9.close();     // Catch: NullPointerException -> L25
        goto L24
    L26:
    L16:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L19
    L21:
        throw th;     // Catch: NullPointerException -> L25
    L19:
        th = move-exception;
        th.addSuppressed(th);     // Catch: NullPointerException -> L25
        goto L21
    L12:
        if (r9.getCount() < 1) goto L22;
        r9.moveToFirst();     // Catch: Throwable -> L16
        boolean r1 = d(r9);     // Catch: Throwable -> L16
        r9.close();     // Catch: NullPointerException -> L25
        return r1;
    L24:
        return false;
    }

    @CalledByNative
    public static String getContentUriFromFilePath(String r3) {
        Uri r0 = b(new File(r3));     // Catch: IllegalArgumentException -> L6
        if (r0 == null) goto L12;
        return r0.toString();
    L12:
        return null;
    L6:
        e = move-exception;
        h.a("ContentUriUtils", "Cannot retrieve content uri from file: %s", new Object[]{r3, e});
        return null;
    }

    @CalledByNative
    public static String getMimeType(String r2) {
        ContentResolver r0 = c.d().getContentResolver();
        Uri r3 = Uri.parse(r2);
        if (e(r3) == false) goto L12;
        String[] r4 = r0.getStreamTypes(r3, "*/*");
        if (r4 != null) goto L7;
    L9:
        return null;
    L7:
        if (r4.length <= 0) goto L9;
        return r4[0];
    L12:
        return r0.getType(r3);
    }

    @Nullable
    @CalledByNative
    public static String maybeGetDisplayName(String r4) {
        String r0 = c(Uri.parse(r4), c.d(), "_display_name");     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return null;
    L7:
        return r0;
    L8:
        e = move-exception;
        h.g("ContentUriUtils", "Cannot open content uri: %s", new Object[]{r4, e});
        return null;
    }

    @CalledByNative
    public static int openContentUriForRead(String r0) {
        AssetFileDescriptor r1 = a(r0);
        if (r1 != null) goto L5;
        return -1;
    L5:
        return r1.getParcelFileDescriptor().detachFd();
    }
}
