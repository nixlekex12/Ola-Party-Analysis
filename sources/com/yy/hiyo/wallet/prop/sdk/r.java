package com.yy.hiyo.wallet.prop.sdk;

/* JADX INFO: loaded from: classes9.dex */
class r implements p {
    r() {
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.p
    public void a(com.yy.hiyo.wallet.prop.data.param.d r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r3) {
        if (r2 != null) goto L5;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r3, 10001, "param is null");
        return;
    L5:
        com.yy.hiyo.wallet.prop.buy.proto.param.a r4 = com.yy.hiyo.wallet.prop.buy.proto.param.a.e().h(r2).k(r2.b()).i(null).g(null).j(1).f();
        new com.yy.hiyo.wallet.prop.buy.proto.a().d(r4, r3);
    }
}
