package com.yy.hiyo.channel.plugins.micup.share;

import android.content.DialogInterface;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.j;
import com.yy.hiyo.share.base.h;
import com.yy.hiyo.share.base.i;
import com.yy.hiyo.share.base.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class d implements com.yy.hiyo.share.base.f {
    private static final String j = null;
    private static final String k = null;
    private String a;
    private int b;
    private c0 c;
    private h d;
    private com.yy.hiyo.share.base.dataprovider.d f;
    private com.yy.framework.core.ui.dialog.frame.h g;
    private UserInfoKS h;
    private boolean i;

    class a implements com.yy.hiyo.share.base.dataprovider.b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            d.e(this.a);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            d.d(this.a);
        }
    }

    static {
        j = UriProvider.g + "/a/micup-sharepage/index.html";
        k = x0.k(R.string.short_title_mic_up_together);
    }

    public d(@NotNull c0 r2) {
        this.c = r2;
        this.d = new com.yy.hiyo.share.base.template.c();
        com.yy.hiyo.share.base.dataprovider.d r3 = ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).Ah("micup_result");
        this.f = r3;
        r3.f(f());
        this.f.a(k);
        this.f.b(new a(this));
    }

    public static /* synthetic */ void a(d r0, int r1, n r2) {
        r0.h(r1, r2);
    }

    public static /* synthetic */ void b(d r0, DialogInterface r1) {
        r0.j(r1);
    }

    public static /* synthetic */ void c(d r0, int r1) {
        r0.i(r1);
    }

    static /* synthetic */ void d(d r0) {
        r0.t();
    }

    static /* synthetic */ void e(d r0) {
        r0.g();
    }

    private String f() {
        return j;
    }

    private void g() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a();
    }

    private /* synthetic */ void h(int r3, n r4) {
        ((com.yy.hiyo.share.base.c) this.c.U(com.yy.hiyo.share.base.c.class)).Bl(r3, r4, this.d);
    }

    private /* synthetic */ void i(int r1) {
        s(r1);
    }

    private /* synthetic */ void j(DialogInterface r1) {
        j.u(this.a);
    }

    private void k(int r5) {
        int r0 = 4;
        if (r5 != 5) goto L5;
        r0 = 2;
    L12:
        j.s(this.a, this.b, r0);
        return;
    L5:
        if (r5 != 2) goto L7;
        r0 = 1;
        goto L12
    L7:
        if (r5 != 3) goto L9;
        r0 = 3;
        goto L12
    L9:
        if (r5 == 4) goto L12;
        r0 = 9;
        goto L12
    }

    private void l() {
        j.f(this.a);
    }

    private void t() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.x(new m0());
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "mic_up_result_page";
    }

    public void m(boolean r1) {
        this.i = r1;
    }

    public void n(com.yy.framework.core.ui.dialog.frame.h r1) {
        this.g = r1;
    }

    public void o(int r1) {
        this.b = r1;
    }

    public void p(String r1) {
        this.a = r1;
    }

    public void q(UserInfoKS r4) {
        this.h = r4;
        this.f.c("uid", "" + this.h.uid);
    }

    public void r(@NotNull i r2) {
        this.f.e(r2);
    }

    public void s(final int r3) {
        if (r3 != 0) goto L4;
        l();
    L6:
        if (this.i == true) goto L8;
        return;
    L8:
        c0 r0 = this.c;
        if (r0 != null) goto L11;
        return;
    L11:
        if (r0.U(com.yy.hiyo.share.base.c.class) == null) goto L16;
        this.f.d(new com.yy.hiyo.channel.plugins.micup.share.a(this, r3));
        return;
    L16:
        return;
    L4:
        k(r3);
        goto L6
    }

    public void u() {
        c0 r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        ((com.yy.hiyo.share.base.c) r0.U(com.yy.hiyo.share.base.c.class)).ib(this, new b(this), new c(this));
        j.v(this.a);
    }
}
