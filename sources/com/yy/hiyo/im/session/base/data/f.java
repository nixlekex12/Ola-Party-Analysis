package com.yy.hiyo.im.session.base.data;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    public WeakReference<com.yy.hiyo.im.session.base.interfaces.c> a;
    public List<Long> b;

    public f(com.yy.hiyo.im.session.base.interfaces.c r2, List<Long> r3) {
        this.a = new WeakReference(r2);
        this.b = r3;
    }
}
