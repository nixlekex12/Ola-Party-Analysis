package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class q1<T> implements androidx.lifecycle.u<T> {

    @Nullable
    private WeakReference<c1> a;

    public q1() {
    }

    public final void a(@NotNull c1 r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
        this.a = new WeakReference(r2);
    }

    @Override // androidx.lifecycle.u
    public void onChanged(T r1) {
        WeakReference<c1> r2 = this.a;
        if (r2 == null) goto L8;
        Intrinsics.e(r2);
        c1 r3 = r2.get();
        if (r3 == null) goto L9;
        r3.a();
        return;
    L9:
        return;
    }
}
