package com.yy.hiyo.login.phone.hint;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.r;
import com.yy.hiyo.login.v0;
import com.yy.socialplatformbase.callback.j;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private t<Boolean> a;
    private com.yy.base.callback.a<String> b;

    class a implements j {
        final /* synthetic */ FragmentActivity a;
        final /* synthetic */ c b;

        a(c r1, FragmentActivity r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.j
        public void a(String r2, int r3) {
            if (r3 != 1) goto L6;
        L4:
            v0.h();
        L8:
            c.b(this.b).onResponse(r2);
            if (r.e(r2) == true) goto L11;
            v0.i(r2);
        L11:
            c.c(this.b).p(com.yy.hiyo.mvp.base.c.b());
            return;
        L6:
            if (r3 != 2) goto L8;
            goto L8
        }

        @Override // com.yy.socialplatformbase.callback.j
        public void b() {
            c.c(this.b).q(Boolean.FALSE);
        }

        @Override // com.yy.socialplatformbase.callback.j
        public void c() {
            c.c(this.b).q(Boolean.TRUE);
        }

        @Override // com.yy.socialplatformbase.callback.j
        public void d() {
            c.c(this.b).q(Boolean.FALSE);
        }

        @Override // com.yy.socialplatformbase.callback.j
        public void e() {
            c.c(this.b).q(Boolean.FALSE);
        }

        @Override // com.yy.socialplatformbase.callback.j
        public FragmentActivity getActivity() {
            return this.a;
        }
    }

    public c(FragmentActivity r1) {
        d(r1);
    }

    public static /* synthetic */ void a(c r0, FragmentActivity r1, Boolean r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ com.yy.base.callback.a b(c r0) {
        return r0.b;
    }

    static /* synthetic */ t c(c r0) {
        return r0.a;
    }

    private void d(FragmentActivity r4) {
        this.a = new t();
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(6);
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.f;
        r1.obj = new a(this, r4);
        if (r0.k(r1) == null) goto L5;
        return;
    L5:
        if (g.e() == true) goto L8;
        return;
    L8:
        throw new RuntimeException("Why is null!");
    }

    private /* synthetic */ void e(FragmentActivity r4, Boolean r5) {
        m.l("FTLoginPhone PhoneHintPresenter", "requestPhoneNumberHint connect result %s", new Object[]{r5});
        if (Boolean.TRUE.equals(r5) == false) goto L5;
        g(r4);
        return;
    L5:
        this.b.onResponse("");
    }

    private void g(FragmentActivity r3) {
        com.yy.socialplatformbase.a r4 = com.yy.socialplatformbase.c.c().d(6);
        Message r0 = Message.obtain();
        r0.what = com.yy.socialplatformbase.b.g;
        if (r4.k(r0) == null) goto L5;
        return;
    L5:
        if (g.e() == true) goto L8;
        return;
    L8:
        throw new RuntimeException("Why is null!");
    }

    public void f(final FragmentActivity r4, com.yy.base.callback.a<String> r5) {
        m.l("FTLoginPhone PhoneHintPresenter", "requestPhoneNumberHint activity %s, callback %s", new Object[]{r4, r5});
        this.b = r5;
        this.a.p(com.yy.hiyo.mvp.base.c.b());
        this.a.j(com.yy.hiyo.mvp.base.c.b(), new b(this, r4));
    }
}
