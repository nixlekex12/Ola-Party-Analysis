package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TeamUpGameData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_completed_fetch_team_up_card_list")
    private boolean completedFetchCardList;

    @KvoFieldAnnotation(name = "kvo_team_up_card_finish")
    @NotNull
    private FinishTeamUpCardMsg finishTeamUpCardMsg;

    @NotNull
    private Map<String, String> gameConfigBgMap;

    @NotNull
    private Map<String, List<a2>> gameConfigMap;

    @KvoFieldAnnotation(name = "kvo_team_up_game_card_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> gameInfoList;

    @NotNull
    private final Map<Long, List<TeamUpGameInfoBean>> gameInfoMap;

    @KvoFieldAnnotation(name = "kvo_get_game_match_gid")
    @NotNull
    private String matchConfigGid;

    @NotNull
    private Map<String, List<a2>> matchConfigMap;

    @KvoFieldAnnotation(name = "kvo_team_up_match_status")
    private boolean matchGidStatus;

    @KvoFieldAnnotation(name = "kvo_match_game_info_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> matchInfoList;

    @NotNull
    private Map<String, Boolean> matchStatusMap;

    @KvoFieldAnnotation(name = "kvo_select_team_up_game_gid")
    @NotNull
    private String selectGid;

    @NotNull
    private final Map<String, TeamUpCardItemList> teamUpCardMap;

    @NotNull
    private final Map<String, TeamUpSeatConfig> teamUpSeatConfig;

    @NotNull
    private final Map<Long, TeamUpGidRank> userRankMap;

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

    public TeamUpGameData() {
        this.selectGid = "";
        this.gameConfigMap = new LinkedHashMap();
        this.gameConfigBgMap = new LinkedHashMap();
        this.gameInfoList = new com.yy.base.event.kvo.list.a(this, "kvo_team_up_game_card_list");
        this.gameInfoMap = new LinkedHashMap();
        this.matchConfigGid = "";
        this.matchConfigMap = new LinkedHashMap();
        this.matchInfoList = new com.yy.base.event.kvo.list.a(this, "kvo_match_game_info_list");
        this.matchStatusMap = new LinkedHashMap();
        this.userRankMap = new LinkedHashMap();
        this.teamUpSeatConfig = new LinkedHashMap();
        this.teamUpCardMap = new LinkedHashMap();
        this.finishTeamUpCardMsg = new FinishTeamUpCardMsg();
    }

    public final boolean getCompletedFetchCardList() {
        return this.completedFetchCardList;
    }

    @NotNull
    public final FinishTeamUpCardMsg getFinishTeamUpCardMsg() {
        return this.finishTeamUpCardMsg;
    }

    @NotNull
    public final Map<String, String> getGameConfigBgMap() {
        return this.gameConfigBgMap;
    }

    @NotNull
    public final Map<String, List<a2>> getGameConfigMap() {
        return this.gameConfigMap;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> getGameInfoList() {
        return this.gameInfoList;
    }

    @NotNull
    public final Map<Long, List<TeamUpGameInfoBean>> getGameInfoMap() {
        return this.gameInfoMap;
    }

    @NotNull
    public final String getMatchConfigGid() {
        return this.matchConfigGid;
    }

    @NotNull
    public final Map<String, List<a2>> getMatchConfigMap() {
        return this.matchConfigMap;
    }

    public final boolean getMatchGidStatus() {
        return this.matchGidStatus;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> getMatchInfoList() {
        return this.matchInfoList;
    }

    @NotNull
    public final Map<String, Boolean> getMatchStatusMap() {
        return this.matchStatusMap;
    }

    @NotNull
    public final String getSelectGid() {
        return this.selectGid;
    }

    @NotNull
    public final Map<String, TeamUpCardItemList> getTeamUpCardMap() {
        return this.teamUpCardMap;
    }

    @NotNull
    public final Map<String, TeamUpSeatConfig> getTeamUpSeatConfig() {
        return this.teamUpSeatConfig;
    }

    @NotNull
    public final Map<Long, TeamUpGidRank> getUserRankMap() {
        return this.userRankMap;
    }

    public final void setCompletedFetchCardList(boolean r2) {
        setValue("kvo_completed_fetch_team_up_card_list", Boolean.valueOf(r2));
    }

    public final void setFinishTeamUpCardMsg(@NotNull FinishTeamUpCardMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_team_up_card_finish", r2);
    }

    public final void setGameConfigBgMap(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameConfigBgMap = r2;
    }

    public final void setGameConfigMap(@NotNull Map<String, List<a2>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameConfigMap = r2;
    }

    public final void setMatchConfigGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchConfigGid = r2;
    }

    public final void setMatchConfigMap(@NotNull Map<String, List<a2>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchConfigMap = r2;
    }

    public final void setMatchGidStatus(boolean r1) {
        this.matchGidStatus = r1;
    }

    public final void setMatchStatusMap(@NotNull Map<String, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchStatusMap = r2;
    }

    public final void setSelectGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.selectGid = r2;
    }
}
