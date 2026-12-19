package com.yy.appbase.popmanager;

import android.util.SparseArray;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final SparseArray<a> a;

    public d(@Nullable Function1<? super SparseArray<a>, Unit> r2) {
        SparseArray<a> r0 = new SparseArray();
        this.a = r0;
        if (r2 == null) goto L6;
        r2.invoke(r0);
        return;
    }

    public final boolean a(int r3) {
        a r4 = this.a.get(r3);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (r4.a() != true) goto L7;
        return true;
    }

    public final boolean b(@NotNull List<Integer> r5) {
        Intrinsics.checkNotNullParameter(r5, "keyList");
        if (r5.isEmpty() == false) goto L5;
        return true;
    L5:
        boolean r2 = false;
        if ((r5 instanceof Collection) == true) goto L8;
    L10:
        Iterator<T> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L23;
        int r0 = ((Number) r6.next()).intValue();
        if (this.a.get(r0) != null) goto L16;
    L19:
        boolean r1 = true;
    L20:
        if (r1 == false) goto L12;
        r2 = true;
        goto L23
    L16:
        if (this.a.get(r0).a() == false) goto L19;
        r1 = false;
    L23:
        return !r2;
    L8:
        if (r5.isEmpty() == false) goto L10;
        goto L10
    }
}
