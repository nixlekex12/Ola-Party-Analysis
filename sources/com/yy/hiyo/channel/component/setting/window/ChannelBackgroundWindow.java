package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.page.ChannelBackgroundPageA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelBackgroundWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.page.b a;

    public ChannelBackgroundWindow(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.controller.e r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "ChannelBackground");
        ChannelBackgroundPageA r0 = new ChannelBackgroundPageA(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a.getTitleBar();
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.page.b getPage() {
        return this.a;
    }

    public final void i1() {
        this.a.i1();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isNeedHideNavigationBar() {
        if (Build.VERSION.SDK_INT == 27) goto L5;
    L7:
        return false;
    L5:
        if (Build.MODEL.equals("Redmi Note 5") == false) goto L7;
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
