package com.yy.hiyo.channel.cbase.context;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.q;

/* JADX INFO: loaded from: classes6.dex */
public class f extends com.yy.hiyo.mvp.base.b<q> {
    private String h;
    private String i;
    private boolean j;

    public f(String r3) {
        this.h = "Channel_Notify";
        this.i = r3;
        this.h += r3;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.channel.srv.mgr";
    }

    @Override // com.yy.hiyo.mvp.base.b
    public /* bridge */ /* synthetic */ boolean i(q r1) {
        return j(r1);
    }

    public boolean j(q r1) {
        return !this.j;
    }

    public void k(@NonNull q r5) {
        if (this.j == true) goto L5;
        m.l(this.h, "onNotify %d", new Object[]{Integer.valueOf(r5.b)});
    L6:
        super.u(r5);
        return;
    L5:
        m.l(this.h, "onNotify %d, but isDestroyed", new Object[]{Integer.valueOf(r5.b)});
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.b, com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
        k((q) r1);
    }
}
