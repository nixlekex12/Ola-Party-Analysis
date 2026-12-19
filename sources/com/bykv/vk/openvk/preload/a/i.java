package com.bykv.vk.openvk.preload.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k implements Iterable<k> {
    private final List<k> a;

    public i() {
        this.a = new ArrayList();
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final Number a() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).a();
    L7:
        throw new IllegalStateException();
    }

    public final void a(k r2) {
        if (r2 != null) goto L4;
        r2 = m.a;
    L4:
        this.a.add(r2);
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final String b() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).b();
    L7:
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final double c() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).c();
    L7:
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final long d() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).d();
    L7:
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final int e() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).e();
    L7:
        throw new IllegalStateException();
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L4;
        return true;
    L4:
        if ((r2 instanceof i) == true) goto L6;
        return false;
    L6:
        if (((i) r2).a.equals(this.a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final boolean f() {
        if (this.a.size() != 1) goto L7;
        return this.a.get(0).f();
    L7:
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<k> iterator() {
        return this.a.iterator();
    }
}
