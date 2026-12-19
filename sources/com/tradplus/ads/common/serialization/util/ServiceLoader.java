package com.tradplus.ads.common.serialization.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceLoader {
    private static final Set<String> loadedUrls = null;

    static {
        loadedUrls = new HashSet();
    }

    public ServiceLoader() {
    }

    public static <T> Set<T> load(Class<T> r5, ClassLoader r6) {
        if (r6 == null) goto L4;
        HashSet r0 = new HashSet();
        String r7 = "META-INF/services/" + r5.getName();
        HashSet r1 = new HashSet();
        Enumeration<URL> r8 = r6.getResources(r7);     // Catch: Throwable -> L14
    L8:
        if (r8.hasMoreElements() == false) goto L16;
        URL r2 = r8.nextElement();     // Catch: Throwable -> L14
        Set<String> r3 = loadedUrls;     // Catch: Throwable -> L14
        if (r3.contains(r2.toString()) == true) goto L8;
        load(r2, r1);     // Catch: Throwable -> L14
        r3.add(r2.toString());     // Catch: Throwable -> L14
    L16:
        Iterator r9 = r1.iterator();
    L18:
        if (r9.hasNext() == false) goto L23;
        r0.add(r6.loadClass((String) r9.next()).newInstance());     // Catch: Exception -> L22
        goto L18
    L23:
        return r0;
    L14:
        th = move-exception;
        th.printStackTrace();
        goto L16
    L4:
        return Collections.emptySet();
    }

    public static void load(URL r4, Set<String> r5) {
        InputStream r0 = null;
        InputStream r6 = r4.openStream();     // Catch: Throwable -> L23
        BufferedReader r1 = new BufferedReader(new InputStreamReader(r6, "utf-8"));     // Catch: Throwable -> L20
    L29:
        String r2 = r1.readLine();     // Catch: Throwable -> L18
        if (r2 == null) goto L7;
        int r3 = r2.indexOf(35);     // Catch: Throwable -> L18
        if (r3 < 0) goto L13;
        r2 = r2.substring(0, r3);     // Catch: Throwable -> L18
    L13:
        String r7 = r2.trim();     // Catch: Throwable -> L18
        if (r7.length() == 0) goto L29;
        r5.add(r7);     // Catch: Throwable -> L18
        goto L29
    L7:
        IOUtils.close(r1);
        IOUtils.close(r6);
        return;
    L18:
        th = th;
    L22:
        r0 = r6;
    L25:
        IOUtils.close(r1);
        IOUtils.close(r0);
        throw th;
    L20:
        th = th;
        r1 = null;
    L23:
        th = th;
        r1 = null;
        goto L25
    }
}
