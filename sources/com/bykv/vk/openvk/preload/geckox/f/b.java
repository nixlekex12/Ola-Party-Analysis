package com.bykv.vk.openvk.preload.geckox.f;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Map<String, a> a;
    public AtomicBoolean b;
    public String c;
    private String d;

    public b(Context r3, String r4, File r5) {
        this.a = new HashMap();
        this.b = new AtomicBoolean(false);
        if (TextUtils.isEmpty(r4) == true) goto L11;
        this.d = r4;
        if (r5 != null) goto L9;
        String r6 = new File(r3.getFilesDir(), "gecko_offline_res_x" + File.separator + r4).getAbsolutePath();
    L7:
        this.c = r6;
        return;
    L9:
        r6 = new File(r5, r4).getAbsolutePath();
        goto L7
    L11:
        throw new RuntimeException("access key empty");
    }

    public final a a(String r4) {
        int r0 = r4.indexOf("/");
        if (r0 != (-1)) goto L5;
        new RuntimeException("channel：".concat(r4));
    L5:
        String r5 = r4.substring(0, r0);
        Map<String, a> r1 = this.a;
        monitor-enter(r1);
        a r2 = this.a.get(r5);     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = new a(this.c, r5);     // Catch: Throwable -> L12
        this.a.put(r5, r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r2;
    L12:
        th = move-exception;
        throw th;
    }

    public final Map<String, Long> a() {
        HashMap r0 = new HashMap();
        Map<String, a> r1 = this.a;
        monitor-enter(r1);
        Collection<a> r2 = this.a.values();     // Catch: Throwable -> L14
        if (r2 != null) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r0;
    L8:
        Iterator<a> r3 = r2.iterator();     // Catch: Throwable -> L14
    L10:
        if (r3.hasNext() == false) goto L12;
        a r4 = r3.next();     // Catch: Throwable -> L14
        r0.put(r4.b, r4.d);     // Catch: Throwable -> L14
        goto L10
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r0;
    L14:
        th = move-exception;
        throw th;
    }
}
