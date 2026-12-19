package com.yy.hiyo.channel.component.invite.friendV2.recent;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ShareRecentPlayerData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "hasMore")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "recentItemDataList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> recentItemDataList;
    private long recentItemDataListOffset;
    private long recentItemDataListTotal;
    private long recentItemDataSnapshot;

    @KvoFieldAnnotation(name = "requestStatus")
    @NotNull
    private RequestStatus requestStatus;

    public static final enum RequestStatus extends Enum<RequestStatus> {
        private static final /* synthetic */ RequestStatus[] $VALUES = null;
        public static final RequestStatus IDLE = null;
        public static final RequestStatus LOADING_MORE = null;
        public static final RequestStatus REFRESHING = null;
        public static final RequestStatus REFRESHING_ERROR = null;

        private static final /* synthetic */ RequestStatus[] $values() {
            return new RequestStatus[]{IDLE, REFRESHING, LOADING_MORE, REFRESHING_ERROR};
        }

        static {
            IDLE = new RequestStatus("IDLE", 0);
            REFRESHING = new RequestStatus("REFRESHING", 1);
            LOADING_MORE = new RequestStatus("LOADING_MORE", 2);
            REFRESHING_ERROR = new RequestStatus("REFRESHING_ERROR", 3);
            $VALUES = $values();
        }

        private RequestStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static RequestStatus valueOf(String r1) {
            return (RequestStatus) Enum.valueOf(RequestStatus.class, r1);
        }

        public static RequestStatus[] values() {
            return (RequestStatus[]) $VALUES.clone();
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

    public ShareRecentPlayerData() {
        this.recentItemDataList = new com.yy.base.event.kvo.list.a(this, "recentItemDataList");
        this.hasMore = true;
        this.requestStatus = RequestStatus.IDLE;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getRecentItemDataList() {
        return this.recentItemDataList;
    }

    public final long getRecentItemDataListOffset() {
        return this.recentItemDataListOffset;
    }

    public final long getRecentItemDataListTotal() {
        return this.recentItemDataListTotal;
    }

    public final long getRecentItemDataSnapshot() {
        return this.recentItemDataSnapshot;
    }

    @NotNull
    public final RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void setHasMore(boolean r2) {
        setValue("hasMore", Boolean.valueOf(r2));
    }

    public final void setRecentItemDataListOffset(long r1) {
        this.recentItemDataListOffset = r1;
    }

    public final void setRecentItemDataListTotal(long r1) {
        this.recentItemDataListTotal = r1;
    }

    public final void setRecentItemDataSnapshot(long r1) {
        this.recentItemDataSnapshot = r1;
    }

    public final void setRequestStatus(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("requestStatus", r2);
    }
}
