package com.yy.yylite.crash;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes10.dex */
class c implements com.yy.sdk.crashreport.e {
    c() {
    }

    @Override // com.yy.sdk.crashreport.e
    public void a(String r2, String r3, Throwable r4) {
        m.l(r2, r3 + " throwable:" + r4, new Object[0]);
    }

    @Override // com.yy.sdk.crashreport.e
    public void d(String r1, String r2) {
        m.o();
    }

    @Override // com.yy.sdk.crashreport.e
    public void e(String r2, String r3) {
        m.d(r2, r3, new Object[0]);
    }

    @Override // com.yy.sdk.crashreport.e
    public void e(String r2, String r3, Throwable r4) {
        m.c(r2, r3, r4, new Object[0]);
    }

    @Override // com.yy.sdk.crashreport.e
    public void i(String r2, String r3) {
        m.l(r2, r3, new Object[0]);
    }

    @Override // com.yy.sdk.crashreport.e
    public void w(String r2, String r3) {
        m.w(r2, r3, new Object[0]);
    }

    @Override // com.yy.sdk.crashreport.e
    public void w(String r2, String r3, Throwable r4) {
        m.w(r2, r3 + " throwable:" + r4, new Object[0]);
    }
}
