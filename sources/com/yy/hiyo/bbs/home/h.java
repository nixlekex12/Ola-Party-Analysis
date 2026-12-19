package com.yy.hiyo.bbs.home;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class h implements com.yy.framework.core.ui.dialog.frame.f {
    private YYImageView a;
    private RoundImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private com.yy.framework.core.ui.dialog.frame.h g;
    private Activity h;

    class a implements h0 {
        final /* synthetic */ com.yy.appbase.permission.j a;
        final /* synthetic */ h b;

        a(h r1, com.yy.appbase.permission.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            h.f(this.b);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.execute();
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            h.f(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ h b;

        c(h r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(this.a));
        }
    }

    class d implements Runnable {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.g(this.a);
        }
    }

    class e implements com.yy.appbase.permission.a {
        final /* synthetic */ h a;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.h(this.a.a);
            }
        }

        e(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.a
        public void a(@NonNull List<String> r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class f implements com.yy.appbase.permission.a {
        final /* synthetic */ h a;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.i(this.a.a, a0.O);
                ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).k0();
            }
        }

        f(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.a
        public void a(List<String> r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    public h(com.yy.framework.core.ui.dialog.frame.h r1, Activity r2) {
        this.g = r1;
        this.h = r2;
    }

    public static /* synthetic */ void a(h r0, View r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void b(h r0, Spannable r1) {
        r0.l(r1);
    }

    public static /* synthetic */ void c(h r0) {
        r0.j();
    }

    public static /* synthetic */ void d(h r0, View r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void e(h r0, DialogInterface r1) {
        r0.n(r1);
    }

    static /* synthetic */ void f(h r0) {
        r0.q();
    }

    static /* synthetic */ void g(h r0) {
        r0.t();
    }

    static /* synthetic */ void h(h r0) {
        r0.p();
    }

    static /* synthetic */ void i(h r0, int r1) {
        r0.k(r1);
    }

    private void j() {
        this.g.a();
        d1.w("discover_contact_close_times_" + com.yy.appbase.account.b.n(), d1.l("discover_contact_close_times_" + com.yy.appbase.account.b.n(), 0) + 1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_delete_click").p("click_source", String.valueOf(2)));
    }

    private void k(int r2) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(r2));
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new c(this, r2));
    }

    private /* synthetic */ void l(Spannable r2) {
        YYTextView r0 = this.f;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.setText(r2);
        return;
    L8:
        return;
    }

    private /* synthetic */ void m(View r1) {
        j();
    }

    private /* synthetic */ void n(DialogInterface r1) {
        j();
    }

    private /* synthetic */ void o(View r3) {
        this.g.a();
        if (Build.VERSION.SDK_INT < 23) goto L5;
        s();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_click").p("click_source", String.valueOf(2)));
        return;
    L5:
        r(x0.k(R.string.contact_pemission_tips));
        goto L6
    }

    private void p() {
        q();
        k(a0.O);
    }

    private void q() {
        this.g.a();
        d1.w("discover_contact_close_times_" + com.yy.appbase.account.b.n(), d1.l("discover_contact_close_times_" + com.yy.appbase.account.b.n(), 0) + 1);
    }

    private void r(String r11) {
        com.yy.appbase.permission.j r0 = com.yy.appbase.permission.b.g(this.h);
        com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(this.h);
        f0 r2 = new f0(r11, x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new a(this, r0));
        r2.c(new b(this));
        r1.x(r2);
    }

    private void s() {
        k(a0.N);
        com.yy.base.taskexecutor.u.q(new d(this));
    }

    private void t() {
        com.yy.appbase.permission.b.h(this.h).e(com.yy.appbase.permission.e.k).a(new f(this)).c(new e(this)).start();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.o;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        Window r0 = r6.getWindow();
        r6.setCanceledOnTouchOutside(false);
        r6.setCancelable(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_dialog_permission_guide);
        this.a = (YYImageView) r0.findViewById(R.id.iv_close);
        this.b = (RoundImageView) r0.findViewById(R.id.iv_icon);
        this.c = (YYTextView) r0.findViewById(R.id.tv_tip);
        this.d = (YYTextView) r0.findViewById(R.id.tv_permission_agree);
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_no_ask_again);
        this.f = r2;
        r2.setMovementMethod(LinkMovementMethod.getInstance());
        ChainSpan.L().e().append(x0.k(R.string.title_permisson_no_ask_again)).f(true, com.yy.base.utils.i.e("#185EFF"), new com.yy.hiyo.bbs.home.c(this)).g().y(new com.yy.hiyo.bbs.home.d(this)).build();
        this.a.setOnClickListener(new com.yy.hiyo.bbs.home.e(this));
        r6.setOnCancelListener(new com.yy.hiyo.bbs.home.f(this));
        this.d.setOnClickListener(new g(this));
        this.b.setImageResource(R.drawable.permission_guide_dialog_contact);
        this.c.setText(R.string.contact_pemission_access_illustate);
        r0.setWindowAnimations(R.style.DialogAnimationTopBottom);     // Catch: Exception -> L8
    L11:
        d1.x("discover_contact_last_show_time_" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_show").p("refer", String.valueOf(2)));
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("PermissionGuideDialog", e);
        if (com.yy.base.g.f == false) goto L11;
        throw e;
    }
}
