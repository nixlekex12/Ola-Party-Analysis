package com.yy.hiyo.share.panel.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelRecentPageData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private long recentDataListOffset;
    private long recentDataListTotal;
    private long recentDataSnapshot;

    @KvoFieldAnnotation(name = "recentList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.recent.a> recentList;

    @KvoFieldAnnotation(name = "recentListHasMore")
    private boolean recentListHasMore;

    @KvoFieldAnnotation(name = "recentRequestStatus")
    @NotNull
    private RequestStatus recentRequestStatus;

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

    public SharePanelRecentPageData() {
        this.recentList = new com.yy.base.event.kvo.list.a(this, "recentList");
        this.recentRequestStatus = RequestStatus.IDLE;
    }

    public final long getRecentDataListOffset() {
        return this.recentDataListOffset;
    }

    public final long getRecentDataListTotal() {
        return this.recentDataListTotal;
    }

    public final long getRecentDataSnapshot() {
        return this.recentDataSnapshot;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.recent.a> getRecentList() {
        return this.recentList;
    }

    public final boolean getRecentListHasMore() {
        return this.recentListHasMore;
    }

    @NotNull
    public final RequestStatus getRecentRequestStatus() {
        return this.recentRequestStatus;
    }

    public final void setRecentDataListOffset(long r1) {
        this.recentDataListOffset = r1;
    }

    public final void setRecentDataListTotal(long r1) {
        this.recentDataListTotal = r1;
    }

    public final void setRecentDataSnapshot(long r1) {
        this.recentDataSnapshot = r1;
    }

    public final void setRecentListHasMore(boolean r2) {
        setValue("recentListHasMore", Boolean.valueOf(r2));
    }

    public final void setRecentRequestStatus(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("recentRequestStatus", r2);
    }
}
