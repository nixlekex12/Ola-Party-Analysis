package com.yy.hiyo.teamup.list.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpPlayerModuleData extends e {

    @NotNull
    public static final a Companion = null;
    private long currLimit;
    private long currOffset;
    private long currSnap;

    @KvoFieldAnnotation(name = "kvo_data_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Object> dataList;

    @NotNull
    private TeamUpFilter filter;

    @KvoFieldAnnotation(name = "kvo_has_more")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_loading_more")
    private boolean loadingMore;

    @KvoFieldAnnotation(name = "kvo_page_status")
    @NotNull
    private Status status;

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

    public TeamUpPlayerModuleData() {
        this.currLimit = 20;
        this.dataList = new com.yy.base.event.kvo.list.a(this, "kvo_data_list");
        this.status = Status.ShowData;
        this.hasMore = true;
        this.totalChannels = new ArrayList();
        TeamUpFilter r0 = new TeamUpFilter();
        r0.setSource(TeamUpFilter.Source.PLAYER_PAGE);
        this.filter = r0;
    }

    public final long getCurrLimit() {
        return this.currLimit;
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

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> getTotalChannels() {
        return this.totalChannels;
    }

    public final void reset() {
        this.currOffset = 0;
        this.currSnap = 0;
        this.currLimit = 20;
        this.dataList.clear();
        setStatus(Status.ShowData);
        setHasMore(true);
        this.totalChannels.clear();
        this.filter.reset();
    }

    public final void setCurrLimit(long r1) {
        this.currLimit = r1;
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

    public final void setHasMore(boolean r2) {
        setValue("kvo_has_more", Boolean.valueOf(r2));
    }

    public final void setLoadingMore(boolean r2) {
        setValue("kvo_loading_more", Boolean.valueOf(r2));
    }

    public final void setStatus(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_page_status", r2);
    }
}
