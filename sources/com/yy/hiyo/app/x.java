package com.yy.hiyo.app;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public class x implements w {
    private FragmentActivity a;

    public x(FragmentActivity r1) {
        this.a = r1;
    }

    private void d(Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.j, r3);
    }

    public static void e() {
        u.g();
    }

    @Override // com.yy.hiyo.app.w
    public void a(Intent r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        d(r1);
    }

    @Override // com.yy.hiyo.app.w
    public void b(FragmentActivity r5, Intent r6) {
        u.e(r5);
        com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.i, new Object[]{r5, r6});
    }

    @Override // com.yy.hiyo.app.w
    public void c() {
        if (com.yy.base.g.o == true) goto L5;
        return;
    L5:
        if (ServiceManager.v().U(com.yy.hiyo.channel.base.t.class) == null) goto L9;
        ((com.yy.hiyo.channel.base.t) ServiceManager.v().U(com.yy.hiyo.channel.base.t.class)).P();
        return;
    }

    @Override // com.yy.hiyo.app.w
    public void onActivityResult(int r5, int r6, Intent r7) {
        com.yy.base.logger.m.l("MainController", "onActivityResult", new Object[0]);
        com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.n, new Object[]{Integer.valueOf(r5), Integer.valueOf(r6), r7});
    }

    @Override // com.yy.hiyo.app.w
    public void onAppDestroy() {
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.m);
    }

    @Override // com.yy.hiyo.app.w
    public boolean onBackPress() {
        Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.l);
        if ((r0 instanceof Boolean) == true) goto L5;
    L7:
        return false;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.app.w
    public void onStop() {
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.k);
    }
}
