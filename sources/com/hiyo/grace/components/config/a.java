package com.hiyo.grace.components.config;

import com.hago.kmmbase.p;
import com.hiyo.grace.g0;
import com.hiyo.grace.i;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class a<T> implements g0<T> {

    @Nullable
    private T a;

    @NotNull
    private final CopyOnWriteArrayList<p<i>> b;

    public a() {
        this.b = new CopyOnWriteArrayList();
    }

    private final void a(T r2) {
        if (b(r2) == false) goto L10;
        this.a = r2;
        Iterator<T> r3 = this.b.iterator();
    L6:
        if (r3.hasNext() == false) goto L16;
        i r0 = (i) ((p) r3.next()).a();
        if (r0 == null) goto L6;
        r0.a();
        goto L6
    L16:
        return;
    }

    protected boolean b(@Nullable T r3) {
        T r0 = this.a;
        if (r0 != null) goto L6;
        return true;
    L6:
        return !Intrinsics.c(r3, r0);
    }

    public void c(@NotNull i r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.b.add(new p(r3));
    }

    public final void d(@Nullable T r1) {
        a(r1);
    }

    @Override // com.hiyo.grace.g0
    @Nullable
    public T getConfig() {
        return this.a;
    }
}
