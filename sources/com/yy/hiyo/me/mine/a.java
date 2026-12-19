package com.yy.hiyo.me.mine;

import com.yy.framework.core.m;
import com.yy.hiyo.me.drawer.l;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.me.drawer.b {
    public a(m r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.me.drawer.b, com.yy.hiyo.me.drawer.p
    public void RC() {
        super.RC();
        l r0 = this.a;
        if ((r0 instanceof b) == false) goto L6;
        ((b) r0).onPageShow();
        return;
    }

    @Override // com.yy.hiyo.me.drawer.b, com.yy.hiyo.me.drawer.p
    public void Xc() {
        super.Xc();
        l r0 = this.a;
        if ((r0 instanceof b) == false) goto L6;
        ((b) r0).onPageHide();
        return;
    }

    @Override // com.yy.hiyo.me.drawer.b
    public l xO() {
        if (this.a != null) goto L6;
        this.a = new b(this.mContext, this, this.c);
        DO(1);
        FO();
    L6:
        return this.a;
    }
}
