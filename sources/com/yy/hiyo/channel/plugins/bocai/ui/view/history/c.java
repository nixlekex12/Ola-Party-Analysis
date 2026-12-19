package com.yy.hiyo.channel.plugins.bocai.ui.view.history;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c implements d {
    private b a;
    private com.yy.hiyo.channel.cbase.context.c b;

    public c(com.yy.hiyo.channel.cbase.context.c r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.history.d
    public void a(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2, String r3) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.history.d
    public void b(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2, String r3, b.c r4) {
        b r0 = new b(r3, r2);
        this.a = r0;
        r0.d(r4);
        this.b.getDialogLinkManager().x(this.a);
    }
}
