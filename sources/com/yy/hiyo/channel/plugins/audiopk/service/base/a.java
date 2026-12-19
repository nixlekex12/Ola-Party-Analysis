package com.yy.hiyo.channel.plugins.audiopk.service.base;

import com.yy.appbase.callback.b;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.AudioPkSearchModuleData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends com.yy.hiyo.channel.service.a {
    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @NotNull
    public abstract AudioPkSearchModuleData Nh();

    public abstract <T> void Th(int r1, @Nullable b<T> r2);

    public abstract <T> void Wh(int r1, @NotNull String r2, @Nullable b<T> r3);
}
