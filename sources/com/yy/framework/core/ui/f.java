package com.yy.framework.core.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements com.yy.framework.core.t {
    protected final WindowManager.LayoutParams a;
    protected Context b;
    protected boolean c;

    public f() {
        this.a = new WindowManager.LayoutParams();
        this.c = false;
    }

    public abstract void a(View r1);

    public abstract void b();

    public abstract boolean c(AbstractWindow r1);

    public abstract AbstractWindow d();

    public abstract AbstractWindow e();

    public abstract AbstractWindow f();

    public abstract AbstractWindow g(int r1);

    public abstract AbstractWindow h(AbstractWindow r1);

    public abstract void i(AbstractWindow r1, AbstractWindow r2);

    public abstract boolean j(AbstractWindow r1);

    public abstract boolean k(String r1);

    public abstract void l();

    public abstract void m(boolean r1);

    public abstract boolean n(AbstractWindow r1, boolean r2);

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        int r3 = r2.a;
        if (r3 != com.yy.framework.core.e.m) goto L6;
        x(SystemUtils.g((Activity) this.b));
        return;
    L6:
        if (r3 != com.yy.framework.core.e.e) goto L10;
        l();
        return;
    }

    public abstract void o(boolean r1);

    public abstract void p(boolean r1, AbstractWindow r2);

    public abstract void q(AbstractWindow r1, boolean r2);

    public abstract void r(AbstractWindow r1, boolean r2);

    public abstract void s(AbstractWindow r1, boolean r2, boolean r3);

    public abstract void t(View r1);

    public abstract boolean u(AbstractWindow r1, boolean r2);

    public abstract boolean v(AbstractWindow r1);

    public void w(Context r3) {
        this.b = r3;
        WindowManager.LayoutParams r4 = this.a;
        r4.width = -1;
        r4.height = -1;
        r4.format = -3;
        r4.type = 1003;
        r4.flags = ((r4.flags | 8) | 131072) & (-129);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.m, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
    }

    public abstract void x(boolean r1);
}
