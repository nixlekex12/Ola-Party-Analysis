package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamUpGameCardMsg extends BaseImMsg {

    @Nullable
    private TeamUpGameInfoBean teamUpInfoBean;

    public TeamUpGameCardMsg(@NotNull TeamUpGameInfoBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.teamUpInfoBean = r2;
    }

    public TeamUpGameCardMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final TeamUpGameInfoBean getTeamUpInfoBean() {
        return this.teamUpInfoBean;
    }

    public final void setTeamUpInfoBean(@Nullable TeamUpGameInfoBean r1) {
        this.teamUpInfoBean = r1;
    }
}
