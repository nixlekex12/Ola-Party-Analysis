package com.yy.hiyo.teamup.list.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.teamup.list.bean.FilterTitle;
import com.yy.hiyo.teamup.list.bean.TeamUpActivityBean;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.hiyo.teamup.list.bean.TeamUpFollowBean;
import com.yy.hiyo.teamup.list.bean.TeamUpRecommendRoomBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpListModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_center_activity")
    @NotNull
    private TeamUpActivityBean centerAc;

    @KvoFieldAnnotation(name = "kvo_completed_center_activity_request")
    private boolean completedTaskRequest;
    private long currOffset;
    private long currSnap;

    @KvoFieldAnnotation(name = "kvo_data_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Object> dataList;

    @NotNull
    private TeamUpFilter filter;
    private long followCurrLimit;
    private long followCurrOffset;
    private long followCurrSnap;

    @KvoFieldAnnotation(name = "kvo_follow_has_more")
    private boolean followHasMore;

    @KvoFieldAnnotation(name = "kvo_follow_loading_more")
    private boolean followLoadingMore;

    @KvoFieldAnnotation(name = "kvo_follow_online_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Object> followOnlineList;

    @KvoFieldAnnotation(name = "kvo_follow_page_status")
    @NotNull
    private Status followStatus;

    @KvoFieldAnnotation(name = "kvo_follow_total")
    @NotNull
    private TeamUpFollowBean followTotal;

    @KvoFieldAnnotation(name = "kvo_has_more")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_loading_more")
    private boolean loadingMore;
    private boolean newUser;

    @KvoFieldAnnotation(name = "kvo_recommend_data")
    @NotNull
    private TeamUpRecommendRoomBean recommendRoomData;

    @KvoFieldAnnotation(name = "kvo_page_status")
    @NotNull
    private Status status;

    @Nullable
    private Map<Integer, Object> tabExtraDataMap;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> totalChannels;

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status Error = null;
        public static final Status Loading = null;
        public static final Status NoData = null;
        public static final Status Refresh = null;
        public static final Status ShowData = null;

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Loading, ShowData, Refresh, NoData, Error};
        }

        static {
            Loading = new Status("Loading", 0);
            ShowData = new Status("ShowData", 1);
            Refresh = new Status("Refresh", 2);
            NoData = new Status("NoData", 3);
            Error = new Status("Error", 4);
            $VALUES = $values();
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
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

    public TeamUpListModuleData() {
        this.dataList = new com.yy.base.event.kvo.list.a(this, "kvo_data_list");
        Status r0 = Status.ShowData;
        this.status = r0;
        this.hasMore = true;
        this.totalChannels = new ArrayList();
        this.recommendRoomData = new TeamUpRecommendRoomBean();
        this.followOnlineList = new com.yy.base.event.kvo.list.a(this, "kvo_follow_online_list");
        this.followHasMore = true;
        this.followStatus = r0;
        this.followTotal = new TeamUpFollowBean();
        this.filter = new FilterTitle();
        this.centerAc = new TeamUpActivityBean();
    }

    @NotNull
    public final TeamUpActivityBean getCenterAc() {
        return this.centerAc;
    }

    public final boolean getCompletedTaskRequest() {
        return this.completedTaskRequest;
    }

    public final long getCurrOffset() {
        return this.currOffset;
    }

    public final long getCurrSnap() {
        return this.currSnap;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getDataList() {
        return this.dataList;
    }

    @NotNull
    public final TeamUpFilter getFilter() {
        return this.filter;
    }

    public final long getFollowCurrLimit() {
        return this.followCurrLimit;
    }

    public final long getFollowCurrOffset() {
        return this.followCurrOffset;
    }

    public final long getFollowCurrSnap() {
        return this.followCurrSnap;
    }

    public final boolean getFollowHasMore() {
        return this.followHasMore;
    }

    public final boolean getFollowLoadingMore() {
        return this.followLoadingMore;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getFollowOnlineList() {
        return this.followOnlineList;
    }

    @NotNull
    public final Status getFollowStatus() {
        return this.followStatus;
    }

    @NotNull
    public final TeamUpFollowBean getFollowTotal() {
        return this.followTotal;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    public final boolean getNewUser() {
        return this.newUser;
    }

    @NotNull
    public final TeamUpRecommendRoomBean getRecommendRoomData() {
        return this.recommendRoomData;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final Map<Integer, Object> getTabExtraDataMap() {
        return this.tabExtraDataMap;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> getTotalChannels() {
        return this.totalChannels;
    }

    public final void reset() {
        this.currOffset = 0;
        this.currSnap = 0;
        this.dataList.clear();
        setStatus(Status.ShowData);
        setHasMore(true);
        this.totalChannels.clear();
        this.tabExtraDataMap = null;
        this.filter.reset();
        setCompletedTaskRequest(false);
    }

    public final void resetFollowData() {
        setFollowStatus(Status.ShowData);
        setFollowHasMore(true);
    }

    public final void setCenterAc(@NotNull TeamUpActivityBean r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_center_activity", r2);
    }

    public final void setCompletedTaskRequest(boolean r2) {
        setValue("kvo_completed_center_activity_request", Boolean.valueOf(r2));
    }

    public final void setCurrOffset(long r1) {
        this.currOffset = r1;
    }

    public final void setCurrSnap(long r1) {
        this.currSnap = r1;
    }

    public final void setDataList(@NotNull com.yy.base.event.kvo.list.a<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dataList = r2;
    }

    public final void setFilter(@NotNull TeamUpFilter r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.filter = r2;
    }

    public final void setFollowCurrLimit(long r1) {
        this.followCurrLimit = r1;
    }

    public final void setFollowCurrOffset(long r1) {
        this.followCurrOffset = r1;
    }

    public final void setFollowCurrSnap(long r1) {
        this.followCurrSnap = r1;
    }

    public final void setFollowHasMore(boolean r2) {
        setValue("kvo_follow_has_more", Boolean.valueOf(r2));
    }

    public final void setFollowLoadingMore(boolean r2) {
        setValue("kvo_follow_loading_more", Boolean.valueOf(r2));
    }

    public final void setFollowOnlineList(@NotNull com.yy.base.event.kvo.list.a<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.followOnlineList = r2;
    }

    public final void setFollowStatus(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_follow_page_status", r2);
    }

    public final void setFollowTotal(@NotNull TeamUpFollowBean r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_follow_total", r2);
    }

    public final void setHasMore(boolean r2) {
        setValue("kvo_has_more", Boolean.valueOf(r2));
    }

    public final void setLoadingMore(boolean r2) {
        setValue("kvo_loading_more", Boolean.valueOf(r2));
    }

    public final void setNewUser(boolean r1) {
        this.newUser = r1;
    }

    public final void setRecommendRoomData(@NotNull TeamUpRecommendRoomBean r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_recommend_data", r2);
    }

    public final void setStatus(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_page_status", r2);
    }

    public final void setTabExtraDataMap(@Nullable Map<Integer, Object> r1) {
        this.tabExtraDataMap = r1;
    }
}
