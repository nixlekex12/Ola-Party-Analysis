package com.joyy.hagorpc.impl;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.j;
import com.joyy.hagorpc.r;
import com.joyy.hagorpc.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class d implements j {
    public d() {
    }

    @Override // com.joyy.hagorpc.j
    public void a(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    @Override // com.joyy.hagorpc.j
    public void b(long r1, long r3) {
    }

    @Override // com.joyy.hagorpc.j
    public void c(@NotNull j.a r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
    }

    @Override // com.joyy.hagorpc.j
    public void d(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    @Override // com.joyy.hagorpc.j
    public boolean e(@NotNull RPCCallException r1, boolean r2, @Nullable Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "error");
        return !r2;
    }

    @Override // com.joyy.hagorpc.j
    public void f(@NotNull s r1, @NotNull j.b r2, @Nullable Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "res");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.joyy.hagorpc.j
    public void g(@NotNull r r1, long r2, @NotNull Object r4, @Nullable Integer r5) {
        Intrinsics.checkNotNullParameter(r1, "call");
        Intrinsics.checkNotNullParameter(r4, "requestProto");
    }

    @Override // com.joyy.hagorpc.j
    public void h(@NotNull j.a r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
    }
}
