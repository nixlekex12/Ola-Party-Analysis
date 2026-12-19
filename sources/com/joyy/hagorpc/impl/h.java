package com.joyy.hagorpc.impl;

import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.e0;
import com.joyy.hagorpc.internal.RPCRequest;
import com.joyy.hagorpc.internal.n;
import com.joyy.hagorpc.internal.u0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class h implements e0, u0 {
    private final long a;

    @NotNull
    private final CopyOnWriteArrayList<n> b;

    public h(long r3) {
        this.a = r3;
        CopyOnWriteArrayList<n> r0 = new CopyOnWriteArrayList();
        r0.add(new c(r3));
        this.b = r0;
    }

    @Override // com.joyy.hagorpc.e0
    public boolean a(@NotNull RPCRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "ws");
        r3.C(this);
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (((n) r0.next()).d(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.joyy.hagorpc.internal.u0
    public void b(@NotNull RPCRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "wsRequest");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((n) r0.next()).b(r3);
        goto L4
    }

    @Override // com.joyy.hagorpc.internal.u0
    public void c(@NotNull RPCRequest r3, @NotNull RPCCallException r4) {
        Intrinsics.checkNotNullParameter(r3, "wsRequest");
        Intrinsics.checkNotNullParameter(r4, "ex");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((n) r0.next()).c(r3, r4);
        goto L4
    }
}
