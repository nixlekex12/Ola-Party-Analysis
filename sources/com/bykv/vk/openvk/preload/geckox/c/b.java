package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.g;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static b b;
    public f a;

    static {
        b = new b();
    }

    private b() {
        g r0 = new g();
        r0.a(Boolean.class, new a());
        r0.a(Boolean.TYPE, new a());
        ArrayList r1 = new ArrayList((r0.e.size() + r0.f.size()) + 3);
        r1.addAll(r0.e);
        Collections.reverse(r1);
        ArrayList r2 = new ArrayList(r0.f);
        Collections.reverse(r2);
        r1.addAll(r2);
        String r3 = r0.h;
        int r4 = r0.i;
        int r5 = r0.j;
        if (r3 == null) goto L8;
        if ("".equals(r3.trim()) == true) goto L8;
        com.bykv.vk.openvk.preload.a.a r6 = new com.bykv.vk.openvk.preload.a.a(Date.class, r3);
        com.bykv.vk.openvk.preload.a.a r7 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, r3);
        com.bykv.vk.openvk.preload.a.a r8 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, r3);
    L11:
        r1.add(n.a(Date.class, r6));
        r1.add(n.a(Timestamp.class, r7));
        r1.add(n.a(java.sql.Date.class, r8));
    L12:
        this.a = new f(r0.a, r0.c, r0.d, r0.g, r0.k, r0.o, r0.m, r0.n, r0.p, r0.l, r0.b, r0.h, r0.i, r0.j, r0.e, r0.f, r1);
        return;
    L8:
        if (r4 == 2) goto L12;
        if (r5 == 2) goto L12;
        com.bykv.vk.openvk.preload.a.a r9 = new com.bykv.vk.openvk.preload.a.a(Date.class, r4, r5);
        com.bykv.vk.openvk.preload.a.a r10 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, r4, r5);
        com.bykv.vk.openvk.preload.a.a r11 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, r4, r5);
        r6 = r9;
        r7 = r10;
        r8 = r11;
        goto L11
    }

    public static b a() {
        return b;
    }
}
