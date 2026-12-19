package com.yy.appbase.eventobserver;

import androidx.lifecycle.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class b<T> implements u<a<? extends T>> {

    @NotNull
    private final Function1<T, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super T, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "onEventUnhandledContent");
        this.a = r2;
    }

    public void a(@Nullable a<? extends T> r2) {
        if (r2 == null) goto L7;
        T r3 = r2.a();
        if (r3 == null) goto L8;
        this.a.invoke(r3);
        return;
    L8:
        return;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(Object r1) {
        a((a) r1);
    }
}
