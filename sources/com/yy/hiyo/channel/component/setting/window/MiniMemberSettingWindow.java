package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelMiniSettingController;
import com.yy.hiyo.channel.component.setting.page.p2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MiniMemberSettingWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final p2 a;

    public MiniMemberSettingWindow(@NotNull Context r2, @NotNull ChannelMiniSettingController r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controllerChannel");
        super(r2, r3, "MiniMemberSettingWindow");
        p2 r0 = new p2(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @NotNull
    public final p2 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
