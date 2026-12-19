package com.yy.hiyo.videorecord.video;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.videorecord.p;

/* JADX INFO: loaded from: classes9.dex */
public class PreVideoViewWindow extends DefaultWindow implements com.yy.appbase.room.b {
    h a;
    private c b;
    h.c c;
    private p d;

    public PreVideoViewWindow(Context r1, g0 r2, c r3, String r4, com.yy.hiyo.videorecord.base.a r5, h.c r6) {
        super(r1, r2, r4);
        this.b = r3;
        this.c = r6;
        xc(r1, r5);
    }

    public PreVideoViewWindow(Context r1, g0 r2, c r3, String r4, com.yy.hiyo.videorecord.base.a r5, h.c r6, p r7) {
        super(r1, r2, r4);
        this.b = r3;
        this.c = r6;
        this.d = r7;
        xc(r1, r5);
    }

    private void xc(Context r3, com.yy.hiyo.videorecord.base.a r4) {
        if (this.d != null) goto L5;
        ViewGroup r0 = getBaseLayer();
        h r5 = uc(r3, r4);
    L6:
        r0.addView(r5);
        return;
    L5:
        r0 = getBaseLayer();
        r5 = wc(r3, r4, this.d);
        goto L6
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public View getNeedOffsetView() {
        h r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getNeedOffsetView();
    L7:
        return super.getNeedOffsetView();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarBackgroundColor() {
        return StatusBarManager.COLOR_TRANSLUCENT;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return true;
    }

    public h uc(Context r4, com.yy.hiyo.videorecord.base.a r5) {
        if (this.a != null) goto L6;
        this.a = new h(r4, r5, this.b, this.c);
    L6:
        return this.a;
    }

    public h wc(Context r8, com.yy.hiyo.videorecord.base.a r9, p r10) {
        if (this.a != null) goto L6;
        this.a = new h(r8, r9, this.b, this.c, r10);
    L6:
        return this.a;
    }
}
