package com.yy.hiyo.channel.component.channellist;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DrawerContext extends PageMvpContext {

    @NotNull
    private final String l;

    public DrawerContext(@NotNull String r2, @NotNull FragmentActivity r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, "FTVoiceRoom.Drawer");
        this.l = r2;
    }

    @NotNull
    public final String g() {
        return this.l;
    }
}
