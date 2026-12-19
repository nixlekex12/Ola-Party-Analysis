package com.yy.hiyo.proto;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n<RES> implements f<RES> {

    @NotNull
    private final m<RES> a;

    @Nullable
    private volatile Function1<? super RES, Unit> b;
    private volatile boolean c;

    public n() {
        this.a = new m();
    }

    @Override // com.yy.hiyo.proto.f
    @NotNull
    public e<RES> a(@NotNull Function1<? super RES, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
        return this.a;
    }

    @NotNull
    public final m<RES> b() {
        return this.a;
    }

    @Nullable
    public final Function1<RES, Unit> c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }

    public final void e(boolean r2) {
        this.c = r2;
        this.b = null;
        this.a.c(null);
    }

    public final void f(@Nullable Function1<? super RES, Unit> r1) {
        this.b = r1;
    }
}
