package com.yy.hiyo.app.wrapper;

/* JADX INFO: loaded from: classes5.dex */
class q extends c {
    private static com.yy.yylite.commonbase.a.InterfaceC2732a b;

    class a implements com.yy.yylite.commonbase.a.InterfaceC2732a {
        a() {
        }
    }

    q() {
    }

    private static com.yy.yylite.commonbase.a.InterfaceC2732a s() {
        com.yy.yylite.commonbase.a.InterfaceC2732a r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        a r1 = new a();
        b = r1;
        return r1;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void d() {
        com.yy.yylite.commonbase.a.e(s());
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void i(long r1) {
        com.yy.yylite.commonbase.a.c();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void k() {
        com.yy.yylite.commonbase.a.a(com.yy.appbase.account.b.n());
    }
}
