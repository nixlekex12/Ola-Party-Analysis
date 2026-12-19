package org.cocos2dx.lib.common;

import android.content.Context;
import android.content.res.Resources;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Utils {
    private static int mNavHeight = -1;
    private static int sMaxFDCount = -1;
    private static int sPid = -1;

    static {
    }

    public Utils() {
    }

    public static String formatEglError(String r1, int r2) {
        return r1 + " failed: " + getErrorString(r2);
    }

    public static Pair<ParcelFileDescriptor, MemoryFile> generateFd(String r2, byte[] r3) throws IOException {
        MemoryFile r0 = new MemoryFile(r2, r3.length);
        r0.allowPurging(false);
        r0.writeBytes(r3, 0, 0, r3.length);
        FileDescriptor r4 = getFileDescriptor(r0);
        if (r4 == null) goto L7;
        return new Pair(ParcelFileDescriptor.dup(r4), r0);
    L7:
        throw new IOException("FD IS NULL");
    }

    public static String getErrorString(int r0) {
        switch(r0) {
            case 12288: goto L33;
            case 12289: goto L31;
            case 12290: goto L29;
            case 12291: goto L27;
            case 12292: goto L25;
            case 12293: goto L23;
            case 12294: goto L21;
            case 12295: goto L19;
            case 12296: goto L17;
            case 12297: goto L15;
            case 12298: goto L13;
            case 12299: goto L11;
            case 12300: goto L9;
            case 12301: goto L7;
            case 12302: goto L5;
            default: goto L4;
        };
    L5:
        return "EGL_CONTEXT_LOST";
    L7:
        return "EGL_BAD_SURFACE";
    L9:
        return "EGL_BAD_PARAMETER";
    L11:
        return "EGL_BAD_NATIVE_WINDOW";
    L13:
        return "EGL_BAD_NATIVE_PIXMAP";
    L15:
        return "EGL_BAD_MATCH";
    L17:
        return "EGL_BAD_DISPLAY";
    L19:
        return "EGL_BAD_CURRENT_SURFACE";
    L21:
        return "EGL_BAD_CONTEXT";
    L23:
        return "EGL_BAD_CONFIG";
    L25:
        return "EGL_BAD_ATTRIBUTE";
    L27:
        return "EGL_BAD_ALLOC";
    L29:
        return "EGL_BAD_ACCESS";
    L31:
        return "EGL_NOT_INITIALIZED";
    L33:
        return "EGL_SUCCESS";
    L4:
        return getHex(r0);
    }

    private static FileDescriptor getFileDescriptor(MemoryFile r3) {
        return (FileDescriptor) ReflectUtils.invoke("android.os.MemoryFile", r3, "getFileDescriptor", new Object[0]);
    }

    private static String getHex(int r2) {
        return "0x" + Integer.toHexString(r2);
    }

    private static int getInternalDimensionSize(Context r4, String r5) {
        int r1 = Resources.getSystem().getIdentifier(r5, "dimen", "android");     // Catch: Resources.NotFoundException -> L18
        if (r1 <= 0) goto L17;
        int r2 = r4.getResources().getDimensionPixelSize(r1);     // Catch: Resources.NotFoundException -> L18
        int r3 = Resources.getSystem().getDimensionPixelSize(r1);     // Catch: Resources.NotFoundException -> L18
        if (r3 >= r2) goto L8;
    L10:
        float r0 = (r2 * Resources.getSystem().getDisplayMetrics().density) / r4.getResources().getDisplayMetrics().density;
        if (r0 < 0.0f) goto L14;
        float r6 = r0 + 0.5f;
    L16:
        return (int) r6;
    L14:
        r6 = r0 - 0.5f;
        goto L16
    L8:
        if (r5.equals("status_bar_height") == false) goto L10;
        return r3;
    L17:
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    public static int getMaxFDCount() {
        if (sMaxFDCount != (-1)) goto L34;
        File r2 = new File("/proc/" + getPid() + "/limits");
        if (r2.exists() == false) goto L34;
        if (r2.isFile() == false) goto L34;
        if (r2.canRead() == false) goto L34;
        ?? r3 = 0;
        ?? r4 = 0;
        BufferedReader r5 = null;
        BufferedReader r6 = new BufferedReader(new InputStreamReader(new FileInputStream(r2)));     // Catch: Exception -> L27 Throwable -> L30
    L39:
        String r7 = r6.readLine();     // Catch: Throwable -> L23 Exception -> L25
        if (r7 == null) goto L21;
        r4 = r7.startsWith("Max open files");     // Catch: Throwable -> L23 Exception -> L25
        if (r4 == 0) goto L21;
        String[] r0 = r7.substring(14).trim().replaceAll("\\s{1,}", " ").split(" ");     // Catch: Throwable -> L23 Exception -> L25
        r4 = r0.length;     // Catch: Throwable -> L23 Exception -> L25
        if (r4 != 3) goto L19;
        sMaxFDCount = Integer.parseInt(r0[0]);     // Catch: Throwable -> L23 Exception -> L25
    L22:
        safeClose(r6);
        r3 = r4;
    L35:
        goto L34
    L19:
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L23 Exception -> L25
        r4 = "getMaxFDCount, wrong value: ";
        r1.append("getMaxFDCount, wrong value: ");     // Catch: Throwable -> L23 Exception -> L25
        r1.append(r7);     // Catch: Throwable -> L23 Exception -> L25
        Log.e("Utils", r1.toString());     // Catch: Throwable -> L23 Exception -> L25
    L21:
        if (r7 != null) goto L39;
    L25:
        e = e;
        r5 = r6;
    L28:
        Log.e("Utils", "getMaxFDCount failed", e);     // Catch: Throwable -> L30
        safeClose(r5);
        r3 = r5;
    L23:
        th = th;
        r3 = r6;
    L31:
        safeClose(r3);
        throw th;
    L30:
        th = th;
    L27:
        e = e;
    L34:
        return sMaxFDCount;
    }

    public static int getNavHeight(Context r1) {
        int r0 = mNavHeight;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        if (r1 == null) goto L8;
        mNavHeight = getInternalDimensionSize(r1, "status_bar_height");
    L8:
        return mNavHeight;
    }

    public static int getPid() {
        if (sPid != (-1)) goto L6;
        sPid = Process.myPid();
    L6:
        return sPid;
    }

    public static int getUsedFDCount() {
        File r0 = new File("/proc/" + getPid() + "/fd");
        if (r0.exists() == true) goto L5;
    L11:
        return 0;
    L5:
        if (r0.canRead() == false) goto L11;
        if (r0.isDirectory() == false) goto L11;
        File[] r1 = r0.listFiles();
        if (r1 == null) goto L11;
        return r1.length;
    }

    public static int getUsedThreadCount() {
        File r0 = new File("/proc/" + getPid() + "/status");
        int r2 = -1;
        if (r0.exists() == true) goto L5;
    L28:
        return r2;
    L5:
        if (r0.isFile() == false) goto L28;
        if (r0.canRead() == false) goto L28;
        BufferedReader r1 = null;
        BufferedReader r3 = new BufferedReader(new InputStreamReader(new FileInputStream(r0)));     // Catch: Exception -> L22 Throwable -> L25
    L32:
        String r4 = r3.readLine();     // Catch: Throwable -> L18 Exception -> L20
        if (r4 == null) goto L16;
        if (r4.startsWith("Threads:") == false) goto L16;
        r2 = Integer.parseInt(r4.substring(8).trim());     // Catch: Throwable -> L18 Exception -> L20
    L17:
        safeClose(r3);
        goto L28
    L16:
        if (r4 != null) goto L32;
    L20:
        e = e;
        r1 = r3;
    L23:
        Log.e("Utils", "getUsedThreadCount failed", e);     // Catch: Throwable -> L25
        safeClose(r1);
    L18:
        th = th;
        r1 = r3;
    L26:
        safeClose(r1);
        throw th;
    L22:
        e = e;
    L25:
        th = th;
        goto L26
    }

    public static void hideSoftInput(View r2) {
        ((InputMethodManager) r2.getContext().getSystemService("input_method")).hideSoftInputFromWindow(r2.getWindowToken(), 0);
    }

    public static boolean isSoftInputActive(Context r1) {
        return ((InputMethodManager) r1.getSystemService("input_method")).isActive();
    }

    public static void logEglErrorAsWarning(String r0, String r1, int r2) {
        Log.w(r0, formatEglError(r1, r2));
    }

    public static void safeClose(Closeable r2) {
        r2.close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("Utils", "safeClose failed", e);
    }

    public static void showSoftInput(View r2) {
        ((InputMethodManager) r2.getContext().getSystemService("input_method")).showSoftInput(r2, 0);
    }

    public static void throwEglException(String r2, int r3) {
        String r4 = formatEglError(r2, r3);
        Log.e("EglException", "throwEglException tid=" + Thread.currentThread().getId() + " " + r4);
        throw new RuntimeException(r4);
    }
}
