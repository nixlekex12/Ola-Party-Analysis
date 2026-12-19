package com.joyy.hagorpc.impl;

import android.content.Context;
import com.joyy.hagorpc.internal.RPCNetworkObserver;
import com.joyy.hagorpc.m;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class DefaultNetworkDelegate implements m {

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    public DefaultNetworkDelegate() {
        this.a = "DefaultNetworkDelegate";
        this.b = k.b(DefaultNetworkDelegate$mNetworkObserver$2.INSTANCE);
    }

    private final RPCNetworkObserver d() {
        return (RPCNetworkObserver) this.b.getValue();
    }

    @Override // com.joyy.hagorpc.m
    public void a(@NotNull com.joyy.hagorpc.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        d().c(r2);
    }

    @Override // com.joyy.hagorpc.m
    public boolean b() {
        return d().e(null);
    }

    @Override // com.joyy.hagorpc.m
    public void c(@NotNull com.joyy.hagorpc.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        d().i(r2);
    }

    public final void e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        d().f(r2.getApplicationContext());
    }
}
