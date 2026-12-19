package com.hago.android.discover;

import com.yy.framework.core.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @NotNull
    public static final f a = null;
    private static final int b = 0;

    static {
        f r0 = new f();
        a = r0;
        b = r0.a();
    }

    private f() {
    }

    private final int a() {
        return u.generateID();
    }

    public final int b() {
        return b;
    }
}
