package com.yy.hiyo.http;

import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class h<RES> implements com.yy.hiyo.proto.e<RES> {

    @Nullable
    private volatile n<? super RES, ? super Long, ? super String, Unit> a;

    public h() {
    }

    @Override // com.yy.hiyo.proto.e
    public void a(@NotNull n<? super RES, ? super Long, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Nullable
    public final n<RES, Long, String, Unit> b() {
        return this.a;
    }
}
