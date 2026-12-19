package com.yy.hiyo.wallet.base.privilege.service;

import com.yy.hiyo.wallet.base.p;
import com.yy.hiyo.wallet.base.revenue.privilege.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class b<T extends com.yy.hiyo.wallet.base.revenue.privilege.a> implements p.c<T> {

    @NotNull
    private Map<Integer, ? extends T> a;

    @NotNull
    private final Map<Long, T> b;

    public b() {
        this.a = j0.h();
        this.b = new LinkedHashMap();
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public /* bridge */ /* synthetic */ Object a(long r1, boolean r3) {
        return j(r1, r3);
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public void b(@NotNull List<Long> r1, boolean r2, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, T>> r3) {
        p.c.a.b(this, r1, r2, r3);
    }

    @NotNull
    protected final Map<Long, T> e() {
        return this.b;
    }

    @Nullable
    public T f(int r2) {
        return this.a.get(Integer.valueOf(r2));
    }

    @NotNull
    protected final Map<Integer, T> g() {
        return this.a;
    }

    @NotNull
    protected abstract T h();

    @Nullable
    protected final T i(long r2) {
        return this.b.get(Long.valueOf(r2));
    }

    @Nullable
    public T j(long r9, boolean r11) {
        T r0 = this.b.get(Long.valueOf(r9));
        if (r0 != null) goto L6;
        if (r11 == false) goto L6;
        p.b.a.c(this, r9, true, null, 4, null);
    L6:
        return r0;
    }

    protected final void k(@Nullable List<? extends T> r4) {
        if (r4 == null) goto L10;
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L7;
        com.yy.hiyo.wallet.base.revenue.privilege.a r1 = (com.yy.hiyo.wallet.base.revenue.privilege.a) r5.next();
        r0.add(o.a(Integer.valueOf(r1.a()), r1));
        goto L5
    L7:
        this.a = j0.t(r0);
        return;
    }

    public void l(long r2, @Nullable T r4) {
        if (r4 == null) goto L4;
        Long r3 = Long.valueOf(r2);
        Map<Long, T> r5 = this.b;
    L7:
        r5.put(r3, r4);
        return;
    L4:
        if (this.b.containsKey(Long.valueOf(r2)) == false) goto L9;
        r3 = Long.valueOf(r2);
        r5 = this.b;
        r4 = (T) h();
        goto L7
    }
}
