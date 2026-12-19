package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamUpFriendsMsg extends BaseImMsg {

    @Nullable
    private TeamUpGameFriendsBean teamUpGameFriendsBean;

    public TeamUpFriendsMsg(@NotNull TeamUpGameFriendsBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.teamUpGameFriendsBean = r2;
    }

    public TeamUpFriendsMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final TeamUpGameFriendsBean getTeamUpGameFriendsBean() {
        return this.teamUpGameFriendsBean;
    }

    public final void setTeamUpGameFriendsBean(@Nullable TeamUpGameFriendsBean r1) {
        this.teamUpGameFriendsBean = r1;
    }
}
