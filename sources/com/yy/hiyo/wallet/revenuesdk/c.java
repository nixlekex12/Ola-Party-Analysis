package com.yy.hiyo.wallet.revenuesdk;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
class c implements com.yy.mobile.framework.revenuesdk.baseapi.log.a {
    c() {
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void a(Object r3, String r4, Object... r5) {
        m.d(r3, "FTGiftSDK " + r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void b(Object r3, String r4) {
        m.l(r3, "FTGiftSDK " + r4, new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void c(Object r1, String r2, Object... r3) {
        m.o();
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void d(Object r3, String r4, Object... r5) {
        m.w(r3, "FTGiftSDK " + r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void e(Object r3, String r4) {
        m.w(r3, "FTGiftSDK " + r4, new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void f(Object r3, String r4, Object... r5) {
        m.l(r3, "FTGiftSDK " + r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void g(Object r1, String r2) {
        m.o();
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.log.a
    public void h(Object r3, String r4, Throwable r5) {
        m.c(r3, "FTGiftSDK " + r4, r5, new Object[0]);
    }
}
