package com.yy.hiyo.moduleloader;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.w;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class o implements w {
    public o() {
    }

    public static /* synthetic */ void b(w.a r0, com.yy.hiyo.bbs.base.bean.b r1) {
        c(r0, r1);
    }

    private static /* synthetic */ void c(w.a r0, com.yy.hiyo.bbs.base.bean.b r1) {
        if (r1 == null) goto L5;
        r0.a(r1.h());
        return;
    }

    @Override // com.yy.appbase.service.w
    public void JF(int r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(xH().p("function_id", "picture_send_click").p("num", "" + r4).p("picture_send_enter", r5));
    }

    @Override // com.yy.appbase.service.w
    public void e7(final w.a r3) {
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).mc(new n(r3), true);
    }

    @Override // com.yy.appbase.service.w
    public com.yy.yylite.commonbase.hiido.a xH() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        String r1 = com.yy.base.env.l.z();
        if (p1.G(r1) == false) goto L11;
        c0 r2 = ServiceManagerProxy.d();
        Objects.requireNonNull(r2);
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) r2.U(com.yy.hiyo.channel.base.l.class)).tm(r1);
        int r4 = -1;
        if (r3 == null) goto L9;
        r4 = r3.t3().d4();
        ChannelPluginData r5 = r3.R2().yf();
        if (r5 == null) goto L9;
        String r6 = r5.getPluginId();
    L10:
        r0.d("20028823").p("room_id", r1).p("user_role", r4 + "").p("gid", r6);
    L12:
        return r0;
    L9:
        r6 = "";
        goto L10
    L11:
        r0.d("20028823");
        goto L12
    }
}
