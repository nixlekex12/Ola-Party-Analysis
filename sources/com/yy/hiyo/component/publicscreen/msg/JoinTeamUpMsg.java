package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class JoinTeamUpMsg extends BaseImMsg {

    @Nullable
    private TeamUpInfoBean teamUpInfoBean;

    public JoinTeamUpMsg(@NotNull TeamUpInfoBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.teamUpInfoBean = r2;
    }

    public JoinTeamUpMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final TeamUpInfoBean getTeamUpInfoBean() {
        return this.teamUpInfoBean;
    }

    public final void setTeamUpInfoBean(@Nullable TeamUpInfoBean r1) {
        this.teamUpInfoBean = r1;
    }
}
