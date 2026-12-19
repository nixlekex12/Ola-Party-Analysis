package com.yy.hiyo.channel.plugins.pickme.seat;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.j;
import com.yy.hiyo.channel.plugins.pickme.PickMePresenter;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.PickMeSeatItem;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.PickMeVipSeatRuleDialog;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.g;
import com.yy.hiyo.channel.plugins.pickme.ui.base.e;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
public class PickMeSeatPresenter extends AbsRoomSeatPresenter<g> implements e {
    private com.yy.hiyo.channel.plugins.pickme.base.d L;
    private com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a M;
    private Map<Long, PickMeSeatItem> N;
    private Set<Long> O;
    private long P;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.d Q;
    private h R;
    private boolean S;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.d T;

    class a implements com.yy.hiyo.channel.plugins.pickme.ui.callback.d {
        final /* synthetic */ PickMeSeatPresenter a;

        a(PickMeSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public void F0(long r2) {
            if (PickMeSeatPresenter.Wg(this.a) == null) goto L6;
            PickMeSeatPresenter.Wg(this.a).F0(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public int a(long r2) {
            if (PickMeSeatPresenter.Wg(this.a) != null) goto L5;
            return 0;
        L5:
            return PickMeSeatPresenter.Wg(this.a).a(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public void b(int r2, long r3) {
            if (PickMeSeatPresenter.Wg(this.a) == null) goto L6;
            PickMeSeatPresenter.Wg(this.a).b(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public boolean y0(long r2) {
            if (PickMeSeatPresenter.Wg(this.a) != null) goto L5;
            return false;
        L5:
            return PickMeSeatPresenter.Wg(this.a).y0(r2);
        }
    }

    class b implements a0 {
        final /* synthetic */ long a;
        final /* synthetic */ PickMeSeatPresenter b;

        b(PickMeSeatPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, List<UserInfoKS> r5) {
            if (PickMeSeatPresenter.Xg(this.b) == null) goto L6;
            com.yy.hiyo.channel.plugins.pickme.bean.d r6 = PickMeSeatPresenter.Xg(this.b).u(this.a);
            PickMeSeatPresenter.Yg(this.b, this.a, r6, false);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class c implements com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a {
        final /* synthetic */ PickMeSeatPresenter a;

        c(PickMeSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public /* synthetic */ void Sc(SeatItem r1, int r2, View r3) {
            j.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.b
        public void T9(long r2, @Nullable String r4, @Nullable com.yy.hiyo.channel.base.bean.g r5) {
            this.a.T9(r2, r4, r5);
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public void a1(SeatItem r2) {
            this.a.a1(r2);
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public boolean a9(int r2, com.yy.base.callback.a<w1> r3) {
            return this.a.a9(r2, r3);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        @NonNull
        public String e() {
            return this.a.e();
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public long i9() {
            return PickMeSeatPresenter.Zg(this.a);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public void m8(@Nullable SeatItem r2) {
            PickMeSeatPresenter.ah(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a
        public void oa() {
            PickMeSeatPresenter.bh(this.a, true);
        }

        @Override // com.yy.hiyo.channel.component.seat.k.a
        public /* synthetic */ boolean uc(SeatItem r1) {
            return j.b(this, r1);
        }
    }

    class d implements com.yy.hiyo.channel.plugins.pickme.model.base.d<com.yy.hiyo.channel.plugins.pickme.bean.h> {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ PickMeSeatPresenter b;

        d(PickMeSeatPresenter r1, SeatItem r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public void a(long r7, String r9) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            PickMeSeatPresenter.ch(this.b, false);
            PickMeSeatPresenter.dh(this.b, this.a, 0, 0);
        }

        public void b(com.yy.hiyo.channel.plugins.pickme.bean.h r9) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            PickMeSeatPresenter.ch(this.b, false);
            if (r9.b() != com.yy.appbase.account.b.n()) goto L8;
            this.b.a9(this.a.index, null);
            return;
        L8:
            PickMeSeatPresenter.dh(this.b, this.a, r9.b(), r9.a());
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.plugins.pickme.bean.h r1) {
            b(r1);
        }
    }

    public PickMeSeatPresenter() {
        this.N = new LinkedHashMap();
        this.O = new HashSet();
        this.P = 0;
        this.Q = null;
        this.S = false;
        this.T = new a(this);
    }

    public static /* synthetic */ void Tg(PickMeSeatPresenter r0, PlayerUpdateData r1) {
        r0.kh(r1);
    }

    public static /* synthetic */ void Ug(PickMeSeatPresenter r0, Integer r1) {
        r0.jh(r1);
    }

    public static /* synthetic */ void Vg(PickMeSeatPresenter r0, SeatItem r1) {
        r0.lh(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.callback.d Wg(PickMeSeatPresenter r0) {
        return r0.Q;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a Xg(PickMeSeatPresenter r0) {
        return r0.M;
    }

    static /* synthetic */ void Yg(PickMeSeatPresenter r0, long r1, com.yy.hiyo.channel.plugins.pickme.bean.d r3, boolean r4) {
        r0.qh(r1, r3, r4);
    }

    static /* synthetic */ long Zg(PickMeSeatPresenter r2) {
        return r2.P;
    }

    static /* synthetic */ void ah(PickMeSeatPresenter r0, SeatItem r1) {
        r0.eh(r1);
    }

    static /* synthetic */ void bh(PickMeSeatPresenter r0, boolean r1) {
        r0.mh(r1);
    }

    static /* synthetic */ boolean ch(PickMeSeatPresenter r0, boolean r1) {
        r0.S = r1;
        return r1;
    }

    static /* synthetic */ void dh(PickMeSeatPresenter r0, SeatItem r1, long r2, long r4) {
        r0.nh(r1, r2, r4);
    }

    private void eh(SeatItem r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (this.S == true) goto L13;
        com.yy.hiyo.channel.plugins.pickme.model.base.b r0 = ((PickMePresenter) getPresenter(PickMePresenter.class)).Ef();
        if (r0 != null) goto L10;
        return;
    L10:
        this.S = true;
        r0.k(new d(this, r3));
        mh(false);
        return;
    }

    private int ih() {
        if (isDestroyed() == false) goto L5;
        return 0;
    L5:
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = ((PickMePresenter) getPresenter(PickMePresenter.class)).Df();
        if (r0 != null) goto L8;
    L13:
        return 0;
    L8:
        if (r0.getStatus() == null) goto L13;
        if (r0.getStatus().f() == null) goto L13;
        return r0.getStatus().f().intValue();
    }

    private /* synthetic */ void jh(Integer r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        m.l("FTPickMe#SeatViewManager", "observe status:%d", new Object[]{r5});
        oh();
        boolean r1 = this.L.d();
        int r6 = r5.intValue();
        if (r1 == false) goto L9;
        if (r6 != 1) goto L12;
    L10:
        this.O.clear();
        return;
    L12:
        return;
    L9:
        if (r6 == 2) goto L10;
    }

    private /* synthetic */ void kh(PlayerUpdateData r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a() != 2) goto L7;
    L8:
        long r0 = r3.b();
        ph(r0, this.M.u(r0));
        return;
    L7:
        if (r3.a() == 0) goto L8;
    }

    private /* synthetic */ void lh(SeatItem r1) {
        og(r1);
    }

    private void mh(boolean r6) {
        com.yy.hiyo.channel.plugins.pickme.common.b.r(e(), com.yy.hiyo.channel.plugins.pickme.common.b.t(ih()), com.yy.hiyo.channel.plugins.pickme.common.b.s(Qf().Eb(com.yy.appbase.account.b.n())), r6);
    }

    private void nh(final SeatItem r7, long r8, long r10) {
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = ((PickMePresenter) getPresenter(PickMePresenter.class)).Df();
        boolean r1 = false;
        long r2 = 0;
        if (r0 != null) goto L5;
    L14:
        PickMeVipSeatRuleDialog r9 = new PickMeVipSeatRuleDialog.a(getContext()).q(r8).n(r2, r10).o(r1).p(new com.yy.hiyo.channel.plugins.pickme.seat.d(this, r7)).l();
        if (this.R != null) goto L17;
        this.R = new h(getContext());
    L17:
        this.R.x(r9);
        com.yy.hiyo.channel.plugins.pickme.common.b.q(e(), com.yy.hiyo.channel.plugins.pickme.common.b.t(ih()), com.yy.hiyo.channel.plugins.pickme.common.b.s(Qf().Eb(com.yy.appbase.account.b.n())));
        return;
    L5:
        if (r0.getConfig() == null) goto L8;
        r2 = r0.getConfig().d();
    L8:
        if (r0.L().f() != null) goto L10;
    L12:
        if (r1 == true) goto L14;
        r1 = getChannel().t3().O(com.yy.appbase.account.b.n());
        goto L14
    L10:
        if (r0.L().f().intValue() != 2) goto L12;
        r1 = true;
        goto L12
    }

    private void ph(long r2, com.yy.hiyo.channel.plugins.pickme.bean.d r4) {
        qh(r2, r4, true);
    }

    private void qh(long r19, com.yy.hiyo.channel.plugins.pickme.bean.d r21, boolean r22) {
        if (r21 == null) goto L67;
        int r0 = this.M.getStatus().f().intValue();
        long r14 = r21.a();
        int r12 = r21.b();
        m.o();
        if (r0 != 0) goto L8;
        m.l("FTPickMe#SeatViewManager", "NONE uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        return;
    L8:
        if (r0 != 1) goto L13;
        if (r12 != 0) goto L12;
        rh(r19, 2, 0, r22);
    L12:
        this.P = 0;
    L43:
        int r3 = 1;
    L44:
        long r4 = 0;
    L45:
        rh(r19, r3, r4, r22);
        return;
    L13:
        if (r0 != 2) goto L46;
        if (r12 != 0) goto L17;
        m.l("FTPickMe#SeatViewManager", "CHOOSING NOCHOICE uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        int r5 = 2;
        long r6 = 0;
    L16:
        rh(r19, r5, r6, r22);
    L19:
        boolean r1 = getChannel().T2().Fa(com.yy.appbase.account.b.n());
        m.l("FTPickMe#SeatViewManager", "CHOOSING uid:%d, selfInSeat:%b, selfChooseUid:%d", new Object[]{Long.valueOf(r19), Boolean.valueOf(r1), Long.valueOf(this.P)});
        if (r1 == false) goto L43;
        if (r19 != com.yy.appbase.account.b.n()) goto L40;
        if (r12 != 0) goto L29;
        long r2 = this.P;
        if (r2 <= 0) goto L27;
        rh(r2, 8, 0, r22);
    L27:
        this.P = 0;
        goto L43
    L29:
        if (r12 != 1) goto L43;
        long r7 = this.P;
        if (r14 != r7) goto L33;
    L38:
        this.P = r14;
        goto L43
    L33:
        if (r7 <= 0) goto L36;
        rh(r7, 8, 0, r22);
    L36:
        if (r14 <= 0) goto L38;
        rh(r14, 16, 0, r22);
        goto L38
    L40:
        if (this.P != r19) goto L42;
        r3 = 16;
        goto L44
    L42:
        r3 = 8;
        goto L44
    L17:
        if (r12 != 1) goto L19;
        m.l("FTPickMe#SeatViewManager", "CHOOSING CHOOSED uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        r5 = 4;
        r6 = r14;
        goto L16
    L46:
        if (r0 != 3) goto L48;
    L53:
        if (r12 != 0) goto L55;
        m.l("FTPickMe#SeatViewManager", "PUBLISHING NOCHOICE uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        goto L43
    L55:
        if (r12 != 1) goto L64;
        m.l("FTPickMe#SeatViewManager", "PUBLISHING CHOOSED uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L61;
        if (getChannel().t3().ig(com.yy.appbase.account.b.n()) == true) goto L61;
    L63:
        r3 = 32;
    L66:
        r4 = r14;
    L61:
        if (getChannel().T2().X1(com.yy.appbase.account.b.n()) == false) goto L63;
        r3 = 64;
        goto L66
    L64:
        if (r12 != 2) goto L72;
        m.l("FTPickMe#SeatViewManager", "PUBLISHING PUBLISHED uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), Long.valueOf(r14), Integer.valueOf(r12)});
        r3 = TJ.FLAG_FORCESSE3;
        goto L66
    L72:
        return;
    L48:
        if (r0 == 4) goto L53;
        if (r0 == 5) goto L53;
        if (r0 == 6) goto L53;
        return;
    L67:
        rh(r19, 1, 0, r22);
        m.l("FTPickMe#SeatViewManager", "PUBLISHING NOT_VALID uid:%d, chose:%d, playerStatus:%d", new Object[]{Long.valueOf(r19), 0, 0});
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public void F0(long r2) {
        this.O.add(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected List<SeatItem> Hf(List<m1> r11) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r11.size()) goto L22;
        m1 r3 = r11.get(r2);
        long r4 = r3.b;
        if (r4 > 0) goto L9;
        r4 = r2;
    L9:
        PickMeSeatItem r8 = this.N.get(Long.valueOf(r4));
        if (r8 != null) goto L12;
        r8 = new PickMeSeatItem();
    L12:
        super.dg(r8, r3);
        this.N.put(Long.valueOf(r4), r8);
        long r5 = r3.b;
        if (r5 <= 0) goto L21;
        com.yy.hiyo.channel.plugins.pickme.bean.d r6 = null;
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r7 = this.M;
        if (r7 == null) goto L17;
        r6 = r7.u(r5);
    L18:
        if (r6 == null) goto L20;
        ph(r3.b, r6);
        goto L21
    L20:
        m.d("FTPickMe#SeatViewManager", "post playerInfo null!!!", new Object[0]);
        goto L21
    L17:
        m.d("FTPickMe#SeatViewManager", "provider null", new Object[0]);
    L21:
        r0.add(r8);
        r2 = r2 + 1;
        goto L4
    L22:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return gh();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public void O6(com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r2, n r3) {
        this.M = r2;
        r2.getStatus().j(r3, new com.yy.hiyo.channel.plugins.pickme.seat.b(this));
        this.M.s().j(r3, new com.yy.hiyo.channel.plugins.pickme.seat.c(this));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void cg() {
        getChannel().A3().nH(3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    @NonNull
    public String e() {
        return super.e();
    }

    protected g gh() {
        c r0 = new c(this);
        return new g((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), this.T, r0);
    }

    public com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b hh() {
        return ((g) this.w).n();
    }

    public void oh() {
        Iterator r0 = new ArrayList(this.N.values()).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        long r1 = ((PickMeSeatItem) r0.next()).uid;
        ph(r1, this.M.u(r1));
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        h r0 = this.R;
        if (r0 == null) goto L6;
        r0.a();
        this.R = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public void onResume() {
        if (this.P <= 0) goto L5;
        ((g) this.w).o();
    L5:
        oh();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public void qb(com.yy.hiyo.channel.plugins.pickme.ui.callback.d r3) {
        this.Q = r3;
        m.l("FTPickMe#SeatViewManager", "setCallBack pickMeHolderCallback:%s", new Object[]{r3});
    }

    public void rh(long r9, int r11, long r12, boolean r14) {
        PickMeSeatItem r1 = this.N.get(Long.valueOf(r9));
        if (r1 != null) goto L5;
        return;
    L5:
        if (r14 == false) goto L12;
        UserInfoKS r15 = r1.userInfo;
        if (r15.uid <= 0) goto L12;
        if (r15.isLoadFinish() == true) goto L12;
        r1.setPickMode(1);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r1.userInfo.uid, new b(this, r9));
    L17:
        UserInfoKS r10 = null;
        if (r12 <= 0) goto L20;
        r10 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r12, null);
    L20:
        r1.setPickedPerson(r10);
        return;
    L12:
        if (PickMeSeatItem.isSameMainMode(r11, 8) == true) goto L14;
    L16:
        r1.setPickMode(r11);
        goto L17
    L14:
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).sex != r1.userInfo.sex) goto L16;
        r1.setPickMode(1);
        goto L17
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public void wd(@NonNull com.yy.hiyo.channel.plugins.pickme.base.d r1) {
        this.L = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.e
    public boolean y0(long r2) {
        return this.O.contains(Long.valueOf(r2));
    }
}
