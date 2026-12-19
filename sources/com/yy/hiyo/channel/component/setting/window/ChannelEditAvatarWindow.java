package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelEditAvatarController;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelEditAvatarWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final kotlin.j a;

    public ChannelEditAvatarWindow(@NotNull final Context r3, @NotNull final ChannelEditAvatarController r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r3, r4, "ChannelEditAvatarWindow");
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new ChannelEditAvatarWindow$mPage$2(r3, r4, r5));
        getBarLayer().addView(getMPage());
    }

    private final com.yy.hiyo.channel.component.setting.page.h getMPage() {
        return (com.yy.hiyo.channel.component.setting.page.h) this.a.getValue();
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.page.h getPage() {
        return getMPage();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
