package com.yy.hiyo.channel.plugins.pickme.ui;

import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.yy.hiyo.channel.plugins.pickme.seat.PickMeSeatPresenter;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public class v implements com.yy.hiyo.channel.plugins.pickme.ui.base.h {
    private com.yy.hiyo.channel.cbase.context.c a;
    private RelativeLayout b;
    private YYPlaceHolderView c;
    private YYPlaceHolderView d;
    private YYPlaceHolderView e;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.b f;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.d g;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.e h;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.f i;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.j j;

    public v(com.yy.hiyo.channel.cbase.context.c r1, @NonNull RelativeLayout r2, YYPlaceHolderView r3, YYPlaceHolderView r4, YYPlaceHolderView r5) {
        this.b = r2;
        this.a = r1;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.h
    public com.yy.hiyo.channel.plugins.pickme.ui.base.d a() {
        if (this.g != null) goto L6;
        this.g = new u(this.b);
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.h
    public com.yy.hiyo.channel.plugins.pickme.ui.base.j b() {
        if (this.j != null) goto L6;
        this.j = new WaitingEntranceViewManager(this.e);
    L6:
        return this.j;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.h
    public com.yy.hiyo.channel.plugins.pickme.ui.base.b c() {
        if (this.f != null) goto L6;
        this.f = new a(this.c);
    L6:
        return this.f;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.h
    public com.yy.hiyo.channel.plugins.pickme.ui.base.f d() {
        if (this.i != null) goto L6;
        this.i = new StageViewManager(this.d);
    L6:
        return this.i;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.h
    public com.yy.hiyo.channel.plugins.pickme.ui.base.e e() {
        if (this.h != null) goto L6;
        this.h = (com.yy.hiyo.channel.plugins.pickme.ui.base.e) this.a.getPresenter(PickMeSeatPresenter.class);
    L6:
        return this.h;
    }
}
