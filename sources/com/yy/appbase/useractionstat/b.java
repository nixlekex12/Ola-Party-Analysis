package com.yy.appbase.useractionstat;

import android.app.Dialog;
import android.os.SystemClock;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static com.yy.yylite.commonbase.hiido.a a;
    private static com.yy.yylite.commonbase.hiido.a b;
    private static boolean c;
    private static boolean d;
    private static boolean e;

    class a implements com.yy.framework.core.ui.dialog.frame.YYDialog.b.e {
        a() {
        }

        @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b.e
        public void a(Dialog r1) {
        }

        @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b.e
        public void b(Dialog r2) {
            b.h("", r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.useractionstat.b$b, reason: collision with other inner class name */
    class RunnableC0792b implements Runnable {
        RunnableC0792b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.a() != null) goto L5;
            return;
        L5:
            if (b.a() == b.c()) goto L12;
            b.a().p("startupfinishTime", b.d());
            i.O(b.a());
            if (g.e() == false) goto L9;
            m.l("UserEnterActionStat", b.a().toString(), new Object[0]);
        L9:
            b.b(b.c());
            return;
        }
    }

    public static void A(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("splashJumpTime", f());
        a.p("splashJumpUrl", r3);
        return;
    }

    public static void B() {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("showSplashTIme", f());
        return;
    }

    public static void C() {
        if (a == null) goto L6;
        u.X(new RunnableC0792b(), 8000);
        return;
    }

    static /* synthetic */ com.yy.yylite.commonbase.hiido.a a() {
        return a;
    }

    static /* synthetic */ com.yy.yylite.commonbase.hiido.a b(com.yy.yylite.commonbase.hiido.a r0) {
        a = r0;
        return r0;
    }

    static /* synthetic */ com.yy.yylite.commonbase.hiido.a c() {
        return b;
    }

    static /* synthetic */ String d() {
        return f();
    }

    private static String e(Dialog r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        if ((r3 instanceof com.yy.framework.core.ui.dialog.frame.YYDialog.b) == false) goto L15;
        com.yy.framework.core.ui.dialog.frame.YYDialog.b r4 = (com.yy.framework.core.ui.dialog.frame.YYDialog.b) r3;
        Object r1 = r4.getDismisslistener();
        if (r1 == null) goto L11;
    L9:
        String r2 = r1.toString();
    L14:
        String r5 = r4.getDialogId() + r2;
    L16:
        if (r5 != null) goto L18;
        return "";
    L18:
        return r5.split("@", 2)[0];
    L11:
        if (r4.getCancellistener() == null) goto L13;
        r1 = r4.getCancellistener();
        goto L9
    L13:
        r2 = "";
        goto L14
    L15:
        r5 = "";
        goto L16
    }

    private static String f() {
        return String.valueOf((int) (SystemClock.uptimeMillis() - com.yy.base.g.g));
    }

    public static void g(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("deeplinkJumpTime", f());
        a.p("deeplinkJumpUrl", r3);
        return;
    }

    public static void h(String r2, Dialog r3) {
        if (a != null) goto L5;
        return;
    L5:
        if ((r3 instanceof com.yy.framework.core.ui.dialog.frame.YYDialog.b) == true) goto L7;
    L9:
        a.p("floatwindow", "Dialog:" + e(r3));
        a.p("floatwindowTime", f());
        return;
    L7:
        if (((com.yy.framework.core.ui.dialog.frame.YYDialog.b) r3).getDialogId() != com.yy.framework.core.ui.dialog.frame.g.e) goto L9;
    }

    public static void i(String r2, String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = a;
        if (r4 == null) goto L6;
        r4.p("floatwindow", "FloawToast:" + r3);
        a.p("floatwindowTime", f());
        return;
    }

    public static void j(String r2) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("floatwindowClick", r2);
        a.p("floatwindowClickTime", f());
        return;
    }

    public static void k(String r1, String r2, String r3, String r4) {
        l(r1, r2, r3, r4, "");
    }

    public static void l(String r3, String r4, String r5, String r6, String r7) {
        com.yy.yylite.commonbase.hiido.a r8 = a;
        if (r8 != null) goto L5;
        return;
    L5:
        if (e == true) goto L17;
        e = true;
        r8.p("clickItem", r3);
        if (p1.G(r5) == false) goto L10;
        a.p("clickItemFromPage", r5);
    L10:
        if (p1.G(r4) == false) goto L13;
        a.p("clickItemFromTab", r4);
    L13:
        if (p1.G(r6) == false) goto L15;
        a.p("clickItemFromSubPage", r6);
    L15:
        a.p("clickItemTime", f());
    L17:
        if (p1.G(r5) == false) goto L20;
        a.p("lastClickItemFromPage", r5);
    L20:
        if (p1.G(r4) == false) goto L23;
        a.p("lastClickItemFromTab", r4);
    L23:
        if (p1.G(r6) == false) goto L25;
        a.p("lastClickItemFromSubPage", r6);
    L25:
        a.p("lastClickItemTime", f());
        if (g.e() == false) goto L30;
        m.l("UserEnterActionStat", "onHomeItemClick:%s, tab:%s, page:%s, subPage:%s", new Object[]{r3, r4, r5, r6});
        return;
    }

    public static void m(String r2, String r3) {
        if (a != null) goto L5;
        return;
    L5:
        if (p1.G(r2) == false) goto L8;
        a.p("homeShowDefaultPage", r2);
    L8:
        if (p1.G(r3) == false) goto L12;
        a.p("homeShowDefaultSubPage", r3);
        return;
    }

    public static void n(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (d == true) goto L7;
        d = true;
        r0.p("selectPage", r4);
        a.p("selectPageFrom", r6);
        a.p("selectPageTime", f());
    L7:
        a.p("lastselectPage", r4);
        a.p("lastselectPageFrom", r6);
        a.p("lastselectPageTime", f());
        if (g.e() == false) goto L12;
        m.l("UserEnterActionStat", "onHomePageSelect:%s, subPage:%s, by:%s", new Object[]{r4, r5, r6});
        return;
    }

    public static void o() {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.i() != null) goto L7;
        return;
    L7:
        if (a.i().containsKey("showHomeTime") == true) goto L12;
        a.p("showHomeTime", f());
        return;
    }

    public static void p(String r2) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("homeShowDefaultTab", r2);
        return;
    }

    public static void q(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (c == true) goto L7;
        c = true;
        r0.p("selectTab", r4);
        a.p("selectTabFrom", r5);
        a.p("selectTabTime", f());
    L7:
        a.p("lastSelectTab", r4);
        a.p("lastSelectTabFrom", r5);
        a.p("lastSelectTabTime", f());
        if (g.e() == false) goto L12;
        m.l("UserEnterActionStat", "onHomeTabSelect:%s, by:%s", new Object[]{r4, r5});
        return;
    }

    public static void r() {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("showLoginTime", f());
        return;
    }

    public static void s(int r3) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("loginSuccessTime", f());
        a.p("loginType", String.valueOf(r3));
        return;
    }

    public static void t() {
        if (d1.g("key_user_enter_action_switch", true) == true) goto L5;
        return;
    L5:
        m.l("UserEnterActionStat", "onMainActivit", new Object[0]);
        a = com.yy.yylite.commonbase.hiido.a.o().d("60129260");
        b = com.yy.yylite.commonbase.hiido.a.o().d("60129260");
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.setOnDialogShowCallback(new a());
    }

    public static void u(String r2) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == b) goto L12;
        r0.p("nextWindow", r2);
        a.p("nextWindowTime", f());
        if (g.e() == false) goto L9;
        m.l("UserEnterActionStat", a.toString(), new Object[0]);
    L9:
        i.O(a);
        a = b;
        return;
    }

    public static void v() {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("profileSaveTime", f());
        return;
    }

    public static void w() {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("showProfileTime", f());
        return;
    }

    public static void x(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("pushJumpTime", f());
        a.p("pushJumpUrl", r3);
        return;
    }

    public static void y(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("schemeJumpTime", f());
        a.p("schemeJumpUrl", r3);
        return;
    }

    public static void z(String r2) {
        com.yy.yylite.commonbase.hiido.a r0 = a;
        if (r0 == null) goto L6;
        r0.p("clickSplashClose", r2);
        return;
    }
}
