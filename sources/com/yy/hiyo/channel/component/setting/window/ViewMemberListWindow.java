package com.yy.hiyo.channel.component.setting.window;

import android.annotation.SuppressLint;
import android.content.Context;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.callback.s;
import com.yy.hiyo.channel.component.setting.callback.y;
import com.yy.hiyo.channel.component.setting.controller.ChannelMemberListController;
import com.yy.hiyo.channel.component.setting.page.z3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class ViewMemberListWindow extends DefaultWindow implements com.yy.appbase.room.b, y {

    @NotNull
    private z3 a;

    public ViewMemberListWindow(@NotNull Context r3, @NotNull ChannelMemberListController r4, @NotNull s r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "mController");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r3, r4, AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER, "ViewGroupMemberList");
        this.a = new z3(r3, r5);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.y
    @NotNull
    public z3 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
