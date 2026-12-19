package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GameLobbyMatchMsg extends BaseImMsg {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String desc;

    @Nullable
    private Integer gameMode;

    @NotNull
    private String gid;

    @KvoFieldAnnotation(name = "matchState")
    private int matchState;

    @KvoFieldAnnotation(name = "matchUserList")
    @Nullable
    private ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> matchUserList;

    @Nullable
    private ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> matchUserMultiList;
    private long ownerUid;

    @NotNull
    private String teamId;
    private int winCount;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public GameLobbyMatchMsg() {
        this.teamId = "";
        this.gid = "";
        this.desc = "";
        this.winCount = -1;
        this.matchState = 1;
        this.matchUserList = new ArrayList();
        this.matchUserMultiList = new ArrayList();
        this.gameMode = 1;
    }

    public GameLobbyMatchMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.teamId = "";
        this.gid = "";
        this.desc = "";
        this.winCount = -1;
        this.matchState = 1;
        this.matchUserList = new ArrayList();
        this.matchUserMultiList = new ArrayList();
        this.gameMode = 1;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final Integer getGameMode() {
        return this.gameMode;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final int getMatchState() {
        return this.matchState;
    }

    @Nullable
    public final ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> getMatchUserList() {
        return this.matchUserList;
    }

    @Nullable
    public final ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> getMatchUserMultiList() {
        return this.matchUserMultiList;
    }

    public final long getOwnerUid() {
        return this.ownerUid;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        i r2 = (i) r0.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(this.gid);
    L8:
        if (r3 == null) goto L11;
        r1 = r3.getGname();
    L11:
        return GameInviteMsg.parseGameSessionTips(r1);
    L7:
        r3 = null;
        goto L8
    }

    @NotNull
    public final String getTeamId() {
        return this.teamId;
    }

    public final int getWinCount() {
        return this.winCount;
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    public final void setGameMode(@Nullable Integer r1) {
        this.gameMode = r1;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setMatchState(int r2) {
        setValue("matchState", Integer.valueOf(r2));
    }

    public final void setMatchUserList(@Nullable ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> r2) {
        setValue("matchUserList", r2);
    }

    public final void setMatchUserMultiList(@Nullable ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> r1) {
        this.matchUserMultiList = r1;
    }

    public final void setOwnerUid(long r1) {
        this.ownerUid = r1;
    }

    public final void setTeamId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamId = r2;
    }

    public final void setWinCount(int r1) {
        this.winCount = r1;
    }
}
