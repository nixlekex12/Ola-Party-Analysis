package com.yy.hiyo.channel.service.bocaigame;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.base.GameAvatorLocationBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends com.yy.hiyo.channel.service.a {
    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @NotNull
    public abstract a Nh();

    public abstract void Th(@Nullable List<? extends GameAvatorLocationBean> r1);

    public abstract boolean Wh();

    public abstract boolean Zh(long r1);

    public abstract void clear();
}
