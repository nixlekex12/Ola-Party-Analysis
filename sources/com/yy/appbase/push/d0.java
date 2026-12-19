package com.yy.appbase.push;

import com.yy.base.utils.d1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d0 {

    @NotNull
    private SwitchType a;

    @NotNull
    private String b;

    private d0(SwitchType r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ d0(SwitchType r1, String r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public final boolean a() {
        return b();
    }

    public boolean b() {
        return d1.g(this.b, true);
    }

    @NotNull
    public final SwitchType c() {
        return this.a;
    }

    public void d() {
        f(!a());
        e(a());
        l.q(l.a, this.a, a(), 0, 4, null);
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.logger.m.l("PushSwitch", this.a + ".toString(): status : " + a(), new Object[0]);
        return;
    }

    public final void e(boolean r2) {
        d1.u(this.b, r2);
    }

    public final void f(boolean r1) {
        e(r1);
    }
}
