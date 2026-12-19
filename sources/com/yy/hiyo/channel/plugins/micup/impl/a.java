package com.yy.hiyo.channel.plugins.micup.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements com.yy.hiyo.channel.plugins.voiceroom.common.game.c {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;
    private final com.yy.hiyo.channel.base.service.plugin.a b;

    public a(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.b = r2.R2();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void changeReady(boolean r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        this.b.kf(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.channel.plugins.voiceroom.common.game.b.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void startPlay(@Nullable com.yy.base.callback.a<Boolean> r2) {
        this.b.v0(r2);
    }
}
