package com.yy.hiyo.module.setting.main;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.env.YYGlideModule;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r0;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.module.setting.account.PasswordManageWindow;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.framework.core.k implements com.yy.hiyo.module.setting.main.a {
    private SettingWindow a;
    private com.yy.hiyo.module.push.tip.b b;
    private int c;
    private int d;
    private WeakReference<AbstractWindow> f;

    class a implements h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ b b;

        a(b r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("SettingController", "choose feedback!", new Object[0]);
            if (this.a == false) goto L6;
            this.b.sendMessage(com.yy.hiyo.main.msg.a.z, -1, 1);
            b.xO(true, false, false);
        L9:
            b.yO(this.b);
            return;
        L6:
            if (com.yy.appbase.account.b.n() <= 0) goto L8;
            com.yy.hiyo.push.base.g.d().mo790getPushHelper().c(Long.valueOf(com.yy.appbase.account.b.n()));
        L8:
            this.b.sendMessage(s0.b, 1, -1, null);
            b.xO(false, true, false);
            goto L9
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
            com.yy.base.logger.m.l("SettingController", "choose SignOut!", new Object[0]);
            if (this.a == true) goto L5;
            b.xO(false, false, false);
        L9:
            b.yO(this.b);
            return;
        L5:
            if (com.yy.appbase.account.b.n() <= 0) goto L7;
            com.yy.hiyo.push.base.g.d().mo790getPushHelper().c(Long.valueOf(com.yy.appbase.account.b.n()));
        L7:
            this.b.sendMessage(s0.b, 1, -1, null);
            b.xO(false, true, false);
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.setting.main.b$b, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC2153b implements DialogInterface.OnCancelListener {
        final /* synthetic */ b a;

        DialogInterfaceOnCancelListenerC2153b(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r4) {
            com.yy.base.logger.m.l("SettingController", "choose cancel!", new Object[0]);
            b.xO(false, false, true);
        }
    }

    class c implements Runnable {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ b b;

        c(b r1, AbstractWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) != null) goto L5;
            return;
        L5:
            if (b.zO(this.b).get() != this.a) goto L9;
            b.AO(this.b).p(false, this.a);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ b b;

        d(b r1, AbstractWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) != null) goto L5;
            return;
        L5:
            if (b.zO(this.b).get() != this.a) goto L9;
            b.BO(this.b).p(false, this.a);
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        e(boolean r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            if (this.a == false) goto L7;
            int r1 = 1;
        L5:
            r0.f("ifield", r1);
        L12:
            r0.h("perftype", "ssignout");
            com.yy.yylite.commonbase.hiido.i.M(r0);
            return;
        L7:
            if (this.b == false) goto L10;
            r1 = 2;
            goto L5
        L10:
            if (this.c == false) goto L12;
            r1 = 3;
            goto L5
        }
    }

    class f implements Runnable {
        final /* synthetic */ String[] a;
        final /* synthetic */ b b;

        f(b r1, String[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a[0] = YYGlideModule.c();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("SettingController", e);
        }
    }

    class g implements Runnable {
        final /* synthetic */ String[] a;
        final /* synthetic */ b b;

        g(b r1, String[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a[0] != null) goto L6;
            return;
        L6:
            if (b.tO(this.b) != null) goto L8;
            return;
        L8:
            if (b.tO(this.b).getPager() == null) goto L12;
            b.tO(this.b).getPager().Ic(this.a[0]);
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            r0.c();
            r0.a(com.yy.base.g.b);
        }
    }

    class i implements Runnable {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    class j implements h0 {
        final /* synthetic */ b a;

        j(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            if (b.uO(this.a) == null) goto L6;
            b.CO(this.a).a();
            d1.u(com.yy.appbase.account.b.n() + "notification_show_tag", false);
            return;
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
            com.yy.hiyo.module.push.tip.b.uO((Activity) b.DO(this.a));
        }
    }

    class k implements DialogInterface.OnCancelListener {
        final /* synthetic */ b a;

        k(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r3) {
            if (b.EO(this.a) == null) goto L6;
            b.FO(this.a).a();
            d1.u(com.yy.appbase.account.b.n() + "notification_show_tag", false);
            return;
        }
    }

    class l implements x {
        final /* synthetic */ b a;

        class a implements Runnable {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j1.e(b.JO(this.a.a), x0.k(R.string.clear_cache_success));
                b.vO(this.a.a).a();
                b.wO(this.a.a, "");
            }
        }

        l(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            if (b.GO(this.a) != null) goto L5;
            return;
        L5:
            b.HO(this.a).a();
            com.yy.appbase.e.e();
            z.i().l(y.a(a0.V));
            b.IO(this.a).x(new m0());
            u.X(new a(this), 1500);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    class m implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ b b;

        m(b r1, com.yy.hiyo.channel.base.service.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.e());
        }
    }

    public b(com.yy.framework.core.m r2) {
        super(r2);
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.module.push.tip.b(r2);
    L5:
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    static /* synthetic */ com.yy.framework.core.ui.f AO(b r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ com.yy.framework.core.ui.f BO(b r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h CO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context DO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h EO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h FO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h GO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h HO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h IO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context JO(b r0) {
        return r0.mContext;
    }

    private void KO() {
        if (MO() == false) goto L6;
        this.a.getPager().setMatchGenderVisible(0);
        bP();
        return;
    L6:
        if (d1.e(com.yy.appbase.account.b.n() + "match_gender") == false) goto L8;
        d1.t(com.yy.appbase.account.b.n() + "match_gender");
    L8:
        this.a.getPager().setMatchGenderVisible(8);
    }

    private boolean LO() {
        com.yy.base.logger.m.l("SettingController", "用户的注册国家信息:" + com.yy.hiyo.login.account.m.q().n().registerCountry, new Object[0]);
        if (com.yy.hiyo.login.account.m.q().n() != null) goto L5;
    L11:
        return false;
    L5:
        if ("in".equals(com.yy.hiyo.login.account.m.q().n().registerCountry) == false) goto L11;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("SettingController", "用户的注册国家是印度", new Object[0]);
        return true;
    L12:
        return true;
    }

    private boolean MO() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L8;
        r2 r1 = ((q2) r0).a();
        if (r1 != null) goto L7;
        return true;
    L7:
        return r1.f;
    L8:
        return true;
    }

    private void RO() {
        if (com.yy.base.env.l.G() == false) goto L6;
        return;
    L6:
        if (this.a != null) goto L9;
        return;
    L9:
        if (d1.g("privacy_recommend_discover", true) == true) goto L11;
        SettingWindow r0 = this.a;
        int r1 = 8;
    L14:
        r0.setPrivacyRedPoint(r1);
        return;
    L11:
        if (LO() == false) goto L16;
        r0 = this.a;
        r1 = 0;
        goto L14
    }

    private void SO(com.yy.hiyo.channel.base.service.j r3) {
        TO(r3, this.mDialogLinkManager, new m(this, r3));
    }

    private void TO(com.yy.hiyo.channel.base.service.j r8, com.yy.framework.core.ui.dialog.frame.h r9, h0 r10) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 != null) goto L6;
        r10.onOk();
        return;
    L6:
        com.yy.base.logger.m.l("SettingController", "showConfirmDialog", new Object[0]);
        if (com.yy.base.env.l.n() != "radio") goto L10;
        String r11 = x0.k(R.string.tips_radio_close);
    L16:
        r9.x(new f0(r11, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, r10));
        return;
    L10:
        GameInfo r12 = ((com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r8.R2().yf().getPluginId());
        String r1 = x0.k(R.string.default_chat_room_name);
        if (r12 != null) goto L13;
    L15:
        r11 = x0.l(R.string.tips_other_game_close, new Object[]{r1});
        goto L16
    L13:
        if (r12.getGname() == null) goto L15;
        r1 = r12.getGname();
        goto L15
    }

    private native void UO();

    private void VO() {
        if (r0.a(com.yy.base.g.b) == false) goto L5;
        return;
    L5:
        if (d1.g(com.yy.appbase.account.b.n() + "notification_show_tag", true) == false) goto L11;
        f0 r0 = new f0(x0.k(R.string.notification_dialog_title), x0.k(R.string.date_picker_confirm), x0.k(R.string.notification_dialog_cancel), true, false, new j(this));
        r0.c(new k(this));
        com.yy.framework.core.ui.dialog.frame.h r1 = this.mDialogLinkManager;
        if (r1 == null) goto L12;
        r1.x(r0);
        return;
    L12:
        return;
    }

    private static void WO(boolean r1, boolean r2, boolean r3) {
        u.q(new e(r2, r1, r3));
    }

    private void XO() {
        String[] r0 = {null};
        u.t(new f(this, r0), new g(this, r0));
    }

    private void YO(String r2) {
        SettingWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPager() == null) goto L9;
        this.a.getPager().Ic(r2);
        return;
    }

    private void ZO() {
        aP();
        KO();
    }

    private void aP() {
        SettingWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPager() == null) goto L9;
        this.a.getPager().Jc();
        return;
    }

    private void bP() {
        if (d1.e(com.yy.appbase.account.b.n() + "match_gender") == false) goto L6;
        int r0 = d1.l(com.yy.appbase.account.b.n() + "match_gender", 0);
        this.c = r0;
        OO(r0);
        return;
    }

    private void t() {
        com.yy.base.logger.m.l("SettingController", "finish", new Object[0]);
        AbstractWindow r1 = getCurrentWindow();
        WeakReference<AbstractWindow> r2 = this.f;
        if (r2 != null) goto L5;
        AbstractWindow r3 = null;
    L6:
        boolean r4 = true;
        if (r3 == null) goto L13;
        com.yy.framework.core.ui.f r5 = this.mWindowMgr;
        if (r1 != r3) goto L11;
        boolean r6 = true;
    L12:
        r5.p(r6, r3);
        goto L13
    L11:
        r6 = false;
    L13:
        SettingWindow r7 = this.a;
        if (r7 == null) goto L20;
        com.yy.framework.core.ui.f r8 = this.mWindowMgr;
        if (r1 == r7) goto L19;
        r4 = false;
    L19:
        r8.p(r4, r7);
    L20:
        this.a = null;
        this.f = null;
        this.c = 0;
        return;
    L5:
        r3 = r2.get();
        goto L6
    }

    static /* synthetic */ SettingWindow tO(b r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h uO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h vO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ void wO(b r0, String r1) {
        r0.YO(r1);
    }

    static /* synthetic */ void xO(boolean r0, boolean r1, boolean r2) {
        WO(r0, r1, r2);
    }

    static /* synthetic */ void yO(b r0) {
        r0.t();
    }

    static /* synthetic */ WeakReference zO(b r0) {
        return r0.f;
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void CE() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "privacy"));
        sendMessage(com.yy.appbase.a.E);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void G1() {
        sendMessage(com.yy.hiyo.user.base.e.a);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "blacklist"));
    }

    public void NO(int r6) {
        this.d = r6;
        g1.a.e(this.mContext, "Live" + com.yy.appbase.account.b.n(), 0).edit().putInt("AudienceCodeRateMode", r6).apply();
        z.i().l(y.b(v2.a, Integer.valueOf(r6)));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "view_mode_pop").p("item", String.valueOf(r6 + 1)));
    }

    public void OO(int r4) {
        SettingWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPager() != null) goto L8;
        return;
    L8:
        if (r4 != 0) goto L11;
        com.yy.hiyo.module.setting.main.e r1 = this.a.getPager();
        int r2 = R.string.sex_all;
    L10:
        r1.Kc(r2);
    L16:
        this.c = r4;
        com.yy.base.logger.m.l("SettingController", "onMatchGenderSelect selectGender = %d", new Object[]{Integer.valueOf(r4)});
        return;
    L11:
        if (r4 != 1) goto L14;
        r1 = this.a.getPager();
        r2 = R.string.sex_woman;
        goto L10
    L14:
        if (r4 != 2) goto L16;
        r1 = this.a.getPager();
        r2 = R.string.sex_man;
        goto L10
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void Og() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "clear_cache"));
        if (this.mDialogLinkManager != null) goto L5;
        return;
    L5:
        e0 r0 = new e0();
        r0.p(true);
        r0.q(x0.k(R.string.clear_cache_tips));
        r0.o(x0.k(R.string.dialog_btn_no));
        r0.s(x0.k(R.string.dialog_btn_yes));
        r0.n(new l(this));
        this.mDialogLinkManager.x(r0);
    }

    public void PO() {
        AbstractWindow r0 = getCurrentWindow();
        v.r().a(s0.u);
        u.W(new d(this, r0));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "reset_password_click"));
    }

    public void QO() {
        AbstractWindow r0 = getCurrentWindow();
        v.r().a(s0.t);
        u.W(new c(this, r0));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "set_password_click"));
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void Qy() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "follow_click").p("user_role", "-1").p("gid", "");
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("mode_key", r1));
        sendMessage(com.yy.hiyo.main.msg.a.B);
        return;
    L5:
        r1 = "2";
        goto L6
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void R9() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.x(new com.yy.hiyo.module.coderate.c(this, this.d));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "view_mode_click"));
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void Vf() {
        if (this.mDialogLinkManager != null) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "matching_gender_show"));
        this.mDialogLinkManager.x(new com.yy.hiyo.module.matchgender.a(this, this.c));
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void W6() {
        com.yy.base.logger.m.l("SettingController", "onAccountSwitchClick", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r2 = r1.T0();
        if (r2 == null) goto L10;
        SO(r2);
        return;
    L10:
        v.r().b(s0.n, 14);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void dJ() {
        sendMessage(com.yy.appbase.a.t);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void gC() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "about_version"));
        sendMessage(com.yy.hiyo.main.msg.a.y);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r6) {
        super.handleMessage(r6);
        int r0 = r6.what;
        if (r0 != com.yy.framework.core.d.SHOW_WINDOW_SETTING) goto L16;
        com.yy.base.logger.m.l("SettingController", "SHOW_WINDOW_SETTING", new Object[0]);
        if (this.a == null) goto L7;
        com.yy.base.logger.m.l("SettingController", "mWindow is not null, so pop it", new Object[0]);
        this.mWindowMgr.p(false, this.a);
    L7:
        this.a = new SettingWindow(this.mContext, this);
        ZO();
        UO();
        this.mWindowMgr.r(this.a, true);
        if (r6.arg1 != 1) goto L13;
        if (d1.e(com.yy.appbase.account.b.n() + "match_gender") == true) goto L13;
        d1.w(com.yy.appbase.account.b.n() + "match_gender", 0);
        return;
    L13:
        if (r6.arg1 != 2) goto L20;
        R9();
        return;
    L20:
        return;
    L16:
        if (r0 != com.yy.hiyo.main.msg.a.C) goto L22;
        qq();
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r1) {
        return super.handleMessageSync(r1);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void ki() {
        sendMessage(com.yy.hiyo.user.base.e.f996J);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        if (r0 != com.yy.framework.core.e.e) goto L10;
        if (getCurrentWindow() == this.a) goto L7;
        return;
    L7:
        if (((Boolean) r3.b).booleanValue() == false) goto L16;
        u.t(new h(this), new i(this));
        return;
    L16:
        return;
    L10:
        if (r0 != com.yy.framework.core.e.q) goto L18;
        com.yy.base.logger.m.l("SettingController", "receive login success notify", new Object[0]);
        if (getCurrentWindow() != this.a) goto L19;
        t();
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void onBack() {
        AbstractWindow r0 = getCurrentWindow();
        if (r0 != this.a) goto L5;
        t();
        return;
    L5:
        WeakReference<AbstractWindow> r1 = this.f;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.get() != r0) goto L13;
        this.f = null;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (this.a != r3) goto L5;
        this.a = null;
        this.c = 0;
        return;
    L5:
        WeakReference<AbstractWindow> r0 = this.f;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r3 != r0.get()) goto L13;
        this.f = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
        VO();
        XO();
        RO();
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void qq() {
        WeakReference<AbstractWindow> r0 = this.f;
        if (r0 != null) goto L5;
        AbstractWindow r1 = null;
    L6:
        if (r1 != null) goto L8;
    L10:
        PasswordManageWindow r2 = new PasswordManageWindow(this.mContext, this);
        this.f = new WeakReference(r2);
        this.mWindowMgr.r(r2, true);
        return;
    L8:
        if (r1.isAttachToWindow() == false) goto L10;
        this.mWindowMgr.p(false, r1);
        this.f = null;
        goto L10
    L5:
        r1 = r0.get();
        goto L6
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void s8() {
        sendMessage(com.yy.hiyo.main.msg.a.w);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void ui() {
        sendMessage(com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG);
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void v9() {
        boolean r0 = false;
        com.yy.base.logger.m.l("SettingController", "onSignOutclicked!", new Object[0]);
        String r1 = x0.k(R.string.tips_login_out_confirm);
        String r2 = x0.k(R.string.login_feedback);
        String r4 = x0.k(R.string.btn_sign_out);
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r5 instanceof LoginTypeConfigData) == false) goto L5;
        LoginTypeConfigData r6 = (LoginTypeConfigData) r5;
    L7:
        if (r6 != null) goto L9;
    L13:
        String r8 = r1;
        String r10 = r2;
        String r9 = r4;
    L14:
        f0 r3 = new f0(r8, r9, r10, true, true, new a(this, !r0));
        r3.c(new DialogInterfaceOnCancelListenerC2153b(this));
        this.mDialogLinkManager.x(r3);
        return;
    L9:
        if (r6.hasException(com.yy.appbase.account.b.o()) == false) goto L13;
        if (p1.E(r6.logoutExceptionDes) == true) goto L13;
        String r7 = x0.k(R.string.btn_cancel);
        String r11 = x0.k(R.string.btn_sign_out);
        r8 = r6.logoutExceptionDes;
        r10 = r11;
        r9 = r7;
        r0 = true;
        goto L14
    L5:
        r6 = null;
        goto L7
    }

    @Override // com.yy.hiyo.module.setting.main.a
    public void yf() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.q.e;
        Bundle r1 = new Bundle();
        r1.putString("source", "2");
        r0.setData(r1);
        sendMessage(r0);
    }
}
