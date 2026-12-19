package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameLobbyResultMsg extends BaseImMsg {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String gid;

    @NotNull
    private ArrayList<Long> loserUidList;

    @KvoFieldAnnotation(name = "matchState")
    private int matchState;

    @Nullable
    private ArrayList<Long> matchUidList;

    @KvoFieldAnnotation(name = "otherHeader")
    @NotNull
    private String otherHeader;

    @KvoFieldAnnotation(name = "selfHeader")
    @NotNull
    private String selfHeader;

    @Nullable
    private String teamId;

    @KvoFieldAnnotation(name = "windUidList")
    @NotNull
    private ArrayList<Long> windUidList;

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

    public GameLobbyResultMsg() {
        this.gid = "";
        this.matchState = 5;
        this.teamId = "";
        this.matchUidList = new ArrayList();
        this.windUidList = new ArrayList();
        this.loserUidList = new ArrayList();
        this.otherHeader = "";
        this.selfHeader = "";
    }

    public GameLobbyResultMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.gid = "";
        this.matchState = 5;
        this.teamId = "";
        this.matchUidList = new ArrayList();
        this.windUidList = new ArrayList();
        this.loserUidList = new ArrayList();
        this.otherHeader = "";
        this.selfHeader = "";
    }

    @Nullable
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final ArrayList<Long> getLoserUidList() {
        return this.loserUidList;
    }

    public final int getMatchState() {
        return this.matchState;
    }

    @Nullable
    public final ArrayList<Long> getMatchUidList() {
        return this.matchUidList;
    }

    @NotNull
    public final String getOtherHeader() {
        return this.otherHeader;
    }

    @NotNull
    public final String getSelfHeader() {
        return this.selfHeader;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    @Nullable
    public final String getTeamId() {
        return this.teamId;
    }

    @NotNull
    public final ArrayList<Long> getWindUidList() {
        return this.windUidList;
    }

    public final void setGid(@Nullable String r1) {
        this.gid = r1;
    }

    public final void setLoserUidList(@NotNull ArrayList<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.loserUidList = r2;
    }

    public final void setMatchState(int r2) {
        setValue("matchState", Integer.valueOf(r2));
    }

    public final void setMatchUidList(@Nullable ArrayList<Long> r1) {
        this.matchUidList = r1;
    }

    public final void setOtherHeader(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("otherHeader", r2);
    }

    public final void setSelfHeader(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("selfHeader", r2);
    }

    public final void setTeamId(@Nullable String r1) {
        this.teamId = r1;
    }

    public final void setWindUidList(@NotNull ArrayList<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("windUidList", r2);
    }
}
