package com.yy.hiyo.wallet.pay.question;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c implements com.yy.hiyo.wallet.base.revenue.internal.b {
    private static String l = "QuestionPresent";
    private com.yy.hiyo.wallet.pay.question.ui.c a;
    private com.yy.hiyo.wallet.pay.question.ui.b b;
    private com.yy.hiyo.wallet.pay.question.ui.a c;
    private int[] d;
    private int[] f;
    private List<com.yy.hiyo.wallet.pay.question.bean.a> g;

    @Nullable
    private com.yy.hiyo.wallet.pay.handler.c h;
    private String i;
    private String j;
    Runnable k;

    class a implements com.yy.hiyo.wallet.pay.question.adapter.a {
        final /* synthetic */ Context a;
        final /* synthetic */ com.yy.hiyo.wallet.pay.handler.c b;
        final /* synthetic */ c c;

        a(c r1, Context r2, com.yy.hiyo.wallet.pay.handler.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.pay.question.adapter.a
        public void a(com.yy.hiyo.wallet.pay.question.bean.a r3) {
            c.b(this.c);
            if (r3 == null) goto L20;
            com.yy.hiyo.wallet.pay.stats.a.r(r3.a(), c.c(this.c));
            if (r3.a() != 2) goto L8;
            c.e(this.c, this.a, this.b);
            return;
        L8:
            if (r3.a() != 1) goto L11;
            c.f(this.c, this.a);
            u.X(this.c.k, 2000);
            return;
        L11:
            if (r3.a() != 0) goto L14;
            c.f(this.c, this.a);
            c.g(this.c, 0);
            return;
        L14:
            if (r3.a() != 5) goto L17;
            c.f(this.c, this.a);
            c.g(this.c, 5);
            return;
        L17:
            if (r3.a() != 6) goto L25;
            c.h(this.c);
            return;
        L25:
            return;
        }
    }

    class b implements com.yy.hiyo.wallet.pay.question.a {
        final /* synthetic */ Context a;
        final /* synthetic */ c b;

        b(c r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.pay.question.a
        public void a(int r2, String r3) {
            c.i(this.b).dismiss();
            com.yy.hiyo.wallet.pay.stats.a.B();
            if (r2 != 5) goto L5;
        L4:
            ToastUtils.l(this.a, R.string.short_tips_jump_faq);
            c.j(this.b, r2);
            return;
        L5:
            if (r2 != 0) goto L8;
            c.b(this.b);
            goto L4
        }

        @Override // com.yy.hiyo.wallet.pay.question.a
        public void onDismiss() {
            c r0 = this.b;
            c.l(r0, c.k(r0));
            com.yy.hiyo.wallet.pay.stats.a.A();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.question.c$c, reason: collision with other inner class name */
    class C2496c implements com.yy.hiyo.wallet.pay.question.a {
        final /* synthetic */ Context a;
        final /* synthetic */ com.yy.hiyo.wallet.pay.handler.c b;
        final /* synthetic */ c c;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.question.c$c$a */
        class a implements com.yy.hiyo.wallet.base.feedback.a {
            final /* synthetic */ C2496c a;

            a(C2496c r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.wallet.base.feedback.a
            public void onError(int r1, String r2) {
            }

            @Override // com.yy.hiyo.wallet.base.feedback.a
            public void onSuccess() {
                C2496c r0 = this.a;
                c.f(r0.c, r0.a);
                u.X(this.a.c.k, 2000);
            }
        }

        C2496c(c r1, Context r2, com.yy.hiyo.wallet.pay.handler.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.pay.question.a
        public void a(int r4, String r5) {
            Message r0 = new Message();
            Bundle r1 = new Bundle();
            r1.putString("feedback_content", r5 + " (other problems)");
            r0.what = com.yy.framework.core.d.MSG_FEED_BACK;
            r0.arg1 = r4;
            r0.setData(r1);
            r0.obj = new a(this);
            if (c.d(this.c) != null) goto L5;
        L7:
            v.r().v(r0);
            com.yy.hiyo.wallet.pay.stats.a.m();
            return;
        L5:
            if (c.d(this.c).isShowing() == false) goto L7;
            c.d(this.c).dismiss();
            goto L7
        }

        @Override // com.yy.hiyo.wallet.pay.question.a
        public void onDismiss() {
            c.l(this.c, this.b);
            com.yy.hiyo.wallet.pay.stats.a.k();
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.pay.handler.c a;
        final /* synthetic */ c b;

        d(c r1, com.yy.hiyo.wallet.pay.handler.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class e implements Runnable {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.i(this.a) != null) goto L5;
            return;
        L5:
            if (c.i(this.a).isShowing() == false) goto L9;
            c.i(this.a).dismiss();
            return;
        }
    }

    static {
    }

    public c() {
        this.d = new int[]{0, 5, 1, 2, 6};
        this.f = new int[]{5, 1, 2, 6};
        this.i = "";
        this.j = "";
        this.k = new e(this);
    }

    public c(String r2, String r3) {
        this.d = new int[]{0, 5, 1, 2, 6};
        this.f = new int[]{5, 1, 2, 6};
        this.i = "";
        this.j = "";
        this.k = new e(this);
        this.i = r2;
        this.j = r3;
    }

    public static /* synthetic */ void a(c r0, com.yy.hiyo.wallet.pay.handler.c r1, DialogInterface r2) {
        r0.q(r1, r2);
    }

    static /* synthetic */ void b(c r0) {
        r0.m();
    }

    static /* synthetic */ String c(c r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.question.ui.b d(c r0) {
        return r0.b;
    }

    static /* synthetic */ void e(c r0, Context r1, com.yy.hiyo.wallet.pay.handler.c r2) {
        r0.t(r1, r2);
    }

    static /* synthetic */ void f(c r0, Context r1) {
        r0.s(r1);
    }

    static /* synthetic */ void g(c r0, int r1) {
        r0.w(r1);
    }

    static /* synthetic */ void h(c r0) {
        r0.r();
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.question.ui.a i(c r0) {
        return r0.c;
    }

    static /* synthetic */ void j(c r0, int r1) {
        r0.p(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.handler.c k(c r0) {
        return r0.h;
    }

    static /* synthetic */ void l(c r0, com.yy.hiyo.wallet.pay.handler.c r1) {
        r0.n(r1);
    }

    private void m() {
        com.yy.hiyo.wallet.pay.question.ui.c r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.a.dismiss();
        return;
    }

    private void n(com.yy.hiyo.wallet.pay.handler.c r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r2.b(this);
        return;
    L7:
        u.W(new d(this, r2));
    }

    private void o(com.yy.framework.core.ui.dialog.frame.YYDialog.b r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isShowing() == false) goto L8;
        r2.hide();
        return;
    }

    private void p(int r3) {
        WebEnvSettings r4 = new WebEnvSettings();
        r4.url = UriProvider.n0();
        r4.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r4);
    }

    private /* synthetic */ void q(com.yy.hiyo.wallet.pay.handler.c r1, DialogInterface r2) {
        n(r1);
    }

    private void r() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_HELP_CENTER_WINDOW;
        String r1 = UriProvider.m0("recharge");
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L10:
        r0.getData().putString("jump_url", r1);
        v.r().v(r0);
        return;
    L5:
        if (TextUtils.isEmpty(this.j) == true) goto L10;
        if (r1.contains("?") == false) goto L9;
        r1 = r1 + ContainerUtils.FIELD_DELIMITER + this.j;
        goto L10
    L9:
        r1 = r1 + "?" + this.j;
        goto L10
    }

    private void s(Context r3) {
        if (this.c != null) goto L5;
        this.c = new com.yy.hiyo.wallet.pay.question.ui.a(r3, new b(this, r3));
    L5:
        this.c.s();
        this.c.show();
        com.yy.hiyo.wallet.pay.stats.a.C();
    }

    private void t(Context r3, com.yy.hiyo.wallet.pay.handler.c r4) {
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.wallet.pay.question.ui.b(r3, new C2496c(this, r3, r4));
    L5:
        com.yy.hiyo.wallet.pay.stats.a.l();
        this.b.show();
    }

    private void v(int[] r6) {
        List<com.yy.hiyo.wallet.pay.question.bean.a> r0 = this.g;
        if (r0 == null) goto L5;
        r0.clear();
    L6:
        int r1 = r6.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L9;
        int r3 = r6[r2];
        this.g.add(new com.yy.hiyo.wallet.pay.question.bean.a(r3));
        r2 = r2 + 1;
        goto L7
    L9:
        com.yy.hiyo.wallet.pay.question.ui.c r7 = this.a;
        if (r7 == null) goto L14;
        r7.p(this.g);
        return;
    L14:
        return;
    L5:
        this.g = new ArrayList();
        goto L6
    }

    private void w(int r2) {
        com.yy.hiyo.wallet.pay.question.ui.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.v(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.b
    public void destroy() {
        com.yy.hiyo.wallet.pay.question.ui.c r0 = this.a;
        if (r0 == null) goto L5;
        o(r0);
        this.a = null;
    L5:
        com.yy.hiyo.wallet.pay.question.ui.b r1 = this.b;
        if (r1 == null) goto L8;
        o(r1);
        this.b.hide();
        this.b = null;
    L8:
        com.yy.hiyo.wallet.pay.question.ui.a r2 = this.c;
        if (r2 == null) goto L12;
        o(r2);
        this.c.hide();
        this.c = null;
        return;
    }

    public void u(Context r4, final com.yy.hiyo.wallet.pay.handler.c r5) {
        this.h = r5;
        m.l(l, "showQuestions", new Object[0]);
        if (this.a != null) goto L6;
        com.yy.hiyo.wallet.pay.question.ui.c r0 = new com.yy.hiyo.wallet.pay.question.ui.c(r4, new com.yy.hiyo.wallet.pay.question.b(this, r5));
        this.a = r0;
        r0.r(new a(this, r4, r5));
    L6:
        if (this.a.isShowing() == true) goto L8;
        this.a.show();
        com.yy.hiyo.wallet.pay.stats.a.t();
    L8:
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r6 instanceof q2) == true) goto L11;
        v(this.f);
        return;
    L11:
        if (((q2) r6).a().k == false) goto L13;
        v(this.d);
        return;
    L13:
        v(this.f);
    }
}
