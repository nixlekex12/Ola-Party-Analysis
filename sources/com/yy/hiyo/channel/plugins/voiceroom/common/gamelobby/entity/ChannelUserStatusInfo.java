package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.channel.base.bean.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelUserStatusInfo extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.CHANNEL_ID)
    @Nullable
    private String channelId;

    @KvoFieldAnnotation(name = "entity")
    @Nullable
    private x1 entity;

    @KvoFieldAnnotation(name = "uid")
    private long uid;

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

    public ChannelUserStatusInfo() {
        this(0, null, null, 7, null);
    }

    public ChannelUserStatusInfo(long r1, @Nullable x1 r3, @Nullable String r4) {
        setUid(r1);
        setEntity(r3);
        setChannelId(r4);
    }

    public /* synthetic */ ChannelUserStatusInfo(long r2, x1 r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r5 = null;
    L11:
        this(r2, r4, r5);
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final x1 getEntity() {
        return this.entity;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setChannelId(@Nullable String r2) {
        setValue(RemoteMessageConst.Notification.CHANNEL_ID, r2);
    }

    public final void setEntity(@Nullable x1 r2) {
        setValue("entity", r2);
    }

    public final void setUid(long r1) {
        setValue("uid", Long.valueOf(r1));
    }
}
