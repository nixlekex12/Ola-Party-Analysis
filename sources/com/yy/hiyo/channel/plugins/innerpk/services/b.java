package com.yy.hiyo.channel.plugins.innerpk.services;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.g;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends com.yy.hiyo.channel.service.a implements d {
    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @NotNull
    public abstract AudioInnerPkDataImpl Nh(@NotNull String r1);

    public abstract void Th(@NotNull String r1, @Nullable Function2<? super Integer, ? super String, Unit> r2);

    public abstract void Wh(@NotNull String r1, @NotNull n<? super g, ? super Long, ? super String, Unit> r2);

    public abstract void Zh(@NotNull String r1, @Nullable n<? super Long, ? super String, ? super Boolean, Unit> r2);

    public abstract void bi(@NotNull String r1, @NotNull String r2, long r3, @NotNull String r5, boolean r6, @Nullable Function2<? super Integer, ? super String, Unit> r7);
}
