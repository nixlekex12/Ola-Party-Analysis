package com.yy.hiyo.component.publicscreen.reply;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.im.cim.CIMProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ReplyDetailData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_data_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Object> dataList;

    @Nullable
    private BaseImMsg enterMsg;

    @KvoFieldAnnotation(name = "kvo_has_more")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_loading_more")
    private boolean loadingMore;

    @Nullable
    private CIMProxy.MessageReference nextAnchor;

    @Nullable
    private BaseImMsg rootMsg;

    @KvoFieldAnnotation(name = "kvo_root_msg_uid")
    private long rootMsgUid;

    @KvoFieldAnnotation(name = "kvo_page_status")
    @NotNull
    private Status status;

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

    public ReplyDetailData() {
        this.dataList = new com.yy.base.event.kvo.list.a(this, "kvo_data_list");
        this.status = Status.ShowData;
        this.hasMore = true;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getDataList() {
        return this.dataList;
    }

    @Nullable
    public final BaseImMsg getEnterMsg() {
        return this.enterMsg;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    @Nullable
    public final CIMProxy.MessageReference getNextAnchor() {
        return this.nextAnchor;
    }

    @Nullable
    public final BaseImMsg getRootMsg() {
        return this.rootMsg;
    }

    public final long getRootMsgUid() {
        return this.rootMsgUid;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public final void init(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "enterMsg");
        this.enterMsg = r2;
    }

    public final void reset() {
        this.enterMsg = null;
        this.rootMsg = null;
        setRootMsgUid(0);
        this.nextAnchor = null;
        this.dataList.clear();
    }

    public final void setDataList(@NotNull com.yy.base.event.kvo.list.a<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dataList = r2;
    }

    public final void setEnterMsg(@Nullable BaseImMsg r1) {
        this.enterMsg = r1;
    }

    public final void setHasMore(boolean r2) {
        setValue("kvo_has_more", Boolean.valueOf(r2));
    }

    public final void setLoadingMore(boolean r2) {
        setValue("kvo_loading_more", Boolean.valueOf(r2));
    }

    public final void setNextAnchor(@Nullable CIMProxy.MessageReference r1) {
        this.nextAnchor = r1;
    }

    public final void setRootMsg(@Nullable BaseImMsg r1) {
        this.rootMsg = r1;
    }

    public final void setRootMsgUid(long r1) {
        setValue("kvo_root_msg_uid", Long.valueOf(r1));
    }

    public final void setStatus(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_page_status", r2);
    }
}
