package com.yy.appbase.util;

import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static SoftReference<List<String>> a;

    public d() {
    }

    public static List<String> a() {
        monitor-enter(d.class);
        SoftReference<List<String>> r1 = a;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        List<String> r2 = r1.get();     // Catch: Throwable -> L12
        monitor-exit(d.class);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(d.class);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public static List<String> b() {
        boolean r0 = d1.g("asset_index_list_cache_switch", true);
        if (r0 == false) goto L7;
        List<String> r1 = a();
        if (r1 == null) goto L7;
        return r1;
    L7:
        ArrayList r2 = new ArrayList();
        InputStream r3 = null;
        InputStream r4 = com.yy.base.g.b.getAssets().open("assets.index");     // Catch: Throwable -> L20 IOException -> L22
    L38:
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r4));     // Catch: Throwable -> L16 IOException -> L18
    L33:
        String r6 = r5.readLine();     // Catch: IOException -> L14 Throwable -> L29
        if (r6 == null) goto L25;
        r2.add(r6);     // Catch: IOException -> L14 Throwable -> L29
    L25:
        com.yy.base.utils.v.b(r4);
        com.yy.base.utils.v.b(r5);
        if (r0 == false) goto L28;
        d(r2);
    L28:
        return r2;
    L14:
        IOException e = e;
    L24:
        com.yy.base.logger.m.d("assetIndex", e.getMessage(), new Object[0]);     // Catch: Throwable -> L29
    L29:
        th = th;
    L30:
        r3 = r4;
    L31:
        com.yy.base.utils.v.b(r3);
        com.yy.base.utils.v.b(r5);
        throw th;
    L18:
        e = move-exception;
        r5 = null;
        e = e;
    L16:
        th = th;
        r5 = null;
    L22:
        e = move-exception;
        r5 = null;
        e = e;
        r4 = null;
    L20:
        th = th;
        r5 = null;
        goto L31
    }

    public static String[] c(String r4) throws IOException {
        if (p1.E(r4) == false) goto L6;
        return null;
    L6:
        boolean r1 = true;
        boolean r0 = d1.g("asset_index_enable_switch", true);
        if (com.yy.base.env.a.e() == false) goto L9;
        r0 = false;
    L9:
        if (r0 == true) goto L11;
    L35:
        return com.yy.base.g.b.getAssets().list(r4);
    L32:
        e = move-exception;
        com.yy.base.logger.m.c("assetIndex", "list() error", e, new Object[0]);
        throw e;
    L11:
        if (com.yy.base.env.l.F() == true) goto L35;
        List<String> r2 = b();
        if (r2 != null) goto L15;
    L17:
        r1 = false;
    L18:
        if (r1 == false) goto L35;
        ArrayList r3 = new ArrayList();
        String r5 = File.separator;
        if (r4.endsWith(r5) == true) goto L22;
        r4 = r4 + r5;
    L22:
        Iterator<String> r6 = r2.iterator();
    L24:
        if (r6.hasNext() == false) goto L29;
        String r7 = r6.next();
        if (r7.startsWith(r4) == false) goto L24;
        r3.add(r7.substring(r4.length()));
        goto L24
    L29:
        return (String[]) r3.toArray(new String[r3.size()]);
    L15:
        if (r2.isEmpty() == true) goto L17;
        goto L17
    }

    public static void d(List<String> r2) {
        if (r2.isEmpty() == false) goto L6;
        return;
    L6:
        monitor-enter(d.class);
        a = new SoftReference(r2);     // Catch: Throwable -> L10
        monitor-exit(d.class);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
