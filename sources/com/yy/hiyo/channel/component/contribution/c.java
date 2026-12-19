package com.yy.hiyo.channel.component.contribution;

import com.yy.base.utils.p1;
import common.Header;
import net.ihago.money.api.contribrank.ContribNotify;

/* JADX INFO: loaded from: classes6.dex */
public class c extends com.yy.hiyo.mvp.base.b<ContribNotify> {
    private String h;

    public c() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.money.api.contribrank1";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(ContribNotify r1) {
        return j(r1);
    }

    protected boolean j(ContribNotify r2) {
        if (r2 == null) goto L8;
        Header r3 = r2.header;
        if (r3 != null) goto L7;
        return false;
    L7:
        return p1.k(this.h, r3.roomid);
    L8:
        return false;
    }

    public void k(String r1) {
        this.h = r1;
    }
}
