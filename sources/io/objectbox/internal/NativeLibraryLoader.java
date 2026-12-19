package io.objectbox.internal;

import io.objectbox.BoxStore;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class NativeLibraryLoader {
    static {
        System.out.println("hago replace static init");
    }

    public NativeLibraryLoader() {
    }

    private static void checkUnpackLib(String r8) {
        String r0 = "/native/" + r8;
        URL r1 = NativeLibraryLoader.class.getResource(r0);
        if (r1 != null) goto L5;
        System.err.println("Not available in classpath: " + r0);
        return;
    L5:
        File r2 = new File(r8);
        URLConnection r9 = r1.openConnection();     // Catch: IOException -> L26
        int r3 = r9.getContentLength();     // Catch: IOException -> L26
        long r4 = r9.getLastModified();     // Catch: IOException -> L26
        if (r2.exists() == true) goto L9;
    L12:
        BufferedInputStream r5 = new BufferedInputStream(r9.getInputStream());     // Catch: IOException -> L26
        BufferedOutputStream r10 = new BufferedOutputStream(new FileOutputStream(r2));     // Catch: Throwable -> L23
        org.greenrobot.essentials.io.a.a(r5, r10);     // Catch: Throwable -> L20
        org.greenrobot.essentials.io.a.b(r10);     // Catch: Throwable -> L23
        org.greenrobot.essentials.io.a.b(r5);     // Catch: IOException -> L26
        if (r4 <= 0) goto L35;
        r2.setLastModified(r4);     // Catch: IOException -> L26
        return;
    L35:
        return;
    L20:
        th = move-exception;
        org.greenrobot.essentials.io.a.b(r10);     // Catch: Throwable -> L23
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        org.greenrobot.essentials.io.a.b(r5);     // Catch: IOException -> L26
        throw th;     // Catch: IOException -> L26
    L9:
        if (r2.length() != r3) goto L12;
        if (r2.lastModified() != r4) goto L12;
        return;
    L26:
        e = move-exception;
        e.printStackTrace();
    }

    public static void ensureLoaded() {
    }

    private static String getCpuArch() {
        String r0 = System.getProperty("os.arch");
        String r1 = "arm64";
        String r6 = "x64";
        if (r0 == null) goto L44;
        r0 = r0.toLowerCase();
        if (r0.equalsIgnoreCase("amd64") == false) goto L7;
    L43:
        r1 = "x64";
    L45:
        if (r1 != null) goto L55;
        String r2 = System.getProperty("sun.arch.data.model");
        if ("64".equals(r2) == false) goto L50;
    L53:
        System.err.printf("[ObjectBox] os.arch unknown (will use %s), please report this to us: os.arch=%s, model=%s, machine=%s%n", new Object[]{r6, r0, r2, getCpuArchOSOrNull()});
        return r6;
    L50:
        if ("32".equals(r2) == false) goto L52;
        r6 = "x86";
        goto L53
    L52:
        r6 = "unknown";
        goto L53
    L55:
        return r1;
    L7:
        if (r0.equalsIgnoreCase("x86_64") == true) goto L43;
        if (r0.equalsIgnoreCase("x86") == false) goto L13;
        r1 = "x86";
        goto L45
    L13:
        if ("aarch64".equals(r0) == true) goto L45;
        if (r0.startsWith("armv8") == true) goto L45;
        if (r0.startsWith("arm64") == true) goto L45;
        if (r0.startsWith("arm") == false) goto L44;
        if (r0.startsWith("armv7") == false) goto L24;
    L40:
        r1 = "armv7";
    L41:
        if (r1 != null) goto L45;
        System.err.printf("[ObjectBox] 32-bit ARM os.arch unknown (will use %s), please report this to us: os.arch=%s, machine=%s%n", new Object[]{"armv6", r0, getCpuArchOSOrNull()});
        r1 = "armv6";
        goto L45
    L24:
        if (r0.startsWith("armeabi-v7") == true) goto L40;
        if (r0.startsWith("armv6") == false) goto L30;
    L28:
        r1 = "armv6";
        goto L41
    L30:
        if ("arm".equals(r0) == false) goto L39;
        String r3 = getCpuArchOSOrNull();
        if (r3 == null) goto L39;
        String r4 = r3.toLowerCase();
        if (r4.startsWith("armv7") == true) goto L40;
        if (r4.startsWith("armv6") == true) goto L28;
    L39:
        r1 = null;
    L44:
        r1 = null;
        goto L45
    }

    @Nullable
    private static String getCpuArchOSOrNull() {
        String r0 = null;
        BufferedReader r2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("uname -m").getInputStream()));     // Catch: Exception -> L5
        r0 = r2.readLine();     // Catch: Exception -> L5
        r2.close();     // Catch: Exception -> L5
        return r0;
    L8:
        return r0;
    }

    @Nonnull
    private static String getSupportedABIsAndroid() {
        String[] r0 = null;
        r0 = (String[]) Class.forName("android.os.Build").getField("SUPPORTED_ABIS").get(null);     // Catch: Throwable -> L5
    L6:
        if (r0 != null) goto L8;
        return "";
    L8:
        return Arrays.toString(r0);
    }

    private static boolean loadLibraryAndroid() {
        if (BoxStore.v() != null) goto L12;
        return false;
    L12:
        Class<?> r1 = Class.forName("android.content.Context");     // Catch: Throwable -> L11
        if (BoxStore.O() != null) goto L9;
        com.getkeepsafe.relinker.b.class.getMethod("loadLibrary", new Class[]{r1, String.class, String.class}).invoke(null, new Object[]{BoxStore.v(), "objectbox-jni", "3.6.0"});     // Catch: Throwable -> L11 Throwable -> L11 Throwable -> L11 Throwable -> L11
    L10:
        return true;
    L9:
        BoxStore.O().getClass().getMethod("loadLibrary", new Class[]{r1, String.class, String.class}).invoke(BoxStore.O(), new Object[]{BoxStore.v(), "objectbox-jni", "3.6.0"});     // Catch: Throwable -> L11 Throwable -> L11 Throwable -> L11 Throwable -> L11
    L11:
        return false;
    }
}
