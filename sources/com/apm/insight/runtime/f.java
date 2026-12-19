package com.apm.insight.runtime;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final f b = null;
    private f a;

    static {
        b = new AnonymousClass1();
    }

    f() {
        this(b);
    }

    f(f r1) {
        this.a = r1;
    }

    @Nullable
    public Object a(String r2) {
        f r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a(r2);
    }

    @Nullable
    public Object b(String r2) {
        f r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b(r2);
    }
}
