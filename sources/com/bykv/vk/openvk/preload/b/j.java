package com.bykv.vk.openvk.preload.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {
    private String h;

    public j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> r3, IN r4) throws Throwable {
        new m(r3);
        String r0 = a(r4);
        b r5 = r3;
    L3:
        this.h = r0;
        l.a r1 = this.g.get(r0);
        if (r1 == null) goto L17;
        List<h> r2 = r1.a;
        Object r6 = c.a(r2, r5.a, this).a(r4);     // Catch: Throwable -> L11 i.a -> L13
        if (l.a(r2) == false) goto L8;
    L10:
        return r5.a(r6);
    L8:
        return r6;
    L13:
        e = move-exception;
        th = e.getCause();
        new m(r5);
    L15:
        r0 = a(r4, th, this.h);
        r5 = r5;
    L11:
        th = th;
        new m(r5);
        goto L15
    L17:
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.h);
    }

    protected abstract String a(IN r1);

    protected abstract String a(IN r1, Throwable r2, String r3);
}
