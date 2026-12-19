package com.yy.hiyo.cactivity;

import net.ihago.channel.srv.callact.ReceiveAwardReq;

/* JADX INFO: loaded from: classes6.dex */
public final class OperateServiceKt {
    public static final /* synthetic */ void a(com.yy.hiyo.proto.f r0, com.yy.appbase.callback.b r1) {
        c(r0, r1);
    }

    public static final /* synthetic */ String b(ReceiveAwardReq r0) {
        return d(r0);
    }

    private static final <RES> void c(com.yy.hiyo.proto.f<RES> r1, final com.yy.appbase.callback.b<RES> r2) {
        r1.a(new OperateServiceKt$delegateTo$1(r2)).a(new OperateServiceKt$delegateTo$2(r2));
    }

    private static final String d(ReceiveAwardReq r2) {
        return "ReceiveAwardReq(act_id: " + r2.act_id + ')';
    }
}
