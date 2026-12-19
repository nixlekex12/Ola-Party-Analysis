package com.bykv.vk.openvk.preload.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class k<IN, OUT> extends d<IN, OUT> {
    protected IN g;

    public k() {
    }

    private Object a(b<OUT> r2, Throwable th) throws Throwable {
    L3:
        if (a(th) == false) goto L10;
    L5:
        return r2.a(a());
    L8:
        e = move-exception;
        th = e.getCause();
    L6:
        th = th;
        goto L3
    L10:
        throw th;
    }

    protected OUT a() {
        return this.g;
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> r1, IN r2) throws Throwable {
        this.g = r2;
        return r1.a(a());
    L8:
        e = move-exception;
        return a(r1, e.getCause());
    L5:
        th = move-exception;
        return a(r1, th);
    }

    protected abstract boolean a(Throwable r1);
}
