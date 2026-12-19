package com.bykv.vk.openvk.preload.geckox;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.d.b.b.f;
import com.bykv.vk.openvk.preload.geckox.d.d;
import com.bykv.vk.openvk.preload.geckox.d.e;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    com.bykv.vk.openvk.preload.geckox.e.b a;
    Queue<String> b;
    b c;
    File d;
    private final List<String> e;

    a(b r3) {
        this.e = new ArrayList();
        this.a = new com.bykv.vk.openvk.preload.geckox.e.b();
        this.b = new LinkedBlockingQueue();
        this.c = r3;
        File r4 = r3.n;
        this.d = r4;
        r4.mkdirs();
        b r5 = this.c;
        a(e.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(r5));
        a(d.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(r5));
        a(com.bykv.vk.openvk.preload.geckox.d.a.b.c.class, com.bykv.vk.openvk.preload.geckox.statistic.b.b(r5.a));
        a(com.bykv.vk.openvk.preload.geckox.d.a.b.b.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass6());
        a(com.bykv.vk.openvk.preload.geckox.d.a.b.d.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass7());
        a(com.bykv.vk.openvk.preload.geckox.d.a.b.a.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass8());
        a(com.bykv.vk.openvk.preload.geckox.d.a.b.e.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass11());
        a(com.bykv.vk.openvk.preload.geckox.d.a.a.b.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(r5.a));
        a(com.bykv.vk.openvk.preload.geckox.d.a.a.a.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass9());
        a(com.bykv.vk.openvk.preload.geckox.d.a.a.c.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass10());
        a(com.bykv.vk.openvk.preload.geckox.d.b.b.c.class, com.bykv.vk.openvk.preload.geckox.statistic.b.b(r5.a));
        a(com.bykv.vk.openvk.preload.geckox.d.b.b.b.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass6());
        a(com.bykv.vk.openvk.preload.geckox.d.b.b.d.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass7());
        a(com.bykv.vk.openvk.preload.geckox.d.b.b.a.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass8());
        a(f.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass3());
        a(com.bykv.vk.openvk.preload.geckox.d.b.a.b.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(r5.a));
        a(com.bykv.vk.openvk.preload.geckox.d.b.a.a.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass9());
        a(com.bykv.vk.openvk.preload.geckox.d.b.a.d.class, new com.bykv.vk.openvk.preload.geckox.statistic.b.AnonymousClass2());
    }

    private void a(Class<? extends com.bykv.vk.openvk.preload.b.d<?, ?>> r2, com.bykv.vk.openvk.preload.b.b.a r3) {
        this.a.a(r2, r3);
    }

    final boolean a() {
        b r0 = this.c;
        List<String> r1 = r0.f;
        List<String> r2 = r0.e;
        if (r1 != null) goto L5;
    L23:
        return false;
    L5:
        if (r1.isEmpty() == true) goto L23;
        if (r2 == null) goto L23;
        if (r2.isEmpty() == true) goto L23;
        Iterator<String> r3 = r2.iterator();
    L13:
        if (r3.hasNext() == false) goto L22;
        String r4 = r3.next();
        Iterator<String> r5 = r1.iterator();
        boolean r6 = false;
    L16:
        if (r5.hasNext() == false) goto L20;
        if (TextUtils.equals(r4, r5.next()) == false) goto L16;
        r6 = true;
        goto L16
    L20:
        if (r6 == true) goto L13;
        return false;
    L22:
        return true;
    }

    final boolean a(Map<String, List<CheckRequestBodyModel.TargetChannel>> r9) {
        if (r9.isEmpty() == false) goto L5;
        return true;
    L5:
        List<String> r0 = this.c.e;
        Iterator<Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>>> r10 = r9.entrySet().iterator();
    L7:
        if (r10.hasNext() == false) goto L16;
        Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> r2 = r10.next();
        Iterator<String> r3 = r0.iterator();
        boolean r5 = false;
    L10:
        if (r3.hasNext() == false) goto L14;
        if (TextUtils.equals(r3.next(), r2.getKey()) == false) goto L10;
        r5 = true;
        goto L10
    L14:
        if (r5 == true) goto L7;
        return false;
    L16:
        return true;
    }
}
