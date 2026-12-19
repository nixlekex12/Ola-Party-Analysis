package com.yy.hiyo.channel.component.invite.online.data;

import com.yy.hiyo.proto.r;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class h extends g {
    private List<com.yy.hiyo.channel.component.invite.base.b> c;

    public h() {
    }

    public h(r.d r1, List<com.yy.hiyo.channel.component.invite.base.b> r2, List<com.yy.hiyo.channel.component.invite.base.b> r3) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
    }

    public List<com.yy.hiyo.channel.component.invite.base.b> c() {
        return this.c;
    }

    public String toString() {
        return "OnlineWithStatusPageData{page=" + this.a + ", partyList=" + this.c + ", onlineList=" + this.b + '}';
    }
}
