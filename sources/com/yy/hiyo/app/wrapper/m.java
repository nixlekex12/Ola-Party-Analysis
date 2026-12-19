package com.yy.hiyo.app.wrapper;

import android.os.SystemClock;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class m extends c {
    private int b;
    private long c;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ m c;

        a(m r1, int r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.s(this.c, this.a, this.b);
        }
    }

    m() {
        this.b = -1;
        this.c = -1;
    }

    static /* synthetic */ void s(m r0, int r1, boolean r2) {
        r0.u(r1, r2);
    }

    private void t(int r3, boolean r4) {
        int r0 = d1.l("window_image_release_delay_time", 500);
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        if (r0 <= 0) goto L7;
        u.X(new a(this, r3, r4), r0);
        return;
    L7:
        u(r3, r4);
    }

    private void u(int r11, boolean r12) {
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt handleMemoryWarn!", new Object[0]);
        if (this.b != (-1)) goto L19;
        com.yy.appbase.abtest.i r1 = com.yy.appbase.abtest.newab.d.K.getTest();
        if (r1 != null) goto L7;
    L18:
        this.b = d1.l("memopt_windowimage_type", 0);
        goto L19
    L7:
        if (r1.isValid() == false) goto L18;
        if (com.yy.appbase.abtest.newab.a.d.equals(r1) == false) goto L12;
        this.b = 1;
        goto L19
    L12:
        if (com.yy.appbase.abtest.newab.a.f.equals(r1) == false) goto L15;
        this.b = 2;
        goto L19
    L15:
        if (com.yy.appbase.abtest.newab.a.g.equals(r1) == false) goto L17;
        this.b = 3;
        goto L19
    L17:
        this.b = 0;
    L19:
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt type:%d!", new Object[]{Integer.valueOf(this.b)});
        int r2 = this.b;
        if (r2 == 2) goto L23;
        if (r2 == 3) goto L23;
        return;
    L23:
        if (r12 == false) goto L25;
    L34:
        boolean r13 = true;
    L35:
        if (r13 == true) goto L38;
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt not needRecycle!", new Object[0]);
        return;
    L38:
        AbstractWindow r14 = b().f();
        if (r14 != null) goto L41;
    L68:
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt cur window is transparent!", new Object[0]);
        return;
    L41:
        if (r14.isTransparent() == true) goto L68;
        if (com.yy.base.utils.g.e() == false) goto L46;
    L51:
        ArrayList r15 = new ArrayList();
        AbstractWindow r16 = b().h(r14);
        if (r16 == null) goto L56;
    L53:
        r15.add(r16);
        r16 = b().h(r16);
        if (r16 != null) goto L53;
    L56:
        if (r15.size() <= 0) goto L79;
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt window size:%d!", new Object[]{Integer.valueOf(r15.size())});
        this.c = SystemClock.uptimeMillis();
        Iterator r17 = r15.iterator();
        int r18 = 0;
    L59:
        if (r17.hasNext() == false) goto L65;
        AbstractWindow r3 = (AbstractWindow) r17.next();
        if ("ChannelWindow".equals(r3.getName()) == true) goto L59;
        if ("Game".equals(r3.getName()) == true) goto L59;
        r18 = r18 + com.yy.base.memoryrecycle.views.k.d(r3);
        com.yy.base.logger.m.l("MemoryOpt", "recycleAllImageView in win:%s, reycleNum:%d", new Object[]{r3.getName(), Integer.valueOf(r18)});
        goto L59
    L65:
        if (r18 <= 0) goto L80;
        com.yy.appbase.util.i.c("MemImageRecycleByWindow", r18, SystemClock.uptimeMillis() - this.c);
        return;
    L80:
        return;
    L79:
        return;
    L46:
        if (this.c <= 0) goto L51;
        if ((SystemClock.uptimeMillis() - this.c) >= 60000) goto L51;
        com.yy.base.logger.m.l("MemoryOpt", "WinImageOpt last reycle in 30s!", new Object[0]);
        return;
    L25:
        if (com.yy.base.env.l.t0 == true) goto L34;
        if (r2 == 2) goto L29;
    L33:
        r13 = false;
        goto L35
    L29:
        if (com.yy.base.g.a() == 3) goto L33;
        if (r11 <= 5) goto L33;
        goto L33
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void p(int r2) {
        t(r2, false);
    }
}
