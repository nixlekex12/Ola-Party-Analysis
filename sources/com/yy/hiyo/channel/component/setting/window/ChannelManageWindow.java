package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.page.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelManageWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final t a;

    public ChannelManageWindow(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.controller.m r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "ChannelManageWindow");
        t r0 = new t(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @NotNull
    public final t getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
