package com.yy.base.datamapper;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class c<I, O> implements d {

    @NotNull
    private final d<I, O> a;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull d<? super I, ? extends O> r2) {
        Intrinsics.checkNotNullParameter(r2, "mapper");
        this.a = r2;
    }

    @Override // com.yy.base.datamapper.d
    public /* bridge */ /* synthetic */ Object a(Object r1) {
        return b((List) r1);
    }

    @NotNull
    public List<O> b(@NotNull List<? extends I> r4) {
        Intrinsics.checkNotNullParameter(r4, "input");
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Object r1 = r5.next();
        r0.add(this.a.a((I) r1));
        goto L4
    L6:
        return r0;
    }
}
