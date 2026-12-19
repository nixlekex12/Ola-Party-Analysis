package com.yy.hiyo.im.session.base.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomKtvInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String channelId;

    @KvoFieldAnnotation(name = "kvo_room_ktv_info")
    @NotNull
    private KtvInfo ktvInfo;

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

    public RoomKtvInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.channelId = r2;
        this.ktvInfo = new KtvInfo();
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final KtvInfo getKtvInfo() {
        return this.ktvInfo;
    }

    public final void setKtvInfo(@NotNull KtvInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_room_ktv_info", r2);
    }
}
