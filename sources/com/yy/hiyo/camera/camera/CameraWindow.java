package com.yy.hiyo.camera.camera;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;

/* JADX INFO: loaded from: classes6.dex */
public class CameraWindow extends DefaultWindow implements com.yy.appbase.room.b {
    private AbsCameraPage a;
    private e b;

    public CameraWindow(Context r5, d r6) {
        super(r5, r6, "Camera");
        if (r6.OO() != 1) goto L5;
        boolean r0 = true;
    L6:
        e r3 = new e(r6, r0);
        this.b = r3;
        r6.lP(r3);
        if (r6.MO() != 4) goto L10;
        AbsCameraPage r7 = new b0(r5, this.b);
    L9:
        this.a = r7;
        this.b.s(this.a);
        com.yy.base.logger.m.l("CameraWindow", "photo upload %s", new Object[]{Boolean.valueOf(r0)});
        getBaseLayer().addView(this.a);
        return;
    L10:
        if (r0 == false) goto L12;
        r7 = new v(r5, this.b);
        goto L9
    L12:
        r7 = new u(r5, this.b);
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarBackgroundColor() {
        return StatusBarManager.COLOR_TRANSLUCENT;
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
