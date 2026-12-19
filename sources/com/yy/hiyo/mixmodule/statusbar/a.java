package com.yy.hiyo.mixmodule.statusbar;

import android.content.DialogInterface;
import android.os.SystemClock;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.e;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.framework.core.b {
    private DefaultWindow.a a;
    private boolean b;
    private long c;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.statusbar.a$a, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC2107a implements DialogInterface.OnCancelListener {
        final /* synthetic */ a a;

        DialogInterfaceOnCancelListenerC2107a(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
        }
    }

    class b implements DialogInterface.OnDismissListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            AbstractWindow r3 = this.a.getCurrentWindow();
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.isNeedFullScreen() == false) goto L9;
            a.tO(this.a, r3);
            return;
        }
    }

    class c implements DefaultWindow.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.statusbar.a$c$a, reason: collision with other inner class name */
        class C2108a extends u.i {
            final /* synthetic */ c a;

            C2108a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractWindow r0 = this.a.a.getCurrentWindow();
                if (r0 != null) goto L6;
                return;
            L6:
                if (r0.isNeedFullScreen() == true) goto L10;
                if (r0.isNeedHideNavigationBar() == true) goto L10;
                return;
            L10:
                if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == true) goto L12;
                a.tO(this.a.a, r0);
                m.l("AppStatusBarManager", "window layout adjust statusbar!", new Object[0]);
                return;
            L12:
                m.l("AppStatusBarManager", "window layout when has dialog showing!", new Object[0]);
            }
        }

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public void d(boolean r3, int r4, int r5, int r6, int r7) {
            C2108a r8 = new C2108a(this);
            if (a.uO(this.a) == false) goto L7;
            a.vO(this.a, false);
            a.xO(this.a, SystemClock.elapsedRealtime());
            u.X(r8, 0);
            return;
        L7:
            if ((SystemClock.elapsedRealtime() - a.wO(this.a)) <= 500) goto L10;
            a.xO(this.a, SystemClock.elapsedRealtime());
            r8.run();
            m.l("AppStatusBarManager", "window layout adjust statusbar!", new Object[0]);
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void e(DefaultWindow r1) {
            q.i(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    class d extends u.i {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractWindow r0 = this.a.getCurrentWindow();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isNeedFullScreen() == false) goto L9;
            a.tO(this.a, r0);
            return;
        }
    }

    public a(com.yy.framework.core.m r3) {
        super(r3);
        this.c = -1;
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.setGlobalDialogCancelListener(new DialogInterfaceOnCancelListenerC2107a(this));
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.setGlobalDialogDismissListener(new b(this));
        c r4 = new c(this);
        this.a = r4;
        DefaultWindow.addGlobalMonitor(r4);
    }

    static /* synthetic */ void tO(a r0, AbstractWindow r1) {
        r0.yO(r1);
    }

    static /* synthetic */ boolean uO(a r0) {
        return r0.b;
    }

    static /* synthetic */ boolean vO(a r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ long wO(a r2) {
        return r2.c;
    }

    static /* synthetic */ long xO(a r0, long r1) {
        r0.c = r1;
        return r1;
    }

    private void yO(AbstractWindow r3) {
        com.yy.framework.core.ui.b.z(this.mEnvironment.getActivity(), this.mDeviceMgr, r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = r3.a;
        if (r0 != e.e) goto L10;
        if (((Boolean) r3.b).booleanValue() == true) goto L25;
        this.b = true;
        return;
    L25:
        return;
    L10:
        if (r0 != e.d) goto L13;
        u.W(new d(this));
        return;
    L13:
        if (r0 != a0.L) goto L28;
        AbstractWindow r4 = getCurrentWindow();
        if (r4 != null) goto L18;
        return;
    L18:
        if (r4.isNeedFullScreen() == true) goto L22;
        if (r4.isNeedHideNavigationBar() == true) goto L22;
        return;
    L22:
        if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == true) goto L30;
        yO(r4);
        m.l("AppStatusBarManager", "window n_focus_change adjust statusbar!", new Object[0]);
        return;
    L30:
        return;
    }
}
