package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelInviteListController;
import com.yy.hiyo.channel.component.setting.page.z3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelInviteListWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @Nullable
    private z3 a;

    public ChannelInviteListWindow(@NotNull Context r2, @NotNull ChannelInviteListController r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "ChannelInviteListWindow");
        this.a = new z3(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        z3 r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getOffsetView();
    }

    @Nullable
    public final z3 getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
