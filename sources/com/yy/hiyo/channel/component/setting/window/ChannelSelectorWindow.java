package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.callback.v;
import com.yy.hiyo.channel.component.setting.controller.ChannelSelectorController;
import com.yy.hiyo.channel.component.setting.page.q1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelSelectorWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final q1 a;

    public ChannelSelectorWindow(@NotNull Context r2, @NotNull ChannelSelectorController r3, @NotNull v r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mController");
        Intrinsics.checkNotNullParameter(r4, "uiCallback");
        super(r2, r3, "GroupSelectorWindow");
        q1 r5 = new q1(r2, r4);
        this.a = r5;
        getBaseLayer().addView(r5);
    }

    @NotNull
    public final q1 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
