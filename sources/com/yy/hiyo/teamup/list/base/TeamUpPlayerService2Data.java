package com.yy.hiyo.teamup.list.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpPlayerService2Data extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "filterData")
    @NotNull
    private TeamUpFilter filterData;

    @KvoFieldAnnotation(name = "playerList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<GangUpPlayer> playerList;
    private long playerListCurOffset;
    private long playerListCurSnapshot;

    @KvoFieldAnnotation(name = "playerListHasMore")
    private boolean playerListHasMore;

    @KvoFieldAnnotation(name = "playerListRefreshingState")
    @NotNull
    private RefreshingState playerListRefreshingState;

    @KvoFieldAnnotation(name = "titleBarShowEditGameProfileBtn")
    private boolean titleBarShowEditGameProfileBtn;

    public static final enum RefreshingState extends Enum<RefreshingState> {
        private static final /* synthetic */ RefreshingState[] $VALUES = null;
        public static final RefreshingState ERROR = null;
        public static final RefreshingState LOADING = null;
        public static final RefreshingState LOADING_MORE = null;
        public static final RefreshingState NONE = null;

        private static final /* synthetic */ RefreshingState[] $values() {
            return new RefreshingState[]{NONE, LOADING, LOADING_MORE, ERROR};
        }

        static {
            NONE = new RefreshingState("NONE", 0);
            LOADING = new RefreshingState("LOADING", 1);
            LOADING_MORE = new RefreshingState("LOADING_MORE", 2);
            ERROR = new RefreshingState("ERROR", 3);
            $VALUES = $values();
        }

        private RefreshingState(String r1, int r2) {
            super(r1, r2);
        }

        public static RefreshingState valueOf(String r1) {
            return (RefreshingState) Enum.valueOf(RefreshingState.class, r1);
        }

        public static RefreshingState[] values() {
            return (RefreshingState[]) $VALUES.clone();
        }
    }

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

    public TeamUpPlayerService2Data() {
        this.playerListRefreshingState = RefreshingState.NONE;
        this.playerList = new com.yy.base.event.kvo.list.a(this, "playerList");
        TeamUpFilter r0 = new TeamUpFilter();
        r0.setSource(TeamUpFilter.Source.PLAYER_PAGE_2);
        this.filterData = r0;
    }

    @NotNull
    public final TeamUpFilter getFilterData() {
        return this.filterData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<GangUpPlayer> getPlayerList() {
        return this.playerList;
    }

    public final long getPlayerListCurOffset() {
        return this.playerListCurOffset;
    }

    public final long getPlayerListCurSnapshot() {
        return this.playerListCurSnapshot;
    }

    public final boolean getPlayerListHasMore() {
        return this.playerListHasMore;
    }

    @NotNull
    public final RefreshingState getPlayerListRefreshingState() {
        return this.playerListRefreshingState;
    }

    public final boolean getTitleBarShowEditGameProfileBtn() {
        return this.titleBarShowEditGameProfileBtn;
    }

    public final void setFilterData(@NotNull TeamUpFilter r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.filterData = r2;
    }

    public final void setPlayerListCurOffset(long r1) {
        this.playerListCurOffset = r1;
    }

    public final void setPlayerListCurSnapshot(long r1) {
        this.playerListCurSnapshot = r1;
    }

    public final void setPlayerListHasMore(boolean r2) {
        setValue("playerListHasMore", Boolean.valueOf(r2));
    }

    public final void setPlayerListRefreshingState(@NotNull RefreshingState r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("playerListRefreshingState", r2);
    }

    public final void setTitleBarShowEditGameProfileBtn(boolean r2) {
        setValue("titleBarShowEditGameProfileBtn", Boolean.valueOf(r2));
    }
}
