package com.yy.hiyo.mixmodule.toast;

import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.ui.toast.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k {
    private a a;

    public d(m r1) {
        super(r1);
    }

    private void tO(boolean r3, float r4) {
        a r0 = this.a;
        if (r0 != null) goto L5;
        a r1 = new a(this.mContext);
        this.a = r1;
        r1.i(r3);
        int r5 = x0.d(R.dimen.global_bottom_toast_left_margin);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -2);
        r2.gravity = 1;
        r2.leftMargin = r5;
        r2.rightMargin = r5;
        r2.topMargin = (int) r4;
        this.a.e().setLayoutParams(r2);
        this.mWindowMgr.a(this.a.e());
        return;
    L5:
        r0.i(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        Object r4 = r3.b;
        if (r0 == com.yy.appbase.notify.a.o) goto L5;
        return;
    L5:
        if ((r4 instanceof g) == false) goto L9;
        g r5 = (g) r4;
        tO(r5.f, r5.e);
        this.a.k(r5);
        return;
    }
}
