package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class q1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public q1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r2 = r0.optJSONObject("notify");
        com.yy.base.logger.m.l("MsgInnerTagAdmin", "parseMsg %s", new Object[]{r2.toString()});
        r1.k(r2.toString()).j(r7.l()).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).E(42).l(17).K0(r7.b());
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).JN(null);
        return r1;
    }
}
