package com.bytedance.sdk.openadsdk.multipro;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.webkit.internal.l;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.cR;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static final AtomicBoolean icD = null;
    private static boolean pvs = true;

    static {
        icD = new AtomicBoolean(false);
    }

    private static String icD() {
        Method r2 = Class.class.getDeclaredMethod("forName", new Class[]{String.class});     // Catch: Throwable -> L5
        Method r0 = Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class});     // Catch: Throwable -> L5
        r0.setAccessible(true);     // Catch: Throwable -> L5
        Class r3 = (Class) r2.invoke(null, new Object[]{"android.webkit.WebViewFactory"});     // Catch: Throwable -> L5
        return (String) ((Field) r0.invoke(r3, new Object[]{"sDataDirectorySuffix"})).get(r3);
    L5:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.RandomAccessFile] */
    private static void icD(Context r3) {
        String r0 = icD();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        String r1 = "webview";
    L6:
        ?? r2 = "webview_data.lock";
        File r4 = new File(r3.getDir(r1, 0).getPath(), "webview_data.lock");
        r4.getAbsolutePath();
        if (r4.exists() == true) goto L9;
        return;
    L9:
        FileChannel r5 = null;
        FileLock r6 = null;
        r5 = null;
        r5 = null;
        r2 = new RandomAccessFile(r4, "rw");     // Catch: Throwable -> L30 Exception -> L33
        FileChannel r7 = r2.getChannel();     // Catch: Exception -> L59 Throwable -> L46
        if (r7 != null) goto L77;
    L16:
        if (r6 == null) goto L18;
        r6.close();     // Catch: Throwable -> L14 Exception -> L29
    L19:
        if (r7 == null) goto L75;
        r7.close();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        th.getMessage();
    L75:
        r2.close();     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        th.getMessage();
        return;
    L18:
        pvs(r4);     // Catch: Throwable -> L14 Exception -> L29
        goto L19
    L77:
        r6 = r7.tryLock();     // Catch: Throwable -> L14 Exception -> L29
    L29:
        r5 = r7;
    L14:
        Throwable th = th;
        ?? r8 = r2;
    L48:
        if (r7 != null) goto L71;
    L53:
        if (r8 == 0) goto L80;
        r8.close();     // Catch: Throwable -> L56
        throw th;
    L56:
        th = move-exception;
        th.getMessage();
        throw th;
    L80:
        throw th;
    L71:
        r7.close();     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        th.getMessage();
    L34:
        pvs(r4);     // Catch: Throwable -> L46
        if (r5 != null) goto L63;
    L40:
        if (r2 == 0) goto L79;
        r2.close();     // Catch: Throwable -> L43
        return;
    L43:
        th = move-exception;
        th.getMessage();
        return;
    L79:
        return;
    L63:
        r5.close();     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        th.getMessage();
        goto L40
    L46:
        th = th;
        r7 = r5;
        ?? r9 = r2;
    L32:
        th = th;
        r8 = r9;
    L33:
        r2 = 0;
    L30:
        th = th;
        r9 = 0;
        r7 = null;
        goto L32
    L5:
        r1 = "webview_".concat(String.valueOf(r0));
        goto L6
    }

    public static void pvs() {
        pvs = false;
    }

    public static void pvs(Context r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (pvs == true) goto L8;
        return;
    L8:
        if (icD.compareAndSet(false, true) == true) goto L28;
        return;
    L28:
    L24:
        th = move-exception;
        Ju.icD(th.getMessage());
        return;
    L11:
        if (Build.VERSION.SDK_INT >= 28) goto L13;
        return;
    L13:
        if (cR.pvs(r3) == false) goto L16;
        icD(r3);     // Catch: Throwable -> L24
        return;
    L16:
        String r0 = cR.icD(r3);     // Catch: Throwable -> L24
    L22:
        pvs(r0);     // Catch: Throwable -> L24
        return;
    L18:
        if (TextUtils.isEmpty(r0) == false) goto L20;
        r0 = r3.getPackageName() + Process.myPid();     // Catch: IllegalStateException -> L22 Exception -> L27 Throwable -> L24
    L20:
        l.a(r0);     // Catch: IllegalStateException -> L22 Exception -> L27 Throwable -> L24
        return;
    }

    private static void pvs(File r1) {
        if (r1.exists() == false) goto L5;
        boolean r0 = r1.delete();
    L6:
        pvs(r1, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static void pvs(File r0, boolean r1) {
        if (r1 == true) goto L4;
        return;
    L4:
        if (r0.exists() == true) goto L13;
        r0.createNewFile();     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        Ju.pvs("TTAD.TTMultiInitHelper", e.getMessage());
        return;
    }

    private static void pvs(String r7) {
        Method r1 = Class.class.getDeclaredMethod("forName", new Class[]{String.class});     // Catch: Throwable -> L7
        Method r0 = Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class});     // Catch: Throwable -> L7
        r0.setAccessible(true);     // Catch: Throwable -> L7
        Class r2 = (Class) r1.invoke(null, new Object[]{"android.webkit.WebViewFactory"});     // Catch: Throwable -> L7
        Field r3 = (Field) r0.invoke(r2, new Object[]{"sDataDirectorySuffix"});     // Catch: Throwable -> L7
        r3.setAccessible(true);     // Catch: Throwable -> L7
        if (TextUtils.isEmpty((String) r3.get(r2)) == false) goto L10;
        r3.set(r2, r7);     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }
}
