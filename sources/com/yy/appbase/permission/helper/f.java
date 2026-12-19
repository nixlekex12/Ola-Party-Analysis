package com.yy.appbase.permission.helper;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class f implements t {
    private static String n = "PermissionHelperController";
    private boolean a;
    private boolean b;
    private String[] c;
    private String d;
    private String f;
    private String g;
    private String h;
    private boolean i;

    @Nullable
    private com.yy.appbase.permission.i j;
    private Activity k;
    private PermissionGuideDialog l;
    private com.yy.framework.core.ui.dialog.frame.h m;

    class a implements Runnable {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: com.yy.appbase.permission.helper.f$a$a, reason: collision with other inner class name */
        class RunnableC0754a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ a b;

            RunnableC0754a(a r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == false) goto L5;
                f.g(this.b.a);
                return;
            L5:
                f.h(this.b.a);
                f.i(this.b.a, false);
                f.j(this.b.a);
            }
        }

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = f.a(this.a);
            com.yy.base.logger.m.l(f.b(), "checkPermissionOnResume== haspermission = " + r0, new Object[0]);
            u.W(new RunnableC0754a(this, r0));
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            f.h(this.a);
        }
    }

    class c implements h0 {
        final /* synthetic */ com.yy.appbase.permission.j a;
        final /* synthetic */ f b;

        c(f r1, com.yy.appbase.permission.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.cancel();
            f.h(this.b);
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
            f.i(this.b, true);
            this.a.execute();
        }
    }

    class d implements DialogInterface.OnCancelListener {
        final /* synthetic */ com.yy.appbase.permission.j a;
        final /* synthetic */ f b;

        d(f r1, com.yy.appbase.permission.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            this.a.cancel();
            f.h(this.b);
        }
    }

    class e implements h0 {
        final /* synthetic */ com.yy.appbase.permission.j a;
        final /* synthetic */ f b;

        e(f r1, com.yy.appbase.permission.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            f.h(this.b);
            f.j(this.b);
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
            f.i(this.b, true);
            this.a.execute();
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.permission.helper.f$f, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC0755f implements DialogInterface.OnCancelListener {
        final /* synthetic */ f a;

        DialogInterfaceOnCancelListenerC0755f(f r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            f.h(this.a);
            f.j(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ f a;

        g(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.k(this.a);
        }
    }

    class h implements com.yy.appbase.permission.a {
        final /* synthetic */ f a;

        class a implements Runnable {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.l(this.a.a);
            }
        }

        h(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.a
        public void a(@NonNull List<String> r1) {
            u.W(new a(this));
        }
    }

    class i implements com.yy.appbase.permission.a {
        final /* synthetic */ f a;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.m(this.a.a);
            }
        }

        i(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.a
        public void a(List<String> r1) {
            u.W(new a(this));
        }
    }

    class j implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ f b;

        j(f r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().l(y.a(this.a));
        }
    }

    class k implements h0 {
        final /* synthetic */ f a;

        k(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            f.h(this.a);
            f.n(this.a, "click_cancel");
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
            f.c(this.a);
            f.n(this.a, "click_ok");
        }
    }

    class l implements DialogInterface.OnCancelListener {
        final /* synthetic */ f a;

        l(f r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            f.h(this.a);
            f.n(this.a, "click_cancel");
        }
    }

    class m implements PermissionGuideDialog.d {
        final /* synthetic */ f a;

        m(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void a() {
            if (f.e(this.a) == null) goto L5;
            f.e(this.a).a();
        L5:
            f.c(this.a);
            f.n(this.a, "click_ok");
            if (com.yy.appbase.permission.helper.g.f(f.f(this.a)) == false) goto L9;
            d1.u("show_contacts_use_tips", true);
            return;
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void b() {
            f.d(this.a);
        }
    }

    class n implements h0 {
        final /* synthetic */ f a;

        n(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            f.h(this.a);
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
            f.i(this.a, true);
            f.c(this.a);
        }
    }

    static {
    }

    public f(Activity r1) {
        this.k = r1;
    }

    private void A() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        I();
        return;
    L5:
        E(x0.k(R.string.contact_pemission_tips));
    }

    private void B() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        I();
        return;
    L5:
        E(x0.k(R.string.permission_record_audio_setting_instructions));
    }

    private void C() {
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L7;
        A();
        return;
    L7:
        if (com.yy.appbase.permission.helper.g.h(this.c) == false) goto L10;
        B();
        return;
    L10:
        I();
    }

    private boolean D(Activity r10) {
        if (TextUtils.isEmpty(this.h) == false) goto L6;
        return false;
    L6:
        if (com.yy.appbase.permission.b.b(r10, this.c) == false) goto L9;
        com.yy.appbase.permission.j r0 = com.yy.appbase.permission.b.g(r10);
        com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(r10);
        f0 r11 = new f0(this.h, x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new c(this, r0));
        r11.c(new d(this, r0));
        r1.x(r11);
        return true;
    L9:
        return false;
    }

    private void E(String r11) {
        com.yy.appbase.permission.j r0 = com.yy.appbase.permission.b.g(this.k);
        com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(this.k);
        f0 r2 = new f0(r11, x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new e(this, r0));
        r2.c(new DialogInterfaceOnCancelListenerC0755f(this));
        r1.x(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    private void F() {
        boolean r0 = com.yy.appbase.permission.helper.g.g(this.c);
        ?? r1 = r0;
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L5;
        r1 = 0;
    L5:
        this.l = new PermissionGuideDialog(r1, new m(this));
    }

    private void G(String r10) {
        if (d1.g("key_in_discover_page", false) == false) goto L8;
        if ((System.currentTimeMillis() - d1.n("key_find_friends_test_show_gender_time" + com.yy.appbase.account.b.n(), 0)) >= 21600000) goto L8;
        return;
    L8:
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L10;
    L11:
        F();
    L13:
        if (this.l != null) goto L15;
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(this.k);
        f0 r0 = new f0(this.f, x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new k(this));
        r0.c(new l(this));
        r11.x(r0);
        z("show");
        return;
    L15:
        if (this.m != null) goto L17;
        this.m = new com.yy.framework.core.ui.dialog.frame.h(this.k);
    L17:
        this.m.x(this.l);
        if (TextUtils.isEmpty(r10) == true) goto L20;
        this.l.g(r10);
    L20:
        z("show");
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L26;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_show").p("refer", String.valueOf(1)));
        return;
    L26:
        return;
    L10:
        if (com.yy.appbase.permission.helper.g.g(this.c) == false) goto L13;
        goto L11
    }

    private void H() {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.k);
        f0 r1 = new f0(this.g, x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new n(this));
        r1.c(new b(this));
        r0.x(r1);
    }

    private void I() {
        s(a0.N);
        u.q(new g(this));
    }

    private void J() {
        com.yy.appbase.permission.b.h(this.k).e(this.c).a(new i(this)).c(new h(this)).start();
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L5;
        return;
    L5:
        if (com.yy.appbase.permission.helper.g.g(this.c) == true) goto L9;
        z("show");
        return;
    }

    private void K() {
        z.i().t(com.yy.appbase.notify.a.u, this);
    }

    static /* synthetic */ boolean a(f r0) {
        return r0.t();
    }

    static /* synthetic */ String b() {
        return n;
    }

    static /* synthetic */ void c(f r0) {
        r0.p();
    }

    static /* synthetic */ void d(f r0) {
        r0.r();
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h e(f r0) {
        return r0.m;
    }

    static /* synthetic */ String[] f(f r0) {
        return r0.c;
    }

    static /* synthetic */ void g(f r0) {
        r0.y();
    }

    static /* synthetic */ void h(f r0) {
        r0.x();
    }

    static /* synthetic */ boolean i(f r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void j(f r0) {
        r0.K();
    }

    static /* synthetic */ void k(f r0) {
        r0.J();
    }

    static /* synthetic */ void l(f r0) {
        r0.v();
    }

    static /* synthetic */ void m(f r0) {
        r0.w();
    }

    static /* synthetic */ void n(f r0, String r1) {
        r0.z(r1);
    }

    private void p() {
        com.yy.base.logger.m.l(n, "checkPermission mIsRequireCheck= " + this.a + " key=" + this.d, new Object[0]);
        if (this.a == true) goto L5;
        return;
    L5:
        if (t() == false) goto L8;
        y();
        return;
    L8:
        if (this.i == true) goto L10;
        C();
        this.a = false;
        return;
    L10:
        x();
    }

    private void q() {
        com.yy.base.logger.m.l(n, "checkPermissionOnResume== mIsRequireCheck = " + this.a + " key= " + this.d, new Object[0]);
        if (this.a == false) goto L6;
        u.q(new a(this));
        return;
    }

    private void r() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.m;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        x();
        z("click_cancel");
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L9;
        d1.u("show_contacts_use_tips", true);
        return;
    }

    private void s(int r2) {
        if (u.O() == false) goto L5;
        z.i().l(y.a(r2));
        return;
    L5:
        u.W(new j(this, r2));
    }

    private boolean t() {
        if (u() == false) goto L7;
        return com.yy.appbase.permission.helper.g.c(this.k, this.c);
    L7:
        return com.yy.appbase.permission.helper.g.d(this.k, this.c);
    }

    private boolean u() {
        String[] r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.length <= 0) goto L15;
        String r2 = r0[0];
        String[] r3 = com.yy.appbase.permission.e.a;
        if (r0 != r3) goto L10;
    L11:
        return true;
    L10:
        if (p1.k(r2, r3[0]) == true) goto L11;
        return false;
    L15:
        return false;
    }

    private void v() {
        if (D(this.k) == true) goto L12;
        if (this.b == true) goto L9;
    L7:
        x();
        goto L12
    L9:
        if (TextUtils.isEmpty(this.g) == true) goto L7;
        this.b = false;
        H();
    L12:
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L14;
    L16:
        s(a0.O);
        return;
    L14:
        if (com.yy.appbase.permission.helper.g.g(this.c) == true) goto L16;
        z("click_cancel");
        goto L16
    }

    private void w() {
        y();
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L5;
    L7:
        s(a0.O);
        return;
    L5:
        if (com.yy.appbase.permission.helper.g.g(this.c) == true) goto L7;
        z("click_ok");
        goto L7
    }

    private void x() {
        com.yy.appbase.permission.helper.a r0 = com.yy.appbase.permission.helper.g.b(this.d);
        if (r0 == null) goto L6;
        r0.a(this.c);
        return;
    }

    private void y() {
        com.yy.appbase.permission.helper.a r0 = com.yy.appbase.permission.helper.g.b(this.d);
        if (r0 == null) goto L5;
        r0.b(this.c);
    L5:
        K();
    }

    private void z(String r4) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        if (com.yy.appbase.permission.helper.g.g(this.c) == false) goto L8;
        String r0 = "2";
    L20:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page_id", r0).p("function_id", r4));
        return;
    L8:
        if (com.yy.appbase.permission.helper.g.f(this.c) == false) goto L11;
        r0 = "3";
        goto L20
    L11:
        if (com.yy.appbase.permission.helper.g.h(this.c) == false) goto L14;
        r0 = "4";
        goto L20
    L14:
        if (com.yy.appbase.permission.helper.g.e(this.c) == false) goto L17;
        r0 = "5";
        goto L20
    L17:
        if (com.yy.appbase.permission.helper.g.i(this.c) == false) goto L19;
        r0 = "1";
        goto L20
    L19:
        r0 = "";
        goto L20
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        int r3 = r2.a;
        if (r3 != com.yy.appbase.notify.a.u) goto L6;
        q();
        return;
    L6:
        if (r3 != com.yy.framework.core.e.r) goto L10;
        r();
        return;
    }

    public void o(String r1, String r2, String r3, String r4, String[] r5, boolean r6, @Nullable com.yy.appbase.permission.i r7) {
        this.g = r2;
        this.h = r3;
        this.f = r1;
        this.c = r5;
        this.d = r4;
        this.i = r6;
        this.j = r7;
        if (r5 != null) goto L5;
        return;
    L5:
        z.i().p(com.yy.appbase.notify.a.u, this);
        z.i().p(com.yy.framework.core.e.r, this);
        this.a = true;
        this.b = true;
        if (TextUtils.isEmpty(this.f) == false) goto L8;
        p();
        return;
    L8:
        G(this.f);
    }
}
