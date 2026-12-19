package com.yy.hiyo.home.base.startup;

import android.content.Intent;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.wake.AppWakeStat;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.app.w;
import com.yy.hiyo.app.x;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.newhome.v5.HomeNaviType;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    private final FragmentActivity a;
    private w b;
    private boolean c;
    private boolean d;

    @Nullable
    private Boolean e;
    private long f;

    public e(FragmentActivity r2) {
        this.a = r2;
        if (this.b != null) goto L6;
        this.b = new x(r2);
        return;
    }

    private boolean b() {
        boolean r1 = !e();
        ServiceManager r3 = ServiceManager.v();
        if (r1 == true) goto L5;
    L12:
        ToastUtils.q(this.a, x0.k(R.string.app_exit), 0);
        return false;
    L5:
        if (r3.b(com.yy.hiyo.newhome.v5.d.class) == false) goto L12;
        com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) r3.U(com.yy.hiyo.newhome.v5.d.class);
        HomeNaviType r2 = r0.M().getCurrentNaviType();
        if (r2 != HomeNaviType.GAME) goto L9;
    L10:
        r0.m5(TabType.LIVE, null);
        return true;
    L9:
        if (r2 != HomeNaviType.DISCOVER) goto L12;
        goto L10
    }

    private boolean c() {
        if (this.e != null) goto L6;
        this.e = Boolean.valueOf(d1.g("new_for_v4_handle_back_press", true));
        d1.u("new_for_v4_handle_back_press", false);
    L6:
        if (this.e.booleanValue() == true) goto L9;
        return false;
    L9:
        if (com.yy.appbase.kvomodule.e.n() == true) goto L11;
    L22:
        return false;
    L11:
        if (com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class) == null) goto L22;
        if (((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).v() == null) goto L22;
        if (((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).v().size() > 0) goto L22;
        boolean r0 = e();
        com.yy.hiyo.newhome.v5.d r1 = (com.yy.hiyo.newhome.v5.d) ServiceManager.v().U(com.yy.hiyo.newhome.v5.d.class);
        if (r0 == true) goto L22;
        if (r1.M().getCurrentNaviType() == HomeNaviType.GAME) goto L22;
        r1.ZK(null);
        return true;
    }

    private boolean d() {
        if (c() == false) goto L6;
        return true;
    L6:
        Boolean r0 = this.e;
        if (r0 == null) goto L13;
        if (r0.booleanValue() == false) goto L13;
        return false;
    L13:
        return b();
    }

    private boolean e() {
        ServiceManager r0 = ServiceManager.v();
        if (r0.y() == true) goto L5;
    L14:
        return true;
    L5:
        if (r0.u() == null) goto L14;
        if (r0.u().k2() == null) goto L14;
        if (r0.u().k2().f() == null) goto L14;
        if (com.yy.appbase.constant.b.c(r0.u().k2().f().getName()) == false) goto L14;
        return false;
    }

    private void q() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isTranslucent(null) == false) goto L6;
        r0.setTranslucent(this.a, null, true, 0, null);
        return;
    L6:
        if (r0.isSupportStatusBar() == false) goto L19;
        int r3 = d1.l("status_bar_mode", 0);
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L15;
        r0.setInitTransparentState(this.a, false, true);
        return;
    L15:
        if (r3 != 2) goto L23;
        r0.setInitTransparentState(this.a, false, false);
        return;
    L23:
        return;
    L10:
        if (r0.setInitTransparentState(this.a, true, false) == false) goto L12;
        d1.w("status_bar_mode", 1);
        return;
    L12:
        d1.w("status_bar_mode", 2);
        return;
    }

    public int a(KeyEvent r4) {
        if (com.yy.base.g.o == true) goto L6;
        return 0;
    L6:
        if (r4.getKeyCode() == 4) goto L8;
    L13:
        return 0;
    L8:
        if (r4.getAction() != 1) goto L13;
        Object r5 = v.r().m(com.yy.framework.core.d.SYNC_MSG_BACK_KEY_EVENT, r4);
        if ((r5 instanceof Integer) == false) goto L13;
        return ((Integer) r5).intValue();
    }

    public void f(int r4, int r5, Intent r6) {
        com.yy.base.logger.m.l("MainActivityProxy", "requestCode:%d!", new Object[]{Integer.valueOf(r4)});
        this.b.onActivityResult(r4, r5, r6);
    }

    public boolean g() {
        if (this.b.onBackPress() == false) goto L7;
        com.yy.base.logger.m.l("MainActivityProxy", "onBackPressed true!", new Object[0]);
        return true;
    L7:
        if ((System.currentTimeMillis() - this.f) > 2000) goto L9;
        com.yy.base.logger.m.l("MainActivityProxy", "onBackPressed2 false!", new Object[0]);
        this.b.c();
        return false;
    L9:
        if (d() == true) goto L11;
        this.f = System.currentTimeMillis();
    L11:
        com.yy.base.logger.m.l("MainActivityProxy", "onBackPressed2 true!", new Object[0]);
        return true;
    }

    public void h(Intent r4) {
        com.yy.base.logger.m.l("MainActivityProxy", "onCreate!", new Object[0]);
        this.b.b(this.a, r4);
        com.yy.appbase.thirdreport.h.a.m(this.a);
        q();
        AppWakeStat.a.C(r4);
    }

    public void i() {
        com.yy.base.logger.m.l("MainActivityProxy", "onDestroy!", new Object[0]);
        this.b.onAppDestroy();
    }

    public void j(Intent r4) {
        com.yy.base.logger.m.l("MainActivityProxy", "onNewIntent!", new Object[0]);
        this.b.a(r4);
        AppWakeStat.a.D(r4);
    }

    public void k() {
        com.yy.base.logger.m.l("MainActivityProxy", "onPause!", new Object[0]);
        this.c = true;
        com.yy.base.g.t = false;
        com.yy.appbase.e.i(false);
        com.yy.base.utils.filestorage.b.l().A(false);
        z.i().l(new y(com.yy.framework.core.e.e, Boolean.valueOf(com.yy.base.g.t)));
        com.yy.yylite.commonbase.hiido.i.A(this.a, 1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035569").p("function_id", "outapp"));
        com.yy.base.env.l.N(false);
    }

    public void l() {
        com.yy.base.logger.m.l("MainActivityProxy", "onResume!", new Object[0]);
        if (this.c == false) goto L5;
        com.yy.base.utils.filestorage.b.l().A(true);
    L5:
        this.c = false;
        com.yy.base.g.t = true;
        com.yy.appbase.e.i(true);
        if (com.yy.base.g.o == true) goto L8;
    L12:
        z.i().l(new y(com.yy.appbase.notify.a.u, Boolean.valueOf(com.yy.base.g.t)));
        com.yy.yylite.commonbase.hiido.i.B(com.yy.appbase.account.b.n(), this.a);
        com.yy.hiyo.applicationroute.stat.b.f();
        AppWakeStat.a.E();
        return;
    L8:
        if (com.yy.base.utils.g.e() == true) goto L10;
    L11:
        z.i().l(new y(com.yy.framework.core.e.e, Boolean.valueOf(com.yy.base.g.t)));
        com.yy.base.env.l.N(true);
        goto L12
    L10:
        if (d1.g("force_not_notify_winndow_shown_from_env", false) == true) goto L12;
        goto L11
    }

    public void m() {
        com.yy.base.logger.m.l("MainActivityProxy", "onStart!", new Object[0]);
        if (this.d == false) goto L5;
        v.r().a(com.yy.framework.core.d.MSG_PRCESS_HOT_OPEN);
        z.i().l(y.a(a0.w0));
    L5:
        p(false);
    }

    public void n() {
        com.yy.base.logger.m.l("MainActivityProxy", "onStop!", new Object[0]);
        this.b.onStop();
        z.i().l(new y(a0.u));
        AppWakeStat.a.F();
    }

    public void o(boolean r5) {
        z.i().l(new y(a0.L, Boolean.valueOf(r5)));
        com.yy.framework.core.ui.dialog.frame.h.q(r5);
    }

    public void p(boolean r1) {
        this.d = r1;
    }
}
