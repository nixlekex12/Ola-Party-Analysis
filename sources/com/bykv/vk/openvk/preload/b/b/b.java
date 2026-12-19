package com.bykv.vk.openvk.preload.b.b;

import com.bykv.vk.openvk.preload.b.d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    private List<a> a;

    public b(a... r2) {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList();
        this.a = r0;
        r0.addAll(Arrays.asList(r2));
    }

    public final void a(a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a.add(r2);
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> r3, d r4) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.a(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.a(r3, r4, r5);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> r3, d r4) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.b(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.b(r3, r4, r5);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> r3, d r4) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.c(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.b.b.a
    public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.c(r3, r4, r5);
        goto L4
    }
}
