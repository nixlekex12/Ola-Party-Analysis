package com.yy.hiyo.channel.service.lobbygame;

import com.yy.hiyo.channel.base.bean.LobbyGameData;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.channel.base.service.s0;
import com.yy.hiyo.channel.service.a;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LobbyGameService extends a implements s0 {

    @NotNull
    private final j d;

    public LobbyGameService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(LobbyGameService$moduleData$2.INSTANCE);
    }

    private final LobbyGameData Nh() {
        return (LobbyGameData) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.s0
    @NotNull
    public List<x1> B5() {
        return Nh().getGameList();
    }

    @Override // com.yy.hiyo.channel.base.service.s0
    @NotNull
    public LobbyGameData a() {
        return Nh();
    }
}
