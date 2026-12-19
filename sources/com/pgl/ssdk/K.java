package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class K {
    private static List<String> a;

    public static class a {
        public int a;
        public String b;

        public a(int r4, String... r5) {
            this.a = r4;
            JSONArray r6 = new JSONArray();
            int r0 = r5.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            r6.put(r5[r1]);
            r1 = r1 + 1;
            goto L3
        L5:
            this.b = r6.toString();
        }
    }

    static {
        a = new ArrayList();
    }

    public static synchronized a a(Context r16, String r17) {
        monitor-enter(K.class);
    L80:
        th = move-exception;
        throw th;
    L6:
        if (a.contains(r17) == false) goto L95;
        monitor-exit(K.class);
        return null;
    L95:
        System.loadLibrary(r17);     // Catch: Throwable -> L12 UnsatisfiedLinkError -> L16
        a.add(r17);     // Catch: Throwable -> L12 UnsatisfiedLinkError -> L16
    L71:
        monitor-exit(K.class);
        return null;
    L16:
        e = move-exception;
        String r0 = System.mapLibraryName(r17);     // Catch: Throwable -> L80
        if (r16 != null) goto L21;
    L25:
        File r8 = null;
    L26:
        if (r8 == null) goto L28;
        File r9 = new File(r8, r0);     // Catch: Throwable -> L80
    L30:
        if (r9 != null) goto L35;
        return new a(3, new String[]{e.getMessage(), "output null"});
    L35:
        if (r9.exists() == false) goto L87;
        r9.delete();     // Catch: Throwable -> L80
    L87:
        ZipFile r10 = new ZipFile(new File(r16.getApplicationInfo().sourceDir), 1);     // Catch: Throwable -> L62
        ZipEntry r1 = a(r10, Build.CPU_ABI, r17);     // Catch: Throwable -> L59
        if (r1 != null) goto L41;
        r1 = a(r10, Build.CPU_ABI2, r17);     // Catch: Throwable -> L59
    L41:
        if (r1 == null) goto L56;
        r9.createNewFile();     // Catch: Throwable -> L59
        InputStream r11 = r10.getInputStream(r1);     // Catch: Throwable -> L59
        FileOutputStream r12 = new FileOutputStream(r9);     // Catch: Throwable -> L54
        byte[] r2 = new byte[16384];     // Catch: Throwable -> L52
    L46:
        int r13 = r11.read(r2);     // Catch: Throwable -> L52
        if (r13 <= 0) goto L49;
        r12.write(r2, 0, r13);     // Catch: Throwable -> L52
        goto L46
    L49:
        I.a("android.os.FileUtils", r9.getAbsolutePath(), new Object[]{493, -1, -1});     // Catch: Throwable -> L52
        AbstractC3974c.a(r12);     // Catch: Throwable -> L80
        AbstractC3974c.a(r11);     // Catch: Throwable -> L80
        AbstractC3974c.a(r10);     // Catch: Throwable -> L80
        a r3 = null;
    L67:
        if (r3 != null) goto L69;
        System.load(r9.getAbsolutePath());     // Catch: Throwable -> L73
        a.add(r17);     // Catch: Throwable -> L73
    L73:
        th = move-exception;
        return new a(3, new String[]{e.getMessage(), th.getMessage()});
    L69:
        return r3;
    L52:
        th = th;
    L91:
        a r14 = new a(3, new String[]{th.getMessage()});     // Catch: Throwable -> L77
        AbstractC3974c.a(r12);     // Catch: Throwable -> L80
        AbstractC3974c.a(r11);     // Catch: Throwable -> L80
        AbstractC3974c.a(r10);     // Catch: Throwable -> L80
        r3 = r14;
        goto L67
    L77:
        th = move-exception;
        AbstractC3974c.a(r12);     // Catch: Throwable -> L80
        AbstractC3974c.a(r11);     // Catch: Throwable -> L80
        AbstractC3974c.a(r10);     // Catch: Throwable -> L80
        throw th;     // Catch: Throwable -> L80
    L54:
        th = th;
    L61:
        r12 = null;
        goto L91
    L56:
        r3 = new a(2, new String[]{a(r10, r17)});     // Catch: Throwable -> L59
        AbstractC3974c.a(null);     // Catch: Throwable -> L80
        AbstractC3974c.a(null);     // Catch: Throwable -> L80
        AbstractC3974c.a(r10);     // Catch: Throwable -> L80
    L59:
        th = th;
        r11 = null;
    L62:
        th = th;
        r10 = null;
        r11 = null;
        r12 = null;
        goto L91
    L28:
        r9 = null;
        goto L30
    L21:
        if (r16.getFilesDir() == null) goto L25;
        r8 = new File(r16.getFilesDir(), "libso");     // Catch: Throwable -> L80
        if (r8.exists() == true) goto L26;
        new File(r8.getAbsolutePath()).mkdirs();     // Catch: Throwable -> L80
    L12:
        th = move-exception;
        return new a(3, new String[]{th.getMessage()});
    }

    private static String a(ZipFile r6, String r7) {
        ArrayList r0 = new ArrayList();
        String[] r1 = {"armeabi-v7a", "arm64-v8a", "x86", "x86_64", "armeabi"};
        int r2 = 0;
    L4:
        if (r2 >= 5) goto L9;
        String r3 = r1[r2];
        if (a(r6, r3, r7) == null) goto L8;
        r0.add(r3);
    L8:
        r2 = r2 + 1;
        goto L4
    L9:
        List r8 = Arrays.asList(Build.SUPPORTED_ABIS);
        ArrayList r9 = new ArrayList();
        String r4 = Build.CPU_ABI;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r9.add(r4);
    L12:
        String r5 = Build.CPU_ABI2;
        if (TextUtils.isEmpty(r5) == true) goto L15;
        r9.add(r5);
    L15:
        JSONObject r10 = new JSONObject();
        r10.put("supportedABIS", r8);     // Catch: JSONException -> L18
        r10.put("curABIs", r9);     // Catch: JSONException -> L18
        r10.put("apkABIS", r0);     // Catch: JSONException -> L18
        return r10.toString();
    L18:
        return "";
    }

    private static ZipEntry a(ZipFile r4, String r5, String r6) {
        ZipEntry r0 = r4.getEntry("lib/" + r5 + "/" + System.mapLibraryName(r6));
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = r5.indexOf(45);
        StringBuilder r3 = new StringBuilder("lib/");
        if (r1 > 0) goto L8;
        r1 = r5.length();
    L8:
        r3.append(r5.substring(0, r1));
        r3.append("/");
        r3.append(System.mapLibraryName(r6));
        return r4.getEntry(r3.toString());
    }
}
