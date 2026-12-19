package com.yy.hiyo.channel.service.entered;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Map<String, ChannelDetailInfo> b = null;

    static {
        a = new a();
        b = new LinkedHashMap();
    }

    private a() {
    }

    @Nullable
    public final ChannelDetailInfo a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        monitor-enter(this);
        ChannelDetailInfo r3 = b.get(r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public final void b(@NotNull String r2, @NotNull ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "detail");
        monitor-enter(this);
        b.put(r2, r3);     // Catch: Throwable -> L7
        Unit r4 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
