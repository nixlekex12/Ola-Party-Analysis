package com.yy.hiyo.http;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class i<RES> implements com.yy.hiyo.proto.f<RES> {

    @Nullable
    private volatile Function1<? super RES, Unit> a;

    @NotNull
    private final h<RES> b;

    public i() {
        this.b = new h();
    }

    @Override // com.yy.hiyo.proto.f
    @NotNull
    public com.yy.hiyo.proto.e<RES> a(@NotNull Function1<? super RES, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        return this.b;
    }

    @NotNull
    public final h<RES> b() {
        return this.b;
    }

    @Nullable
    public final Function1<RES, Unit> c() {
        return this.a;
    }
}
