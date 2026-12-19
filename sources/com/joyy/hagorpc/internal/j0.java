package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.INetworkClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class j0 implements INetworkClient.b {
    private final long a;

    @NotNull
    private final k0 b;

    public j0(long r2, @NotNull k0 r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r2;
        this.b = r4;
    }

    private final boolean e() {
        if (this.a != this.b.f()) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        com.joyy.hagorpc.birdge.b.a.c("RPCCore", "checkSameWebSocket is false, running: " + this.b.f() + " != " + this.a);
    L8:
        return r0;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void a(@NotNull String r2, @Nullable Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "reason");
        if (e() == false) goto L6;
        this.b.a(r2, r3);
        return;
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void b(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        if (e() == false) goto L6;
        this.b.b(r2, r3);
        return;
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void c() {
        if (e() == false) goto L6;
        this.b.c();
        return;
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void d(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        if (e() == false) goto L6;
        this.b.d(r2);
        return;
    }
}
