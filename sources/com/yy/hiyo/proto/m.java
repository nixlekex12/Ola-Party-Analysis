package com.yy.hiyo.proto;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m<RES> implements e<RES> {

    @Nullable
    private volatile kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> a;

    public m() {
    }

    @Override // com.yy.hiyo.proto.e
    public void a(@NotNull kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Nullable
    public final kotlin.jvm.functions.n<RES, Long, String, Unit> b() {
        return this.a;
    }

    public final void c(@Nullable kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> r1) {
        this.a = r1;
    }
}
