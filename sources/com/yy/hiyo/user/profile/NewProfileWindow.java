package com.yy.hiyo.user.profile;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;

/* JADX INFO: loaded from: classes9.dex */
public class NewProfileWindow extends DefaultWindow {
    private h0 a;
    private int b;

    public NewProfileWindow(Context r2, e r3) {
        super(r2, r3, "Profile");
        setBackgroundColor(-1);
        wc(r2, r3);
        setEnableSwipeGesture(true);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public View getNeedOffsetView() {
        h0 r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getNeedOffsetView();
    L7:
        return super.getNeedOffsetView();
    }

    public h0 getPager() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarBackgroundColor() {
        return StatusBarManager.COLOR_TRANSLUCENT;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isEnableSwipeGesture() {
        if (this.b != 15) goto L7;
        return true;
    L7:
        return super.isEnableSwipeGesture();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isSpecialTranslucentEnable() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public void setFrom(int r1) {
        this.b = r1;
    }

    public void uc() {
        this.mWindowInfo.Z(false);
    }

    public void wc(Context r2, e r3) {
        this.a = new h0(r2, r3, this);
        getBaseLayer().addView(this.a);
    }
}
