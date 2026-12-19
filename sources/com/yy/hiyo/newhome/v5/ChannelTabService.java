package com.yy.hiyo.newhome.v5;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelTabService implements com.yy.hiyo.home.base.channeltab.a {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public ChannelTabService() {
        this.a = kotlin.k.b(ChannelTabService$tabModule$2.INSTANCE);
        this.b = kotlin.k.b(ChannelTabService$homeMainController$2.INSTANCE);
        com.yy.base.logger.m.l("ChannelTabService", "init, " + b(), new Object[0]);
    }

    private final Object b() {
        return this.b.getValue();
    }

    @Override // com.yy.hiyo.home.base.channeltab.a
    @NotNull
    public IHomeTabModule k() {
        return (IHomeTabModule) this.a.getValue();
    }
}
