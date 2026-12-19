package com.yy.hiyo.me;

import com.yy.framework.core.m;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MeService implements com.yy.hiyo.me.base.a {

    @NotNull
    private final m a;

    @NotNull
    private final j b;

    public MeService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = k.b(new MeService$tabModule$2(this));
    }

    private final d b() {
        return (d) this.b.getValue();
    }

    @NotNull
    public final m getEnv() {
        return this.a;
    }

    @Override // com.yy.hiyo.me.base.a
    public void jz(@Nullable com.yy.hiyo.newhome.v5.module.me.a r1) {
    }

    @Override // com.yy.hiyo.me.base.a
    @NotNull
    public IHomeTabModule k() {
        return b();
    }
}
