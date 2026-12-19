package com.yy.hiyo.module.setting.main;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes8.dex */
public class SettingWindow extends DefaultWindow {
    private e a;

    public SettingWindow(Context r2, b r3) {
        super(r2, r3, "Setting");
        this.a = new e(r2, r3);
        getBaseLayer().addView(this.a);
        setEnableSwipeGesture(true);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        if (getPager() != null) goto L6;
        return null;
    L6:
        return getPager().getOffsetView();
    }

    public e getPager() {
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

    public void setPrivacyRedPoint(int r2) {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.setPrivacyRedPoint(r2);
        return;
    }
}
