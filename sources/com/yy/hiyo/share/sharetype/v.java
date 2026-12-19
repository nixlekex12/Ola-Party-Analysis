package com.yy.hiyo.share.sharetype;

import android.content.DialogInterface;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.data.FindFriendShareBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.socialplatformbase.data.ShareData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class v extends com.yy.framework.core.k implements l, com.yy.hiyo.share.base.f {
    private int a;
    private UserInfoKS b;
    private String c;
    private int d;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private int j;
    private boolean k;
    private boolean l;
    private int m;
    private com.yy.hiyo.share.sharetype.g n;
    private long o;
    private int p;
    private int q;
    private com.yy.hiyo.share.base.bean.a r;
    private com.yy.appbase.common.e<String> s;
    private String t;

    class a implements Runnable {
        final /* synthetic */ v a;

        a(v r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.EO(this.a).a();
        }
    }

    class b implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ v a;

        b(v r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.size() <= 0) goto L35;
            v.uO(this.a, r3.get(0));
            if (v.tO(this.a) != null) goto L9;
            return;
        L9:
            if (v.vO(this.a) != 0) goto L12;
            v.FO(this.a);
            return;
        L12:
            if (v.vO(this.a) != 1) goto L15;
            v.GO(this.a);
            return;
        L15:
            if (v.vO(this.a) != 2) goto L18;
            v.HO(this.a);
            return;
        L18:
            if (v.vO(this.a) != 3) goto L21;
            v.IO(this.a);
            return;
        L21:
            if (v.vO(this.a) != 4) goto L24;
            v.JO(this.a);
            return;
        L24:
            if (v.vO(this.a) != 5) goto L34;
            v.KO(this.a);
            return;
        L34:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class c implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ v a;

        c(v r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            v.LO(this.a, 1);
            if (v.vO(this.a) != 0) goto L5;
            v.MO(this.a);
            return;
        L5:
            v.wO(this.a, com.yy.appbase.account.b.n());
        }
    }

    class d implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ v a;

        d(v r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            v.LO(this.a, 2);
            if (v.vO(this.a) != 0) goto L5;
            v.MO(this.a);
            return;
        L5:
            v.wO(this.a, com.yy.appbase.account.b.n());
        }
    }

    class e implements com.yy.hiyo.share.base.j {
        final /* synthetic */ v a;

        e(v r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.j
        public void a(int r3) {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
            return;
        L6:
            v.yO(this.a, r3);
            if (v.xO(this.a) != 11) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("page_id", String.valueOf(v.zO(this.a))).p("function_id", "3"));
            v.AO(this.a);
            return;
        L9:
            v.MO(this.a);
        }
    }

    class f implements DialogInterface.OnDismissListener {
        final /* synthetic */ v a;

        f(v r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            v.BO(this.a);
        }
    }

    class g implements com.yy.appbase.service.callback.s {
        final /* synthetic */ v a;

        g(v r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.s
        public void f(FindFriendShareBean r2) {
            v.CO(this.a, r2);
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.logger.m.l("ShareCardTypeController", "getShareForFriend onErr：" + r3.toString(), new Object[0]);
            this.a.NO();
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        }
    }

    class h implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ v c;

        h(v r1, int r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.share.base.c) this.c.getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(this.a, this.b);
        }
    }

    class i implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ v c;

        i(v r1, int r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.share.base.c) this.c.getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(this.a, this.b);
        }
    }

    class j implements Runnable {
        final /* synthetic */ v a;

        j(v r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m0 r0 = new m0("", true, false, null);
            v.DO(this.a).x(r0);
        }
    }

    public v(com.yy.framework.core.m r2) {
        super(r2);
        this.t = "";
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
    }

    static /* synthetic */ void AO(v r0) {
        r0.mP();
    }

    static /* synthetic */ void BO(v r0) {
        r0.resetData();
    }

    static /* synthetic */ void CO(v r0, FindFriendShareBean r1) {
        r0.OO(r1);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h DO(v r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h EO(v r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ void FO(v r0) {
        r0.lP();
    }

    static /* synthetic */ void GO(v r0) {
        r0.WO();
    }

    static /* synthetic */ void HO(v r0) {
        r0.ZO();
    }

    static /* synthetic */ void IO(v r0) {
        r0.YO();
    }

    static /* synthetic */ void JO(v r0) {
        r0.XO();
    }

    static /* synthetic */ void KO(v r0) {
        r0.aP();
    }

    static /* synthetic */ int LO(v r0, int r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ void MO(v r0) {
        r0.fP();
    }

    private void OO(FindFriendShareBean r18) {
        com.yy.hiyo.share.sharetype.g r2 = this.n;
        if (r2 == null) goto L5;
        r2.a();
    L5:
        this.n = null;
        if (r18 != null) goto L8;
        return;
    L8:
        int r3 = r18.template;
        boolean r4 = true;
        if (r3 != 1) goto L12;
        com.yy.hiyo.share.sharetype.g r5 = new s(r18.gameicon, this.b, getServiceManager(), this.mDialogLinkManager);
    L11:
        this.n = r5;
    L27:
        com.yy.hiyo.share.sharetype.g r6 = this.n;
        if (r6 == null) goto L30;
        r6.l(r18.template);
    L31:
        this.n.k(this.m);
        this.n.o(this.mContext, this);
        return;
    L30:
        t r1 = new t(this.b, getServiceManager(), this.mDialogLinkManager);
        this.n = r1;
        r1.m("playwithfriend");
        this.n.l(2);
        goto L31
    L12:
        if (r3 != 2) goto L15;
        r5 = new z(r18.gameicon, r18.gameScore, r18.gameName, this.b, getServiceManager(), this.mDialogLinkManager);
        goto L11
    L15:
        if (r3 != 3) goto L18;
        t r7 = new t(this.b, getServiceManager(), this.mDialogLinkManager);
        this.n = r7;
        r7.k(this.m);
        this.n.m("playwithfriend");
        goto L27
    L18:
        if (r3 != 4) goto L27;
        int r8 = this.m;
        if (r8 == 9) goto L26;
        if (r8 == 3) goto L26;
        if (r8 == 2) goto L26;
        if (r8 == 0) goto L26;
        r4 = false;
    L26:
        r5 = new k(r4, this.b, getServiceManager(), this.mDialogLinkManager);
        goto L11
    }

    private String PO() {
        com.yy.hiyo.share.sharetype.g r0 = this.n;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.h(false);
    }

    private String QO() {
        com.yy.hiyo.share.sharetype.g r0 = this.n;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.i(false);
    }

    private void RO(long r3) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new b(this));
    }

    private void SO(long r3) {
        if (this.m != 11) goto L6;
        mP();
        return;
    L6:
        RO(r3);
    }

    private void TO(String r4) {
        if (this.d >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("page_id", String.valueOf(this.d)).p("function_id", "1").p("share_channel", r4));
    }

    private void UO(int r4, String r5) {
        String r0 = QO();
        com.yy.base.taskexecutor.u.W(new i(this, r4, ShareData.builder().h(r0 + "\n" + PO() + " " + r5).b()));
        TO("9");
    }

    private void VO(String r3) {
        ShareData r4 = ShareData.builder().k(2).j(2).i(QO()).h(PO()).c(r3).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(5, r4);
        TO("1");
    }

    private void WO() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (this.i == false) goto L9;
    L16:
        kP();
        ((g0) getServiceManager().U(g0.class)).Ks(com.yy.appbase.account.b.n(), new g(this));
        return;
    L9:
        if (TextUtils.isEmpty(this.g) == true) goto L16;
        if (TextUtils.isEmpty(this.h) == true) goto L16;
        if (TextUtils.isEmpty(this.f) == true) goto L16;
        nP();
    }

    private void XO() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (TextUtils.isEmpty(this.g) == false) goto L9;
    L14:
        y r0 = new y(this.b, getServiceManager(), this.mDialogLinkManager, this.q);
        this.n = r0;
        r0.o(this.mContext, this);
        this.n.m("game_master");
        return;
    L9:
        if (TextUtils.isEmpty(this.h) == true) goto L14;
        if (TextUtils.isEmpty(this.f) == true) goto L14;
        nP();
    }

    private void YO() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (TextUtils.isEmpty(this.g) == false) goto L9;
    L14:
        kP();
        if (this.l == false) goto L17;
        com.yy.hiyo.share.sharetype.g r0 = new d0(this.b, getServiceManager(), this.mDialogLinkManager);
    L18:
        this.n = r0;
        this.n.o(this.mContext, this);
        this.n.k(this.m);
        this.n.m("invitefriend");
        return;
    L17:
        r0 = new o(this.b, getServiceManager(), this.mDialogLinkManager);
        goto L18
    L9:
        if (TextUtils.isEmpty(this.h) == true) goto L14;
        if (TextUtils.isEmpty(this.f) == true) goto L14;
        nP();
    }

    private void ZO() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (this.j > 0) goto L9;
    L16:
        b0 r0 = new b0(this.j, this.k, this.b, getServiceManager(), this.mDialogLinkManager);
        this.n = r0;
        r0.o(this.mContext, this);
        this.n.m("streak_window");
        return;
    L9:
        if (TextUtils.isEmpty(this.g) == true) goto L16;
        if (TextUtils.isEmpty(this.h) == true) goto L16;
        if (TextUtils.isEmpty(this.f) == true) goto L16;
        nP();
    }

    private void aP() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (TextUtils.isEmpty(this.g) == false) goto L9;
    L14:
        x r0 = new x(this.b, getServiceManager(), this.mDialogLinkManager, this.r);
        this.n = r0;
        r0.o(this.mContext, this);
        this.n.m("ar_game");
        return;
    L9:
        if (TextUtils.isEmpty(this.h) == true) goto L14;
        if (TextUtils.isEmpty(this.f) == true) goto L14;
        nP();
    }

    private void bP(String r6, String r7) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(3, ShareData.builder().k(1).i(QO()).h(QO() + "\n" + PO() + "\n" + r7).e(r6).g(true).b());
        TO("4");
    }

    private void cP(String r5) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(1, ShareData.builder().k(0).j(1).i(QO()).h(PO() + "\n" + r5).g(true).b());
        TO("2");
    }

    private void dP(String r3, String r4) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(6, ShareData.builder().j(1).i(QO()).e(r3).h(PO() + "\n" + r4).c(r4).b());
        TO("7");
    }

    private void eP(int r4, String r5) {
        String r0 = QO();
        com.yy.base.taskexecutor.u.W(new h(this, r4, ShareData.builder().h(r0 + "\n" + PO() + " " + r5).e(this.h).b()));
        TO("5");
    }

    private void fP() {
        kP();
        com.yy.hiyo.share.sharetype.g r0 = this.n;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.n = null;
        t r1 = new t(this.b, getServiceManager(), this.mDialogLinkManager);
        this.n = r1;
        r1.m(this.c);
        this.n.k(this.m);
        this.n.o(this.mContext, this);
    }

    private void gP(String r3, String r4) {
        ShareData r5 = ShareData.builder().k(1).j(2).c(r4).e(r3).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(7, r5);
        TO("13");
    }

    private void hP(String r3, String r4) {
        ShareData r5 = ShareData.builder().k(2).j(2).i(QO()).h(PO()).c(r4).e(r3).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(9, r5);
        TO("6");
    }

    private void iP(String r7, String r8) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(2, ShareData.builder().k(1).j(2).h(QO() + "\n" + PO() + "\n" + r8).e(r7).g(true).b());
        TO("3");
    }

    private void jP(String r5) {
        int r0 = this.p;
        if (r0 != 1) goto L6;
        ShareData.b r1 = ShareData.builder().k(2).j(1);
    L5:
        ShareData r6 = r1.i(QO()).h(PO()).c(r5).b();
    L9:
        if (r6 == null) goto L16;
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(11, r6);
        int r7 = this.p;
        if (r7 != 1) goto L14;
        String r8 = "10";
    L13:
        TO(r8);
        return;
    L14:
        if (r7 != 2) goto L18;
        r8 = "11";
        goto L13
    L18:
        return;
    L16:
        return;
    L6:
        if (r0 != 2) goto L8;
        r1 = ShareData.builder().k(2).j(2);
        goto L5
    L8:
        r6 = null;
        goto L9
    }

    private void lP() {
        com.yy.base.logger.m.l("ShareCardTypeController", "start to show profile share card", new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("page_id", String.valueOf(this.d)).p("function_id", "2"));
        com.yy.hiyo.share.base.o r1 = new com.yy.hiyo.share.base.o();
        r1.a = this.b.avatar + x1.s(75);
        r1.d = this.b.nick;
        r1.e = x0.k(R.string.short_summary_id) + this.b.vid;
        r1.f = x0.k(R.string.tip_profile_share);
        if (this.b.sex != 1) goto L5;
        r1.b = R.drawable.icon_avatar_default_male;
        int r2 = R.drawable.page_profile_share_male_bg;
    L6:
        r1.c = r2;
        r1.g = ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).tv(r1, new e(this), new f(this));
        return;
    L5:
        r1.b = R.drawable.icon_avatar_default_female;
        r2 = R.drawable.page_profile_share_female_bg;
        goto L6
    }

    private void mP() {
        ArrayList r0 = new ArrayList(2);
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.share_to_friend), 3, new c(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.share_to_timeline), 3, new d(this)));
        this.mDialogLinkManager.v(r0, true, true);
    }

    private void nP() {
        if (this.m != (-1)) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("ShareCardTypeController", "shart to share：" + this.m, new Object[0]);
        int r0 = this.m;
        switch(r0) {
            case 0: goto L17;
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L28;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L28;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            default: goto L28;
        };
    L8:
        jP(this.g);
        return;
    L9:
        UO(r0, this.g);
        return;
    L10:
        hP(this.f, this.g);
        return;
    L11:
        gP(this.h, this.g);
        return;
    L12:
        dP(this.f, this.g);
        return;
    L13:
        VO(this.g);
        return;
    L14:
        bP(this.h, this.g);
        return;
    L15:
        iP(this.h, this.g);
        return;
    L16:
        cP(this.g);
        return;
    L17:
        eP(r0, this.g);
        return;
    }

    private void resetData() {
        this.g = "";
        this.f = "";
        this.h = "";
        this.m = -1;
        this.l = false;
    }

    static /* synthetic */ UserInfoKS tO(v r0) {
        return r0.b;
    }

    static /* synthetic */ UserInfoKS uO(v r0, UserInfoKS r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ int vO(v r0) {
        return r0.a;
    }

    static /* synthetic */ void wO(v r0, long r1) {
        r0.RO(r1);
    }

    static /* synthetic */ int xO(v r0) {
        return r0.m;
    }

    static /* synthetic */ int yO(v r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ int zO(v r0) {
        return r0.d;
    }

    protected void NO() {
        com.yy.base.taskexecutor.u.W(new a(this));
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "profile_share";
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r8) {
        this.d = -1;
        long r0 = System.currentTimeMillis();
        if ((r0 - this.o) >= 500) goto L5;
        return;
    L5:
        this.o = r0;
        int r1 = r8.what;
        boolean r2 = false;
        if (r1 != com.yy.framework.core.d.MSG_SHOW_PROFILE_SHARE) goto L17;
        resetData();
        this.d = r8.arg1;
        Object r3 = r8.obj;
        if ((r3 instanceof String) == false) goto L10;
        this.c = (String) r3;
    L10:
        long r4 = com.yy.appbase.account.b.n();
        if (r8.getData() != null) goto L13;
    L15:
        this.a = 0;
    L25:
        SO(r4);
        return;
    L13:
        if (r8.getData().containsKey("uid") == false) goto L15;
        r4 = r8.getData().getLong("uid");
        goto L15
    L17:
        if (r1 != com.yy.framework.core.d.MSG_SHARE_FIND_FRIEND) goto L27;
        this.i = true;
        this.m = r8.arg1;
        this.d = r8.arg2;
        this.a = 1;
        Object r9 = r8.obj;
        if ((r9 instanceof com.yy.appbase.common.e) == false) goto L24;
        this.s = (com.yy.appbase.common.e) r9;
        if (p1.G(this.t) == false) goto L24;
        this.s.onResult(this.t);
        return;
    L24:
        r4 = com.yy.appbase.account.b.n();
        goto L25
    L27:
        if (r1 != com.yy.framework.core.d.MSG_SHARE_STREAK_WIN) goto L36;
        resetData();
        Object r5 = r8.obj;
        if ((r5 instanceof Integer) == false) goto L31;
        this.j = ((Integer) r5).intValue();
    L31:
        this.m = r8.arg1;
        if (r8.arg2 != 1) goto L34;
        r2 = true;
    L34:
        this.k = r2;
        int r10 = 2;
    L43:
        this.a = r10;
        goto L24
    L36:
        if (r1 != com.yy.framework.core.d.MSG_SHARE_INVITE_FRIEND) goto L41;
        if ((r8.obj instanceof q) == false) goto L50;
        resetData();
        q r6 = (q) r8.obj;
        this.m = r6.b;
        this.l = r6.a;
        this.d = r8.arg1;
        this.a = 3;
        this.c = "invitefriend";
        goto L24
    L50:
        return;
    L41:
        if (r1 != com.yy.framework.core.d.MSG_SHARE_GAME_MASTER) goto L45;
        resetData();
        this.m = r8.arg1;
        this.q = r8.arg2;
        r10 = 4;
        goto L43
    L45:
        if (r1 != com.yy.framework.core.d.MSG_SHARE_CARD_AR_GAME) goto L51;
        resetData();
        this.m = r8.arg1;
        this.d = r8.arg2;
        this.a = 5;
        Object r11 = r8.obj;
        if ((r11 instanceof com.yy.hiyo.share.base.bean.a) == false) goto L24;
        this.r = (com.yy.hiyo.share.base.bean.a) r11;
        goto L24
    }

    protected void kP() {
        com.yy.base.taskexecutor.u.W(new j(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.r) goto L6;
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).FA();
        return;
    }

    @Override // com.yy.hiyo.share.sharetype.l
    public void qA(boolean r8) {
        NO();
        if (r8 == true) goto L5;
        return;
    L5:
        com.yy.hiyo.share.sharetype.g r9 = this.n;
        if (r9 == null) goto L12;
        this.f = r9.f();
        this.g = this.n.g();
        this.h = this.n.e();
        sendMessage(com.yy.framework.core.d.SHARE_CARD_INFO, -1, -1, new com.yy.hiyo.share.base.bean.b(this.g, this.n.i(false), this.n.h(false), this.f, this.h));
        com.yy.base.logger.m.l("ShareCardTypeController", "getShareDataSuccess, imageUrl: %s, shortUrl: %s, imagePath: %s", new Object[]{this.f, this.g, this.h});
        com.yy.hiyo.share.sharetype.g r10 = this.n;
        if ((r10 instanceof t) == false) goto L12;
        if (this.s == null) goto L12;
        String r11 = r10.g();
        this.t = r11;
        this.s.onResult(r11);
    L12:
        nP();
    }
}
