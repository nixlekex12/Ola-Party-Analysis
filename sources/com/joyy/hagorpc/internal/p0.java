package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.birdge.ExecutorBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class p0 extends o0 implements l {
    public p0(@NotNull String r2, @NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "run");
        super(r2, r3);
    }

    @Override // com.joyy.hagorpc.internal.l
    public void a(long r2) {
        ExecutorBridge.a.f().a(this, r2);
    }

    @Override // com.joyy.hagorpc.internal.l
    public void cancel() {
        ExecutorBridge.a.f().cancel(this);
    }
}
