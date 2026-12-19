package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final InviteNotify a;

    public c(@NotNull InviteNotify r2) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        this.a = r2;
    }

    @NotNull
    public final InviteNotify a() {
        return this.a;
    }
}
