package com.yy.hiyo.app.wrapper;

import com.yy.framework.core.v;
import com.yy.hiyo.proto.GlobalBanInterface;

/* JADX INFO: loaded from: classes5.dex */
class j extends c {

    class a implements com.yy.hiyo.proto.j {
        final /* synthetic */ com.yy.framework.core.m a;
        final /* synthetic */ j b;

        a(j r1, com.yy.framework.core.m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.proto.j
        public void a() {
            v.r().d(com.yy.hiyo.login.base.k.c, 2, -1, null);
        }

        @Override // com.yy.hiyo.proto.j
        public void b() {
        }

        @Override // com.yy.hiyo.proto.j
        public long c() {
            return com.yy.appbase.account.b.n();
        }
    }

    j() {
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void e(com.yy.framework.core.m r3) {
        super.e(r3);
        GlobalBanInterface.f.q(new a(this, r3));
    }
}
