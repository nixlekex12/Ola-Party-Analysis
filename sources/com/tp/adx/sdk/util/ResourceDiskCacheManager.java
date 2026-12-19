package com.tp.adx.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tp.ads.adx.AdxConstants;
import com.tp.common.DiskLruCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceDiskCacheManager {
    public static final String d = null;
    public static final String e = null;
    public static ResourceDiskCacheManager f;
    public final String a;
    public File b;
    public ConcurrentHashMap<Integer, DiskLruCache> c;

    static {
        d = AdxConstants.RESOURCE_HEAD + "_internal_resouce";
        e = AdxConstants.RESOURCE_HEAD + "_custom_resouce";
    }

    public ResourceDiskCacheManager(Context r2) {
        this.a = getClass().getSimpleName();
        this.c = new ConcurrentHashMap();
        this.b = FileUtil.getFileSaveFile(r2.getApplicationContext());
    }

    public static synchronized ResourceDiskCacheManager getInstance(Context r2) {
        monitor-enter(ResourceDiskCacheManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f != null) goto L7;
        f = new ResourceDiskCacheManager(r2);     // Catch: Throwable -> L10
    L7:
        ResourceDiskCacheManager r3 = f;     // Catch: Throwable -> L10
        monitor-exit(ResourceDiskCacheManager.class);
        return r3;
    }

    public FileInputStream getFileInputStream(int r7, String r8) {
        String r0 = getSaveDirectory(r7);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return null;
    L5:
        File r1 = new File(r0);
        if (r1.exists() == true) goto L8;
        r1.mkdirs();
    L8:
        DiskLruCache r2 = this.c.get(Integer.valueOf(r7));
        if (r2 == null) goto L27;
    L15:
        if (r2 != null) goto L25;
    L24:
        return null;
    L25:
        DiskLruCache.Snapshot r9 = r2.get(r8);     // Catch: Exception -> L22
        if (r9 == null) goto L24;
        InputStream r10 = r9.getInputStream(0);     // Catch: Exception -> L22
        if (r10 == null) goto L24;
        return (FileInputStream) r10;
    L22:
        e = move-exception;
        e.printStackTrace();
        goto L24
    L27:
        r2 = DiskLruCache.open(r1, 1, 1, 104857600);     // Catch: Throwable -> L13
        this.c.put(Integer.valueOf(r7), r2);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Log.e(this.a, "Create DiskCache error.");
        th.printStackTrace();
        goto L15
    }

    public String getSaveDirectory(int r3) {
        String r0 = e;
        if (r3 != 1) goto L7;
        r0 = d;
    L7:
        return new File(this.b, r0).getAbsolutePath();
    }

    public boolean isExistFile(int r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return false;
    L7:
        return new File(getSaveDirectory(r3) + File.separator + r4 + ".0").exists();
    }

    public boolean saveNetworkInputStreamToFile(int r8, String r9, InputStream r10) {
        boolean r0 = false;
        if (r9 == null) goto L53;
        if (r10 == null) goto L53;
        String r1 = getSaveDirectory(r8);
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return false;
    L9:
        File r2 = new File(r1);
        if (r2.exists() == true) goto L12;
        r2.mkdirs();
    L12:
        DiskLruCache r3 = this.c.get(Integer.valueOf(r8));
        if (r3 == null) goto L56;
    L19:
        if (r3 == null) goto L53;
        DiskLruCache.Editor r11 = null;
        OutputStream r12 = null;
        r12 = null;
        r12 = null;
        OutputStream r13 = null;
        DiskLruCache.Snapshot r4 = r3.get(r9);     // Catch: Throwable -> L36 Exception -> L38
        if (r4 != null) goto L32;
        DiskLruCache.Editor r14 = r3.edit(r9);     // Catch: Throwable -> L36 Exception -> L38
        if (r14 != null) goto L63;
    L33:
        r0 = true;
        if (r12 == null) goto L53;
    L59:
        r12.close();     // Catch: IOException -> L55
        goto L53
    L63:
        r12 = r14.newOutputStream(0);     // Catch: Exception -> L31 Throwable -> L36
        byte[] r5 = new byte[2048];     // Catch: Exception -> L31 Throwable -> L36
    L26:
        int r6 = r10.read(r5);     // Catch: Exception -> L31 Throwable -> L36
        if (r6 == (-1)) goto L29;
        r12.write(r5, 0, r6);     // Catch: Exception -> L31 Throwable -> L36
        goto L26
    L29:
        r14.commit();     // Catch: Exception -> L31 Throwable -> L36
        r12.close();     // Catch: Exception -> L31 Throwable -> L36
    L31:
        OutputStream r15 = r12;
        r11 = r14;
    L39:
        if (r11 != null) goto L65;
    L50:
        if (r15 == null) goto L53;
        r12 = r15;
        goto L59
    L65:
        r11.abort();     // Catch: Throwable -> L42 Exception -> L44
    L44:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        OutputStream r7 = r15;
        th = th;
        r13 = r7;
    L47:
        if (r13 != null) goto L61;
    L49:
        throw th;
    L61:
        r13.close();     // Catch: IOException -> L54
        goto L49
    L32:
        r4.getInputStream(0).close();     // Catch: Throwable -> L36 Exception -> L38
    L36:
        th = th;
    L38:
        r15 = null;
        goto L39
    L56:
        r3 = DiskLruCache.open(r2, 1, 1, 104857600);     // Catch: Throwable -> L17
        this.c.put(Integer.valueOf(r8), r3);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        Log.e(this.a, "Create DiskCache error.");
        th.printStackTrace();
    L53:
        return r0;
    }
}
