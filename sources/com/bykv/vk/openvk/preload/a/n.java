package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k {
    public final com.bykv.vk.openvk.preload.a.b.h<String, k> a;

    public n() {
        this.a = new com.bykv.vk.openvk.preload.a.b.h();
    }

    public final void a(String r2, k r3) {
        com.bykv.vk.openvk.preload.a.b.h<String, k> r0 = this.a;
        if (r3 != null) goto L5;
        r3 = m.a;
    L5:
        r0.put(r2, r3);
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L4;
        return true;
    L4:
        if ((r2 instanceof n) == true) goto L6;
        return false;
    L6:
        if (((n) r2).a.equals(this.a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
