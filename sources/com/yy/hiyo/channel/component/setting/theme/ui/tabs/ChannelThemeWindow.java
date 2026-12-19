package com.yy.hiyo.channel.component.setting.theme.ui.tabs;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.theme.ChannelThemeController;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelThemeWindow extends DefaultWindow {

    @Nullable
    private ChannelThemeViewPager a;

    public ChannelThemeWindow(@NotNull Context r2, @NotNull ChannelThemeController r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "ChannelTheme");
        this.a = new ChannelThemeViewPager(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        ChannelThemeViewPager r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.C3();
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
        return false;
    }
}
