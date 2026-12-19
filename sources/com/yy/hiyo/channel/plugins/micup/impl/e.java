package com.yy.hiyo.channel.plugins.micup.impl;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.hiyo.channel.plugins.micup.base.a implements com.yy.hiyo.channel.plugins.micup.interfaces.e, com.yy.hiyo.channel.plugins.micup.panel.c {
    private com.yy.hiyo.channel.plugins.micup.panel.b j;
    private int k;
    private com.yy.hiyo.channel.module.follow.b l;
    private int m;
    private long n;
    private com.yy.hiyo.channel.plugins.micup.interfaces.h o;

    class a implements com.yy.hiyo.channel.plugins.micup.interfaces.h {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void a(com.yy.hiyo.channel.plugins.micup.bean.e r9) {
            com.yy.base.featurelog.d.b("FTMicUpPanel", "data change notify identify result: %s", new Object[]{r9});
            int r1 = r9.d();
            com.yy.base.featurelog.d.b("FTMicUpPanel", "song identify state: %s", new Object[]{Integer.valueOf(r1)});
            if (r1 != 2) goto L5;
            e r10 = this.a;
            r10.O(r10.p().n());
        L20:
            com.yy.hiyo.channel.plugins.micup.j.c(e.y(this.a), e.z(this.a), e.A(this.a), System.currentTimeMillis(), e.B(this.a));
            return;
        L5:
            if (r1 == 3) goto L11;
            if (r1 != 4) goto L20;
            ToastUtils.l(this.a.o(), R.string.short_tips_mic_up_identify_error);
            goto L20
        L11:
            if (this.a.p().n() == false) goto L18;
            PlayerInfo r11 = r9.a();
            if (r11 != null) goto L15;
        L17:
            this.a.M(true);
            goto L20
        L15:
            if (r11.getLife() != 0) goto L17;
            this.a.K();
            goto L20
        L18:
            this.a.M(false);
            goto L20
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void b(int r4) {
            com.yy.base.featurelog.d.b("FTMicUpPanel", "next round notify current round: %s,server round: %s", new Object[]{Integer.valueOf(e.v(this.a)), Integer.valueOf(r4)});
            if (e.v(this.a) == r4) goto L9;
            Bundle r0 = new Bundle();
            r0.putInt("curr_song_no", r4);
            com.yy.hiyo.channel.plugins.micup.bean.e r1 = this.a.p().b();
            if (r1 == null) goto L7;
            int r2 = r1.f();
        L8:
            r0.putInt("total_song", r2);
            this.a.I(3, r0);
            goto L9
        L7:
            r2 = 10;
        L9:
            e.w(this.a, r4);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void c(List<PlayerInfo> r3, int r4, String r5) {
            com.yy.base.featurelog.d.b("FTMicUpPanel", "data change notify update round: %s , errorCode: %s , errorMsg: %s", new Object[]{r3, Integer.valueOf(r4), r5});
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void d(int r2, int r3) {
            com.yy.base.featurelog.d.b("FTMicUpPanel", "onWaitForDetermineNotify round: %s", new Object[]{Integer.valueOf(r2)});
            e r4 = this.a;
            r4.L(r4.p().n());
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.plugins.micup.interfaces.g.a(this);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void f(long r10, int r12, String r13, String r14) {
            com.yy.base.featurelog.d.b("FTMicUpPanel", "data change notify uid: %s , round: %s", new Object[]{Long.valueOf(r10), Integer.valueOf(r12)});
            if (com.yy.appbase.account.b.n() != r10) goto L6;
            Bundle r5 = new Bundle();
            r5.putString("avatar", r13);
            r5.putString("nick", r14);
            this.a.I(0, r5);
        L9:
            com.yy.base.featurelog.d.b("FTMicUpPanel", "onUserGetTheChanceNotify, mClickGetRound = %d", new Object[]{Integer.valueOf(e.x(this.a))});
            if (e.x(this.a) != r12) goto L16;
            long r15 = com.yy.appbase.account.b.n();
            String r11 = e.y(this.a);
            String r16 = e.z(this.a);
            if (r15 != r10) goto L14;
            com.yy.hiyo.channel.plugins.micup.j.e(r11, 1, r16);
            return;
        L14:
            com.yy.hiyo.channel.plugins.micup.j.e(r11, 2, r16);
            return;
        L16:
            return;
        L6:
            if (r10 == (-1)) goto L8;
            Bundle r6 = new Bundle();
            r6.putString("avatar", r13);
            r6.putString("nick", r14);
            this.a.I(1, r6);
            goto L9
        L8:
            this.a.I(2, null);
            goto L9
        }
    }

    public e(RoomData r1, com.yy.hiyo.channel.plugins.micup.bean.c r2) {
        super(r1, r2);
        this.m = -1;
        this.o = new a(this);
    }

    static /* synthetic */ long A(e r2) {
        return r2.n;
    }

    static /* synthetic */ int B(e r0) {
        return r0.E();
    }

    private String C() {
        com.yy.hiyo.channel.plugins.micup.bean.f r0 = p().b().e();
        if (r0 != null) goto L7;
        return "0";
    L7:
        return r0.a;
    }

    private String D() {
        if (s() != null) goto L7;
        return "0";
    L7:
        return s().getRoomId();
    }

    private int E() {
        if (s().isPlayManager(com.yy.appbase.account.b.n()) == false) goto L6;
        return 1;
    L6:
        if (s().getSeatData().isInSeat(com.yy.appbase.account.b.n()) == true) goto L8;
        return 4;
    L8:
        if (p().n() == false) goto L10;
        return 2;
    L10:
        return 3;
    }

    private /* synthetic */ void F(Boolean r2) {
        if (r2.booleanValue() == true) goto L8;
        com.yy.hiyo.channel.plugins.micup.panel.b r0 = this.j;
        if (r0 == null) goto L8;
        r0.hc();
    L8:
        if (r2.booleanValue() == true) goto L11;
        return;
    L11:
        if (this.g.s0() == null) goto L14;
        this.g.s0().h(p().b().e());
        return;
    }

    private /* synthetic */ void G() {
        boolean r0 = p().m(com.yy.appbase.account.b.n());
        com.yy.base.featurelog.d.b("FTMicUpPanel", "showCountDownPanel user is audience: %s", new Object[]{Boolean.valueOf(r0)});
        J(r0);
    }

    public static /* synthetic */ void t(e r0) {
        r0.G();
    }

    public static /* synthetic */ void u(e r0, Boolean r1) {
        r0.F(r1);
    }

    static /* synthetic */ int v(e r0) {
        return r0.k;
    }

    static /* synthetic */ int w(e r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ int x(e r0) {
        return r0.m;
    }

    static /* synthetic */ String y(e r0) {
        return r0.D();
    }

    static /* synthetic */ String z(e r0) {
        return r0.C();
    }

    public void H() {
        com.yy.hiyo.channel.plugins.micup.panel.b r0 = this.j;
        if (r0 == null) goto L5;
        r0.uc(new d(this));
    L5:
        com.yy.hiyo.channel.plugins.micup.j.d(D());
    }

    public void I(int r8, Bundle r9) {
        int r3 = 0;
        com.yy.base.featurelog.d.b("FTMicUpPanel", "showFlyScreen status: %s", new Object[]{Integer.valueOf(r8)});
        String r1 = D();
        String r2 = C();
        if (this.j == null) goto L39;
        com.yy.hiyo.channel.plugins.micup.interfaces.j r4 = this.g;
        if (r4 != null) goto L7;
    L9:
        String r6 = "";
        if (r8 != 0) goto L18;
        if (r9 != null) goto L13;
        String r10 = "";
    L14:
        if (r9 == null) goto L17;
        r6 = r9.getString("nick", "");
    L17:
        this.j.Ac(r10, r6);
        com.yy.hiyo.channel.plugins.micup.j.r(r1, r2);
        return;
    L13:
        r10 = r9.getString("avatar", "");
        goto L14
    L18:
        if (r8 != 1) goto L27;
        if (r9 != null) goto L21;
        String r11 = "";
    L22:
        if (r9 == null) goto L25;
        r6 = r9.getString("nick", "");
    L25:
        this.j.Cc(r11, r6);
        com.yy.hiyo.channel.plugins.micup.j.m(r1, r2);
        return;
    L21:
        r11 = r9.getString("avatar", "");
        goto L22
    L27:
        if (r8 != 2) goto L30;
        this.j.lc();
        HashMap r12 = new HashMap(1);
        r12.put("audio", "micUpAllCanNotSing");
        this.g.X5(1, r12);
        com.yy.hiyo.channel.plugins.micup.j.l(r1, r2);
        return;
    L30:
        if (r8 != 3) goto L43;
        if (r9 == null) goto L34;
        r3 = r9.getInt("curr_song_no");
    L34:
        if (r9 != null) goto L36;
        int r13 = 10;
    L37:
        this.j.Bc(r3, r13);
        com.yy.hiyo.channel.plugins.micup.j.k(r1);
        return;
    L36:
        r13 = r9.getInt("total_song");
        goto L37
    L43:
        return;
    L7:
        if (r4.s0() == null) goto L9;
        this.g.s0().h(p().b().e());
        goto L9
    }

    public void J(boolean r5) {
        if (this.j == null) goto L22;
        int r0 = 10;
        if (r5 == false) goto L11;
        int r6 = p().i().size();
        com.yy.hiyo.channel.plugins.micup.panel.b r1 = this.j;
        com.yy.hiyo.channel.plugins.micup.bean.f r2 = p().b().e();
        int r3 = p().b().b();
        if (r6 == 0) goto L10;
        r0 = r6;
    L10:
        r1.pc(r2, r3, r0);
    L16:
        com.yy.hiyo.channel.plugins.micup.interfaces.j r7 = this.g;
        if (r7 == null) goto L22;
        if (r7.s0() == null) goto L22;
        this.g.s0().c(p().b().e(), null);
        goto L22
    L11:
        com.yy.hiyo.channel.plugins.micup.bean.b r8 = new com.yy.hiyo.channel.plugins.micup.bean.b();
        r8.a = p().b().e();
        r8.b = p().c(com.yy.appbase.account.b.n()).getLife();
        r8.c = p().b().b();
        int r4 = p().i().size();
        if (r4 == 0) goto L15;
        r0 = r4;
    L15:
        r8.d = r0;
        this.j.xc(r8);
    L22:
        if (s() == null) goto L24;
        String r9 = s().getRoomId();
    L25:
        RoomTrack.INSTANCE.reportGameRulePanelShow(r9);
        return;
    L24:
        r9 = "";
        goto L25
    }

    public void K() {
        if (this.j == null) goto L9;
        PlayerInfo r0 = p().b().a();
        if (r0 == null) goto L7;
        String r1 = r0.getAvatar();
    L8:
        this.j.wc(4, r1, 0);
        HashMap r2 = new HashMap(1);
        r2.put("audio", "micUpDieOut");
        this.g.X5(1, r2);
        goto L9
    L7:
        r1 = "";
    L9:
        com.yy.hiyo.channel.plugins.micup.j.n(D());
    }

    public void L(boolean r5) {
        com.yy.hiyo.channel.plugins.micup.panel.b r0 = this.j;
        if (r0 == null) goto L11;
        if (r5 == false) goto L6;
        r0.Ec();
        goto L11
    L6:
        PlayerInfo r6 = p().b().a();
        if (r6 == null) goto L9;
        String r7 = r6.getAvatar();
    L10:
        this.j.mc(p().h(), 1, r7);
        goto L11
    L9:
        r7 = "";
    L11:
        this.n = System.currentTimeMillis();
    }

    public void M(boolean r7) {
        if (this.j == null) goto L13;
        com.yy.hiyo.channel.plugins.micup.bean.e r0 = p().b();
        PlayerInfo r1 = r0.a();
        int r3 = 0;
        com.yy.base.featurelog.d.b("FTMicUpPanel", "showSingFailPanel. round:%d, playerInfo:%s", new Object[]{Integer.valueOf(r0.b()), r1});
        if (r1 == null) goto L7;
        String r2 = r1.getAvatar();
        r3 = r1.getLife();
    L9:
        if (r7 == false) goto L11;
        this.j.wc(3, r2, r3);
    L12:
        HashMap r8 = new HashMap(1);
        r8.put("audio", "micUpSingFail");
        this.g.X5(1, r8);
        goto L13
    L11:
        this.j.mc(p().h(), 3, r2);
        goto L12
    L7:
        r2 = "";
    L13:
        com.yy.hiyo.channel.plugins.micup.j.w(D(), C(), E());
    }

    public void N(boolean r6) {
        String r1 = "";
        if (this.j == null) goto L18;
        int r0 = 0;
        if (r6 == false) goto L12;
        com.yy.hiyo.channel.plugins.micup.bean.f r7 = p().b().e();
        PlayerInfo r2 = p().c(com.yy.appbase.account.b.n());
        List<String> r3 = Collections.emptyList();
        List<String> r4 = Collections.emptyList();
        if (r7 == null) goto L9;
        r3 = r7.g;
        r4 = r7.h;
    L9:
        if (r2 == null) goto L11;
        r0 = r2.getLife();
    L11:
        this.j.Fc(r3, r4, r0);
        goto L18
    L12:
        com.yy.hiyo.channel.plugins.micup.bean.e r8 = p().b();
        PlayerInfo r5 = r8.a();
        com.yy.base.featurelog.d.b("FTMicUpPanel", "showSingPanel round info:%s", new Object[]{r8});
        if (r5 == null) goto L15;
        String r9 = r5.getAvatar();
    L16:
        this.j.qc(r9, p().h());
        goto L18
    L15:
        r9 = "";
    L18:
        if (s() == null) goto L20;
        r1 = s().getRoomId();
    L20:
        RoomTrack.INSTANCE.reportGameRulePanelShow(r1);
    }

    public void O(boolean r8) {
        if (this.j == null) goto L12;
        com.yy.hiyo.channel.plugins.micup.bean.e r0 = p().b();
        PlayerInfo r1 = r0.a();
        int r4 = 0;
        com.yy.base.featurelog.d.b("FTMicUpPanel", "showSingSuccessPanel. round:%d, playerInfo:%s", new Object[]{Integer.valueOf(r0.b()), r1});
        if (r1 == null) goto L7;
        String r3 = r1.getAvatar();
        r4 = r1.getLife();
    L8:
        if (r8 == false) goto L10;
        this.j.wc(2, r3, r4);
    L11:
        HashMap r9 = new HashMap(1);
        r9.put("audio", "micUpSingSuccess");
        this.g.X5(1, r9);
        goto L12
    L10:
        this.j.mc(p().h(), 2, r3);
        goto L11
    L7:
        r3 = "";
    L12:
        com.yy.hiyo.channel.plugins.micup.j.y(D(), C(), E());
    }

    @Override // com.yy.hiyo.channel.plugins.micup.base.a, com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void a(int r4) {
        com.yy.base.featurelog.d.b("FTMicUpPanel", "onDestroy reasonCode: %s", new Object[]{Integer.valueOf(r4)});
        super.a(r4);
        this.g.i6(this.o);
        com.yy.hiyo.channel.plugins.micup.panel.b r5 = this.j;
        if (r5 == null) goto L6;
        r5.removeAllViews();
        this.j = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void b(long r9) {
        com.yy.hiyo.channel.module.follow.b r0 = this.l;
        if (r0 == null) goto L6;
        r0.b(r9, com.yy.hiyo.relation.base.follow.c.a.b("5"));
    L6:
        if (s() == null) goto L8;
        String r1 = s().getRoomId();
    L9:
        LinkedHashMap r3 = new LinkedHashMap();
        if (s() != null) goto L12;
    L30:
        com.yy.hiyo.channel.base.hiido.b.h(r9, r1, 5, r3);
        return;
    L12:
        if (s().getEnterParam() == null) goto L30;
        h1 r4 = (h1) s().getEnterParam().getExtra("from_recommend_info", null);
        if (r4 == null) goto L17;
        r3.put("token", r4.a());
        goto L30
    L17:
        if (s().getEnterParam().matchedUid != r9) goto L30;
        if (com.yy.base.utils.r.e(s().getEnterParam().postId) == true) goto L30;
        if (com.yy.base.utils.r.e(s().getEnterParam().postToken) == true) goto L24;
        r3.put("token", s().getEnterParam().postToken);
    L24:
        if (com.yy.base.utils.r.e(s().getEnterParam().postId) == true) goto L27;
        r3.put("post_id", s().getEnterParam().postId);
    L27:
        if (com.yy.base.utils.r.e(s().getEnterParam().postPageSource) == true) goto L29;
        r3.put("post_pg_source", s().getEnterParam().postPageSource);
    L29:
        r3.put("send_post_uid", "" + r9);
        goto L30
    L8:
        r1 = "";
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void c() {
        com.yy.hiyo.channel.plugins.micup.interfaces.j r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.yb() == null) goto L10;
        this.g.yb().x0(this.k, p().k(), com.yy.hiyo.mvp.base.callback.c.d(r(), new c(this)));
        HashMap r1 = new HashMap(1);
        r1.put("audio", "micUpClickGet");
        this.g.X5(1, r1);
        this.m = this.k;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.base.a, com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void e(com.yy.hiyo.channel.plugins.micup.interfaces.j r4, com.yy.hiyo.mvp.base.h r5) {
        com.yy.base.featurelog.d.b("FTMicUpPanel", "onCreate", new Object[0]);
        super.e(r4, r5);
        r4.T4(this.o);
        com.yy.hiyo.channel.module.follow.b r6 = new com.yy.hiyo.channel.module.follow.b();
        this.l = r6;
        r6.f(q());
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void f() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.micup.bean.f r0 = p().b().e();
        if (this.g.s0() != null) goto L8;
    L12:
        com.yy.hiyo.channel.plugins.micup.j.x(D(), C());
        return;
    L8:
        if (this.g.yb() == null) goto L12;
        this.g.s0().f(r0);
        com.yy.hiyo.channel.plugins.micup.bean.a r1 = this.g.s0().d(r0);
        if (r1 == null) goto L12;
        com.yy.hiyo.channel.plugins.micup.interfaces.i r2 = this.g.yb();
        byte[] r3 = r1.d;
        r2.w0(r3, r3.length, "audio", r1.b.a, p().k());
        goto L12
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void g() {
        com.yy.base.featurelog.d.b("FTMicUpPanel", "click game rule.", new Object[0]);
        v.r().a(com.yy.hiyo.channel.plugins.micup.common.a.c);
        if (s() == null) goto L5;
        String r0 = s().getRoomId();
    L6:
        RoomTrack.INSTANCE.reportGameRuleBtnClick(r0);
        return;
    L5:
        r0 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public int getState() {
        return p().j();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void h() {
        N(p().n());
        com.yy.hiyo.channel.plugins.micup.interfaces.j r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.s0() == null) goto L9;
        this.g.s0().e(p().b().e());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void i(long r6) {
        com.yy.base.featurelog.d.b("FTMicUpPanel", "click send gift to uid: %s", new Object[]{Long.valueOf(r6)});
        if (this.g == null) goto L6;
        HashMap r1 = new HashMap(1);
        r1.put("uid", Long.valueOf(r6));
        this.g.X5(0, r1);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void j() {
        N(p().n());
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void k() {
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.c
    public void m() {
        J(p().m(com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.e
    public void n(YYFrameLayout r8) {
        this.j = new com.yy.hiyo.channel.plugins.micup.panel.b(r8.getContext(), this);
        r8.removeAllViews();
        r8.addView(this.j, new FrameLayout.LayoutParams(-1, -1));
        com.yy.hiyo.channel.plugins.micup.bean.e r9 = p().b();
        com.yy.base.featurelog.d.b("FTMicUpPanel", "show panel round info: %s", new Object[]{r9});
        if (r9 == null) goto L25;
        int r1 = r9.c();
        if (r1 != 0) goto L7;
        return;
    L7:
        this.k = r9.b();
        com.yy.base.featurelog.d.b("FTMicUpPanel", "show panel round state: %s , current round: %s", new Object[]{Integer.valueOf(r1), Integer.valueOf(this.k)});
        if (r1 != 1) goto L17;
        com.yy.base.featurelog.d.b("FTMicUpPanel", "data service notify round state: %s,current round: %s", new Object[]{Integer.valueOf(r1), Integer.valueOf(this.k)});
        if (this.k != 1) goto L12;
        H();
        HashMap r10 = new HashMap(1);
        r10.put("audio", "micUp321go");
        this.g.X5(1, r10);
        return;
    L12:
        Bundle r0 = new Bundle();
        r0.putInt("curr_song_no", this.k);
        if (r9.f() != 0) goto L15;
        int r11 = 10;
    L16:
        r0.putInt("total_song", r11);
        I(3, r0);
        return;
    L15:
        r11 = r9.f();
        goto L16
    L17:
        if (r1 != 2) goto L19;
        boolean r12 = p().m(com.yy.appbase.account.b.n());
        com.yy.base.featurelog.d.b("FTMicUpPanel", "show panel wai for get chance user is in audience: %s", new Object[]{Boolean.valueOf(r12)});
        J(r12);
        return;
    L19:
        if (r1 != 3) goto L22;
        N(p().n());
        return;
    L22:
        if (r1 != 4) goto L30;
        L(p().n());
        return;
    L30:
        return;
    }
}
