package com.yy.framework.core.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.yy.base.utils.a1;

/* JADX INFO: loaded from: classes5.dex */
public class b extends f {
    private com.yy.framework.core.ui.a d;
    private t f;
    private Activity g;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractWindow r0 = this.a.f();
            if (r0 == null) goto L6;
            r0.invalidateWindowStatusBar();
            return;
        }
    }

    public b() {
    }

    private void A(AbstractWindow r3) {
        z(this.g, this.f, r3);
        y(this.g, this.f, r3);
    }

    private AbstractWindow C(c r3, AbstractWindow r4) {
        int r0 = r3.getWindowCount() - 1;
    L3:
        if (r0 <= 0) goto L9;
        if (r3.Ic(r0) == r4) goto L7;
        r0 = r0 - 1;
        goto L3
    L7:
        return r3.Ic(r0 - 1);
    L9:
        return null;
    }

    private boolean D(c r9, AbstractWindow r10) {
        if (r10 != null) goto L5;
    L23:
        return false;
    L5:
        if (r10.getParent() == null) goto L23;
        if (F(r9, r10) == false) goto L10;
        G(r9, r10);
        r9.cd(r10);
        return true;
    L10:
        int r1 = this.d.qc();
        int r3 = 0;
    L11:
        if (r3 >= r1) goto L23;
        c r4 = this.d.pc(r3);
        if (r4 == r9) goto L22;
        int r5 = r4.getChildCount();
        int r6 = 0;
    L16:
        if (r6 >= r5) goto L22;
        if (r10 == ((AbstractWindow) r4.getChildAt(r6))) goto L19;
        r6 = r6 + 1;
        goto L16
    L19:
        G(r9, r10);
        r4.cd(r10);
        return true;
    L22:
        r3 = r3 + 1;
        goto L11
    }

    private void E(Activity r2) {
        if (SystemUtils.b(r2) == false) goto L5;
        SystemUtils.c(r2.getWindow());
    L5:
        SystemUtils.a();
    }

    private boolean F(c r5, AbstractWindow r6) {
        if (r5 == null) goto L12;
        if (r6 == null) goto L12;
        int r1 = r5.getChildCount();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        if (((AbstractWindow) r5.getChildAt(r2)) == r6) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    private void G(c r2, View r3) {
        com.yy.base.g.d(true);
        r2.removeView(r3);     // Catch: Throwable -> L5
    L9:
        com.yy.base.g.d(false);
        return;
    L5:
        th = move-exception;
        if (c.p == false) goto L12;
        com.yy.base.a.d("ACWindowManager", th);
        goto L9
    L12:
        throw new RuntimeException("应该是在Window Dettach的过程中，进行了视图remove，导致崩溃，查看Log: MonitorRemoveView, 看哪儿进行了remove操作，进行修复；\n", th);
    }

    private void I(Context r4) {
        if (this.d != null) goto L7;
        com.yy.framework.core.ui.a r0 = new com.yy.framework.core.ui.a(r4);
        this.d = r0;
        r0.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT < 28) goto L7;
        this.d.setFocusable(true);
        this.d.requestFocus();
    L7:
        ((Activity) r4).setContentView(this.d);
    }

    private static void y(Activity r1, t r2, AbstractWindow r3) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L13;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.getScreenOrientationType() == a1.k(r1)) goto L12;
        a1.t(r1, r3.getScreenOrientationType(), true);
        return;
    L12:
        return;
    L13:
        return;
    }

    public static void z(Activity r0, t r1, AbstractWindow r2) {
        if (r0 == null) goto L8;
        if (r1 == null) goto L10;
        if (r2 == null) goto L9;
        r2.adjustStatusBar(r0, r1);
        return;
    L9:
        return;
    L10:
        return;
    }

    public boolean B(AbstractWindow r5, int r6) {
        if (this.d.mc() != null) goto L5;
        this.d.jc(new c(this.b, r5), r6, true);
    L6:
        return true;
    L5:
        this.d.jc(new c(this.b, r5), r6, false);
        goto L6
    }

    public void H(Activity r2) {
        if (r2 == null) goto L4;
        super.w(r2);
        this.g = r2;
        I(r2);
        E(r2);
        t r0 = new t(r2);
        this.f = r0;
    L5:
        r0.F(r2);
        return;
    L4:
        r2 = null;
        this.d = null;
        r0 = this.f;
        goto L5
    }

    @Override // com.yy.framework.core.ui.f
    public void a(View r2) {
        this.d.gc(r2);
    }

    @Override // com.yy.framework.core.ui.f
    public void b() {
        this.d.hc();
    }

    @Override // com.yy.framework.core.ui.f
    public boolean c(AbstractWindow r2) {
        return B(r2, -1);
    }

    @Override // com.yy.framework.core.ui.f
    public AbstractWindow d() {
        return this.d.mc().getStackTopWindow();
    }

    @Override // com.yy.framework.core.ui.f
    public AbstractWindow e() {
        if (this.d.mc() != null) goto L7;
        return null;
    L7:
        return this.d.mc().getRootWindow();
    }

    @Override // com.yy.framework.core.ui.f
    public AbstractWindow f() {
        com.yy.framework.core.ui.a r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        c r1 = r0.mc();
        if (r1 != null) goto L8;
    L12:
        return null;
    L8:
        if (r1.getWindowCount() == 0) goto L12;
        return r1.getStackTopWindow();
    }

    @Override // com.yy.framework.core.ui.f
    public AbstractWindow g(int r2) {
        if (this.d.pc(r2) != null) goto L7;
        return null;
    L7:
        return this.d.pc(r2).getStackTopWindow();
    }

    @Override // com.yy.framework.core.ui.f
    public AbstractWindow h(AbstractWindow r2) {
        if (this.d.mc() != null) goto L7;
        return null;
    L7:
        return C(this.d.mc(), r2);
    }

    @Override // com.yy.framework.core.ui.f
    public void i(AbstractWindow r2, AbstractWindow r3) {
        if (this.d.mc() == null) goto L6;
        D(this.d.mc(), r2);
        this.d.mc().Jc(r2, r3);
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public boolean j(AbstractWindow r2) {
        com.yy.framework.core.ui.a r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.uc(r2);
    }

    @Override // com.yy.framework.core.ui.f
    public boolean k(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        com.yy.framework.core.ui.a r0 = this.d;
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.wc(r3);
    }

    @Override // com.yy.framework.core.ui.f
    public void l() {
        com.yy.base.f.h(200, new a(this));
    }

    @Override // com.yy.framework.core.ui.f
    public void m(boolean r2) {
        if (this.d.mc() == null) goto L6;
        this.d.mc().Oc(r2);
        A(f());
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public boolean n(AbstractWindow r2, boolean r3) {
        if (this.d.mc() == null) goto L6;
        boolean r4 = this.d.mc().Sc(r2, r3);
        A(f());
        return r4;
    L6:
        return false;
    }

    @Override // com.yy.framework.core.ui.f
    public void o(boolean r2) {
        if (this.d.mc() == null) goto L6;
        this.d.mc().Tc(r2);
        A(f());
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public void p(boolean r2, AbstractWindow r3) {
        if (r3 != null) goto L5;
    L8:
        A(f());
        return;
    L5:
        if (r3 != f()) goto L7;
        o(r2);
        goto L8
    L7:
        u(r3, true);
        goto L8
    }

    @Override // com.yy.framework.core.ui.f
    public void q(AbstractWindow r2, boolean r3) {
        if (this.d.mc() == null) goto L6;
        this.d.mc().Uc(r2, r3);
        A(f());
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public void r(AbstractWindow r9, boolean r10) {
        if (this.d.mc() == null) goto L6;
        this.d.mc().ad(r9, r10, true, !D(this.d.mc(), r9), true);
        A(r9);
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public void s(AbstractWindow r10, boolean r11, boolean r12) {
        if (this.d.mc() == null) goto L6;
        this.d.mc().bd(r10, r11, true, !D(this.d.mc(), r10), true, r12);
        A(r10);
        return;
    }

    @Override // com.yy.framework.core.ui.f
    public void t(View r2) {
        this.d.xc(r2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.framework.core.ui.f
    public boolean u(AbstractWindow r4, boolean r5) {
        int r1 = 0;
        boolean r2 = false;
        if (r5 == false) goto L13;
        c r6 = this.d.mc();
        if (r6 == null) goto L10;
        G(r6, r4);
        if (r4 == null) goto L9;
        r4.onWindowStateChange((byte) 13);
    L9:
        r2 = r6.cd(r4);
    L10:
        if (r2 == false) goto L12;
        A(f());
    L12:
        return r2;
    L13:
        boolean r7 = false;
    L15:
        if (r1 >= this.d.qc()) goto L20;
        c r3 = this.d.pc(r1);
        if (r3 == null) goto L19;
        G(r3, r4);
        r7 = r7 | r3.cd(r4);
    L19:
        r1 = r1 + 1;
        goto L15
    L20:
        if (r4 == null) goto L22;
        r4.onWindowStateChange((byte) 13);
    L22:
        if (r7 == false) goto L24;
        A(f());
    L24:
        return r7;
    }

    @Override // com.yy.framework.core.ui.f
    public boolean v(AbstractWindow r2) {
        this.d.mc().ed(r2);
        return true;
    }

    @Override // com.yy.framework.core.ui.f
    public void x(boolean r1) {
    }
}
