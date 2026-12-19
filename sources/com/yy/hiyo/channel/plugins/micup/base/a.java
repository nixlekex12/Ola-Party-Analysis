package com.yy.hiyo.channel.plugins.micup.base;

import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.plugins.micup.interfaces.c;
import com.yy.hiyo.channel.plugins.micup.interfaces.j;

/* JADX INFO: loaded from: classes7.dex */
public class a implements c {
    private c0 a;
    private FragmentActivity b;
    private RoomData c;
    private com.yy.hiyo.channel.plugins.micup.bean.c d;
    private h f;
    protected j g;
    private com.yy.hiyo.mvp.base.h h;
    private int i;

    public a(RoomData r1, com.yy.hiyo.channel.plugins.micup.bean.c r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void a(int r3) {
        if (r3 != 1) goto L5;
        int r1 = 2;
    L6:
        this.i = r1;
        m.l("BaseComponent", "onDestroy code:%d", new Object[]{Integer.valueOf(r3)});
        return;
    L5:
        r1 = 3;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void e(j r4, com.yy.hiyo.mvp.base.h r5) {
        m.l("BaseComponent", "onCreate", new Object[0]);
        this.g = r4;
        this.h = r5;
        this.i = 1;
        this.a = ServiceManagerProxy.d();
        this.b = (FragmentActivity) r5.getContext();
        this.f = new h(r5.getContext());
    }

    public FragmentActivity o() {
        return this.b;
    }

    public com.yy.hiyo.channel.plugins.micup.bean.c p() {
        return this.d;
    }

    public h q() {
        return this.f;
    }

    public com.yy.hiyo.mvp.base.h r() {
        return this.h;
    }

    public RoomData s() {
        return this.c;
    }
}
