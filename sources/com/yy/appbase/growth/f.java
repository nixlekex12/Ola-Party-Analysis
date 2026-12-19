package com.yy.appbase.growth;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @Nullable
    private Object a;

    @Nullable
    private m b;

    /* JADX WARN: Multi-variable type inference failed */
    public f() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public f(@Nullable Object r1, @Nullable m r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ f(Object r2, m r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    @Nullable
    public final m a() {
        return this.b;
    }

    @Nullable
    public final Object b() {
        return this.a;
    }

    public final void c(@Nullable Object r1) {
        this.a = r1;
    }
}
