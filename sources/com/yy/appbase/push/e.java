package com.yy.appbase.push;

import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d0 {

    @NotNull
    public static final e c = null;

    static {
        c = new e();
    }

    private e() {
        super(SwitchType.NO_DISTURB, l.a.f(), null);
    }

    private final void g(boolean r8, boolean r9) {
        l r0 = l.a;
        if (r0.n() == false) goto L10;
        if (r8 == true) goto L7;
        if (r9 == false) goto L7;
        d1.x(r0.e(), System.currentTimeMillis());
        r0.p(c(), r9, r0.g());
        return;
    L7:
        if (r8 == false) goto L13;
        if (r9 == true) goto L14;
        d1.x(r0.e(), -1);
        goto L10
    L14:
        return;
    L13:
        return;
    L10:
        l.q(r0, c(), r9, 0, 4, null);
    }

    @Override // com.yy.appbase.push.d0
    public boolean b() {
        l r0 = l.a;
        boolean r1 = d1.g(r0.f(), false);
        if (r0.n() == false) goto L9;
        if (r1 == false) goto L9;
        if ((System.currentTimeMillis() - d1.n(r0.e(), -1)) <= (r0.g() * 1000)) goto L9;
        e(false);
    L9:
        return d1.g(r0.f(), false);
    }

    @Override // com.yy.appbase.push.d0
    public void d() {
        g(a(), !a());
        e(!a());
    }
}
