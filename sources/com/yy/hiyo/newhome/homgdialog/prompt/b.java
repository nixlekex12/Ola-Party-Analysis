package com.yy.hiyo.newhome.homgdialog.prompt;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.im.v;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static String d = "";
    private boolean a;
    private boolean b;
    private h c;

    class a implements j.l<ImMessageDBBean> {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        a(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<ImMessageDBBean> r6) {
            if (r6 != null) goto L5;
        L20:
            m.l(b.a(), "onLoaded dbList is null", new Object[0]);
            return;
        L5:
            if (r6.size() <= 0) goto L20;
            int r1 = r6.size() - 1;
        L8:
            if (r1 < 0) goto L28;
            ImMessageDBBean r2 = r6.get(r1);
            if (r2 == null) goto L18;
            if (p1.k(r2.getSessionId(), this.a) == false) goto L18;
            if (r2.getMsgType() != 28) goto L18;
            if (b.b(this.b) == null) goto L18;
            b.b(this.b).x(new com.yy.hiyo.newhome.homgdialog.prompt.a(r2.getReportTitle(), r2.getReportContent()));
            d1.u("key_recharge_warning", false);
            b.c(this.b, false);
            return;
        L18:
            r1 = r1 - 1;
            goto L8
        }
    }

    static {
    }

    public b(h r2) {
        this.c = r2;
        this.a = d1.g("key_recharge_warning", false);
    }

    static /* synthetic */ String a() {
        return d;
    }

    static /* synthetic */ h b(b r0) {
        return r0.c;
    }

    static /* synthetic */ boolean c(b r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    public void d() {
        j r0 = ((o) ServiceManagerProxy.d().U(o.class)).Pk(ImMessageDBBean.class);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.F(new a(this, v.e(com.yy.appbase.account.b.n(), 10)));
    }

    public void e() {
        this.b = false;
    }

    public void f() {
        this.b = true;
        if (this.a == false) goto L6;
        d();
        return;
    }

    public void g() {
        this.a = true;
        if (this.b == false) goto L6;
        d();
        return;
    }
}
