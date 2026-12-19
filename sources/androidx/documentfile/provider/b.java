package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class b {
    private static void a(@Nullable AutoCloseable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        goto L12
    L11:
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static boolean b(Context r7, Uri r8) {
        ContentResolver r0 = r7.getContentResolver();
        boolean r9 = false;
        Cursor r6 = null;
        r6 = r0.query(r8, new String[]{"document_id"}, null, null, null);     // Catch: Throwable -> L8 Exception -> L10
        if (r6.getCount() <= 0) goto L6;
        r9 = true;
    L6:
        a(r6);
        return r9;
    L10:
        e = move-exception;
        Log.w("DocumentFile", "Failed query: " + e);     // Catch: Throwable -> L8
        a(r6);
        return false;
    L8:
        th = move-exception;
        a(r6);
        throw th;
    }

    @Nullable
    public static String c(Context r2, Uri r3) {
        return g(r2, r3, "_display_name", null);
    }

    @Nullable
    private static String d(Context r2, Uri r3) {
        return g(r2, r3, "mime_type", null);
    }

    public static boolean e(Context r0, Uri r1) {
        return "vnd.android.document/directory".equals(d(r0, r1));
    }

    public static boolean f(Context r0, Uri r1) {
        String r2 = d(r0, r1);
        if ("vnd.android.document/directory".equals(r2) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L11;
        return true;
    L11:
        return false;
    }

    @Nullable
    private static String g(Context r7, Uri r8, String r9, @Nullable String r10) {
        Cursor r6 = null;
        r6 = r7.getContentResolver().query(r8, new String[]{r9}, null, null, null);     // Catch: Throwable -> L12 Exception -> L14
        if (r6.moveToFirst() == true) goto L6;
    L10:
        a(r6);
        return r10;
    L6:
        if (r6.isNull(0) == true) goto L10;
        String r11 = r6.getString(0);     // Catch: Throwable -> L12 Exception -> L14
        a(r6);
        return r11;
    L14:
        e = move-exception;
        Log.w("DocumentFile", "Failed query: " + e);     // Catch: Throwable -> L12
        a(r6);
        return r10;
    L12:
        th = move-exception;
        a(r6);
        throw th;
    }
}
