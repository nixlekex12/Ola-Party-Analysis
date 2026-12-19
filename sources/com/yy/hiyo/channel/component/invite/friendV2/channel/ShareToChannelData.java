package com.yy.hiyo.channel.component.invite.friendV2.channel;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ShareToChannelData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "channelItemList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<e> channelItemList;

    @KvoFieldAnnotation(name = "requestStatus")
    @NotNull
    private RequestStatus requestStatus;

    public static final enum RequestStatus extends Enum<RequestStatus> {
        private static final /* synthetic */ RequestStatus[] $VALUES = null;
        public static final RequestStatus ERROR = null;
        public static final RequestStatus IDLE = null;
        public static final RequestStatus LOADING = null;

        private static final /* synthetic */ RequestStatus[] $values() {
            return new RequestStatus[]{IDLE, LOADING, ERROR};
        }

        static {
            IDLE = new RequestStatus("IDLE", 0);
            LOADING = new RequestStatus("LOADING", 1);
            ERROR = new RequestStatus("ERROR", 2);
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

    public ShareToChannelData() {
        this.channelItemList = new com.yy.base.event.kvo.list.a(this, "channelItemList");
        this.requestStatus = RequestStatus.IDLE;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<e> getChannelItemList() {
        return this.channelItemList;
    }

    @NotNull
    public final RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void setRequestStatus(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("requestStatus", r2);
    }
}
