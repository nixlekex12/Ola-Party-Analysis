package com.apm.insight.h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import androidx.annotation.Nullable;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static List<String> a;

    static {
        a = new ArrayList();
    }

    public c() {
    }

    @Nullable
    public static String a(Context r6, String r7, File r8) {
        ApplicationInfo r9 = r6.getApplicationInfo();
        String r0 = a(r9.sourceDir, r7, r8);
        if (r0 != null) goto L5;
        return null;
    L5:
        String[] r10 = r9.splitSourceDirs;
        int r2 = r10.length;
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L31;
        r0 = a(r10[r4], r7, r8);
        if (r0 == null) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return null;
    L31:
        ClassLoader r11 = c.class.getClassLoader();     // Catch: Throwable -> L28
    L13:
        if ((r11 instanceof BaseDexClassLoader) == true) goto L18;
        if (r11.getParent() == null) goto L18;
        r11 = r11.getParent();     // Catch: Throwable -> L28
    L18:
        if ((r11 instanceof BaseDexClassLoader) == false) goto L38;
        Field r1 = BaseDexClassLoader.class.getDeclaredField("pathList");     // Catch: Throwable -> L28
        r1.setAccessible(true);     // Catch: Throwable -> L28
        Object r12 = r1.get(r11);     // Catch: Throwable -> L28
        Field r5 = r12.getClass().getDeclaredField("nativeLibraryDirectories");     // Catch: Throwable -> L28
        r5.setAccessible(true);     // Catch: Throwable -> L28
        String[] r13 = (String[]) r5.get(r12);     // Catch: Throwable -> L28
        int r14 = r13.length;     // Catch: Throwable -> L28
    L20:
        if (r3 >= r14) goto L26;
        File r15 = new File(r13[r3], System.mapLibraryName(r7));     // Catch: Throwable -> L28
        if (r15.exists() == true) goto L23;
        r3 = r3 + 1;     // Catch: Throwable -> L28
        goto L20
    L23:
        i.a(r15, r8);     // Catch: Throwable -> L28
        k.a(r8.getAbsolutePath(), 493);     // Catch: Throwable -> L28
        return null;
    L26:
        return "not_found";
    L38:
        return r0;
    L28:
        th = move-exception;
        return th.getMessage();
    }

    public static String a(String r8, String r9, File r10) {
        FileOutputStream r2 = null;
        ZipFile r3 = new ZipFile(new File(r8), 1);     // Catch: Throwable -> L33
        StringBuilder r11 = new StringBuilder();     // Catch: Throwable -> L31
        r11.append("lib/");     // Catch: Throwable -> L31
        String r4 = Build.CPU_ABI;     // Catch: Throwable -> L31
        r11.append(r4);     // Catch: Throwable -> L31
        r11.append("/");     // Catch: Throwable -> L31
        r11.append(System.mapLibraryName(r9));     // Catch: Throwable -> L31
        ZipEntry r12 = r3.getEntry(r11.toString());     // Catch: Throwable -> L31
        if (r12 != null) goto L17;
        int r13 = r4.indexOf(45);     // Catch: Throwable -> L31
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L31
        r6.append("lib/");     // Catch: Throwable -> L31
        if (r13 > 0) goto L10;
        r13 = r4.length();     // Catch: Throwable -> L31
    L10:
        r6.append(r4.substring(0, r13));     // Catch: Throwable -> L31
        r6.append("/");     // Catch: Throwable -> L31
        r6.append(System.mapLibraryName(r9));     // Catch: Throwable -> L31
        String r14 = r6.toString();     // Catch: Throwable -> L31
        ZipEntry r15 = r3.getEntry(r14);     // Catch: Throwable -> L31
        if (r15 != null) goto L16;
        String r16 = "Library entry not found:" + r14;     // Catch: Throwable -> L31
        k.a(null);
        k.a(null);
    L14:
        k.a(r3);
        return r16;
    L16:
        r12 = r15;
    L17:
        r10.createNewFile();     // Catch: Throwable -> L31
        InputStream r17 = r3.getInputStream(r12);     // Catch: Throwable -> L31
        FileOutputStream r18 = new FileOutputStream(r10);     // Catch: Throwable -> L29
        byte[] r0 = new byte[4096];     // Catch: Throwable -> L27
    L21:
        int r1 = r17.read(r0);     // Catch: Throwable -> L27
        if (r1 <= 0) goto L24;
        r18.write(r0, 0, r1);     // Catch: Throwable -> L27
        goto L21
    L24:
        k.a(r10.getAbsolutePath(), 493);     // Catch: Throwable -> L27
        k.a(r18);
        k.a(r17);
        k.a(r3);
        return null;
    L27:
        th = move-exception;
        r2 = r18;
        InputStream r19 = r17;
        th = th;
    L43:
        r16 = th.getMessage();     // Catch: Throwable -> L37
        k.a(r2);
        k.a(r19);
    L37:
        th = move-exception;
        k.a(r2);
        k.a(r19);
        k.a(r3);
        throw th;
    L29:
        th = move-exception;
        r19 = r17;
        th = th;
    L31:
        th = th;
        r19 = null;
    L33:
        th = th;
        r19 = null;
        r3 = null;
        goto L43
    }
}
