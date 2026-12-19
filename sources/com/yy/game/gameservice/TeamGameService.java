package com.yy.game.gameservice;

import com.yy.framework.core.m;
import com.yy.game.gamemodule.teamgame.d;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.game.service.y;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamGameService implements y {

    @NotNull
    private final j a;

    public TeamGameService(@NotNull final m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = k.b(new TeamGameService$gameTeamInviteService$2(r2));
    }

    private final d b() {
        return (d) this.a.getValue();
    }

    @Override // com.yy.hiyo.game.service.y
    @NotNull
    public s I0() {
        return b();
    }
}
