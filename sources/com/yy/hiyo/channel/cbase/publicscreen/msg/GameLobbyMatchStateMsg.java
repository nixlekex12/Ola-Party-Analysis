package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GameLobbyMatchStateMsg extends BaseImMsg {
    private int matchState;

    @Nullable
    private ArrayList<Long> matchUidList;

    @NotNull
    private String teamId;

    public GameLobbyMatchStateMsg() {
        this.teamId = "";
        this.matchState = 1;
        this.matchUidList = new ArrayList();
    }

    public GameLobbyMatchStateMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.teamId = "";
        this.matchState = 1;
        this.matchUidList = new ArrayList();
        setValid(false);
    }

    public final int getMatchState() {
        return this.matchState;
    }

    @Nullable
    public final ArrayList<Long> getMatchUidList() {
        return this.matchUidList;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @NotNull
    public final String getTeamId() {
        return this.teamId;
    }

    public final void setMatchState(int r1) {
        this.matchState = r1;
    }

    public final void setMatchUidList(@Nullable ArrayList<Long> r1) {
        this.matchUidList = r1;
    }

    public final void setTeamId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamId = r2;
    }
}
