package com.bykv.vk.openvk.preload.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<IN, OUT> extends l<IN, OUT> {
    public a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> r3, IN r4) throws Throwable {
        new m(r3);
        String r0 = a(r4);
        l.a r1 = this.g.get(r0);
        if (r1 == null) goto L10;
        List<h> r2 = r1.a;
        Object r5 = c.a(r2, ((i) r3).a, this).a(r4);
        if (l.a(r2) == true) goto L8;
        return r5;
    L8:
        return r3.a(r5);
    L10:
        throw new IllegalArgumentException("can not found branch, branch name is：".concat(String.valueOf(r0)));
    }

    protected abstract String a(IN r1);
}
