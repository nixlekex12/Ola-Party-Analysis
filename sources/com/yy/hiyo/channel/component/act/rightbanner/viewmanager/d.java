package com.yy.hiyo.channel.component.act.rightbanner.viewmanager;

import android.content.Context;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public class d extends a<com.yy.hiyo.channel.component.act.rightbanner.ui.c> {
    private com.yy.hiyo.channel.component.act.rightbanner.ui.c b;

    public d(a.InterfaceC1242a r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.act.rightbanner.ui.d a(Context r1, RoomActivityAction r2) {
        return c(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a
    public void b() {
        com.yy.hiyo.channel.component.act.rightbanner.ui.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.setListener(null);
        this.b = null;
        return;
    }

    public com.yy.hiyo.channel.component.act.rightbanner.ui.c c(Context r2, RoomActivityAction r3) {
        com.yy.hiyo.channel.component.act.rightbanner.ui.c r0 = new com.yy.hiyo.channel.component.act.rightbanner.ui.c(r2);
        this.b = r0;
        r0.setData(r3);
        this.b.setListener(this.a);
        return this.b;
    }
}
