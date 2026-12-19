package com.yy.base.datamapper;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class a<RES, I, O> {

    @NotNull
    private final List<b<I, O>> a;

    public a() {
        this.a = b();
    }

    @Nullable
    protected final b<I, O> a(I r4) {
        List<b<I, O>> r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if ((!r1) == false) goto L21;
        Iterator<T> r2 = this.a.iterator();
    L13:
        if (r2.hasNext() == false) goto L17;
        Object r3 = r2.next();
        if (((b) r3).a(r4) == false) goto L13;
    L19:
        return (b) r3;
    L17:
        r3 = null;
        goto L19
    L21:
        throw new IllegalStateException("must register data mapper first.".toString());
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }

    @NotNull
    protected abstract List<b<I, O>> b();

    @NotNull
    public abstract List<O> c(RES r1);
}
