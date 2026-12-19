package com.yy.appbase.common.helper;

import com.yy.base.taskexecutor.u;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements Runnable {

    @NotNull
    private final j a;
    private final long b;

    @NotNull
    private final Map<Integer, l> c;
    private boolean d;

    public k(@NotNull Map<Integer, l> r2, @NotNull j r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "input");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        this.b = r4;
        LinkedHashMap r5 = new LinkedHashMap();
        this.c = r5;
        r5.putAll(r2);
    }

    public final void a() {
        u.Y(this);
    }

    public final void b(@NotNull IntRange r6) {
        Intrinsics.checkNotNullParameter(r6, "keyRange");
        Iterator<Map.Entry<Integer, l>> r0 = this.c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<Integer, l> r1 = r0.next();
        int r2 = r6.d();
        int r3 = r6.e();
        int r4 = r1.getKey().intValue();
        boolean r5 = false;
        if (r2 > r4) goto L9;
        if (r4 > r3) goto L9;
        r5 = true;
    L9:
        if (r5 == true) goto L4;
        r0.remove();
        goto L4
    }

    public final void c() {
        if (this.d == false) goto L5;
        return;
    L5:
        u.X(this, this.b);
        this.d = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b(this, this.c);
    }
}
