package com.yy.hiidostatis.inner;

import android.content.Context;
import com.yy.hiidostatis.inner.implementation.h;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private com.yy.hiidostatis.inner.implementation.d a;
    private a b;
    private Context c;

    public f(Context r2, a r3) {
        this.b = r3;
        this.c = r2;
        this.a = new h(this.c, this.b);
    }

    public com.yy.hiidostatis.inner.implementation.d a() {
        return this.a;
    }
}
