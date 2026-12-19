package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import net.ihago.channel.srv.teamBattle.TeamNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends com.yy.hiyo.mvp.base.b<TeamNotify> {
    public k() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.teamBattle";
    }

    @Override // com.yy.hiyo.mvp.base.b
    public /* bridge */ /* synthetic */ boolean i(TeamNotify r1) {
        return j(r1);
    }

    protected boolean j(@Nullable TeamNotify r1) {
        return true;
    }
}
