package com.yy.hiyo.app.wrapper;

import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
class l extends c {

    class a implements UriProvider.a {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.envsetting.uriprovider.UriProvider.a
        public void a() {
            l.s(this.a);
        }
    }

    public l() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        UriProvider.V1(new a(this));
        t();
    }

    static /* synthetic */ void s(l r0) {
        r0.t();
    }

    private void t() {
        com.yy.appbase.envsetting.a.j().h();
        EnvSettingType r1 = EnvSettingType.Product;
        String r0 = d1.o("envproduct_test_login_domain");
        if (p1.G(r0) == false) goto L6;
        UriProvider.Y1(r0);
        UriProvider.Z1(r0, r0);
        return;
    }
}
