package com.yy.hiyo.channel.plugins.ktv.publicscreen;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RecommendSongMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final KtvPublicScreenItemAction a;

    public a() {
        this.a = new KtvPublicScreenItemAction();
    }

    @NotNull
    public final RecommendSongMsg a(@NotNull String r8, @NotNull KTVMusicInfo r9, @NotNull CharSequence r10, @NotNull g r11) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r9, "info");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r11, "factory");
        RecommendSongMsg r0 = new RecommendSongMsg();
        r11.g0(r8, 0, r0, 0);
        r0.setInfo(r9);
        r0.setContent(r10);
        return r0;
    }

    @NotNull
    public final KtvPublicScreenItemAction b() {
        return this.a;
    }
}
