package com.yy.hiyo.channel.plugins.pickme.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.pickme.PickMePresenter;
import com.yy.hiyo.channel.plugins.pickme.bean.FuncBtnStatus;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.channel.plugins.pickme.common.MatchEffectLevel;
import com.yy.hiyo.channel.plugins.pickme.seat.PickMeSeatPresenter;
import com.yy.hiyo.channel.plugins.pickme.seat.wrapper.PickMeSeatItem;
import com.yy.hiyo.channel.plugins.pickme.ui.dialog.CPDescDialog;
import com.yy.hiyo.channel.plugins.pickme.ui.dialog.PickMeRuleDialog;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.room.srv.makefriend.CPData;
import net.ihago.room.srv.makefriend.CPDiamond;
import net.ihago.room.srv.makefriend.CPShowConfig;
import net.ihago.room.srv.makefriend.ShowLevel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class r extends com.yy.hiyo.channel.plugins.pickme.ui.base.a {
    private com.yy.hiyo.channel.plugins.pickme.base.d c;
    private com.yy.hiyo.channel.cbase.context.c d;
    private RelativeLayout f;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.h g;
    private com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a h;
    private com.yy.base.event.kvo.helper.a i;
    private CPDescDialog j;
    private boolean k;
    private boolean l;

    class a implements com.yy.hiyo.channel.plugins.pickme.ui.callback.b {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void a() {
            r.H(this.a);
            if (r.G(this.a) != null) goto L5;
            return;
        L5:
            if (r.G(this.a).b() == null) goto L19;
            int r1 = 2;
            if (r.I(this.a) != null) goto L9;
        L16:
            com.yy.hiyo.channel.plugins.pickme.common.b.n(r.G(this.a).b().getRoomId(), r1);
            return;
        L9:
            if (r.I(this.a).getStatus().f() == null) goto L16;
            if (r.I(this.a).getStatus().f().intValue() != 2) goto L13;
            boolean r0 = true;
        L14:
            if (r0 == false) goto L16;
            r1 = 1;
            goto L16
        L13:
            r0 = false;
            goto L14
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void c(boolean r2) {
            r.J(this.a).d().a(!r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void d() {
            if (r.G(this.a) != null) goto L5;
            return;
        L5:
            if (r.G(this.a).b() == null) goto L9;
            com.yy.hiyo.channel.plugins.pickme.common.b.l(r.G(this.a).b().getRoomId());
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void e() {
            this.a.b(com.yy.hiyo.channel.plugins.pickme.common.a.d);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void f() {
            r.K(this.a);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void g() {
            this.a.b(com.yy.hiyo.channel.plugins.pickme.common.a.b);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void h() {
            this.a.b(com.yy.hiyo.channel.plugins.pickme.common.a.c);
            if (r.G(this.a) != null) goto L5;
            return;
        L5:
            if (r.G(this.a).b() == null) goto L9;
            com.yy.hiyo.channel.plugins.pickme.common.b.k(r.G(this.a).b().getRoomId());
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.b
        public void i() {
            this.a.b(com.yy.hiyo.channel.plugins.pickme.common.a.e);
            if (r.G(this.a) != null) goto L5;
            return;
        L5:
            if (r.G(this.a).b() == null) goto L9;
            com.yy.hiyo.channel.plugins.pickme.common.b.m(r.G(this.a).b().getRoomId());
            return;
        }
    }

    class b implements h0 {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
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
            this.a.b(com.yy.hiyo.channel.plugins.pickme.common.a.f);
        }
    }

    class c implements com.yy.hiyo.channel.plugins.pickme.ui.callback.d {
        final /* synthetic */ r a;

        c(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public void F0(long r2) {
            r.J(this.a).e().F0(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public int a(long r2) {
            return r.L(this.a).getChannel().T2().Eb(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public void b(int r3, long r4) {
            Bundle r0 = new Bundle();
            r0.putLong("seatUid", r4);
            if (PickMeSeatItem.isSameMainMode(r3, 8) == false) goto L10;
            this.a.d(com.yy.hiyo.channel.plugins.pickme.common.a.g, r0);
            if (r.G(this.a) != null) goto L7;
            return;
        L7:
            if (r.G(this.a).b() == null) goto L25;
            com.yy.hiyo.channel.plugins.pickme.common.b.p(r.G(this.a).b().getRoomId(), r4);
            return;
        L25:
            return;
        L10:
            if (PickMeSeatItem.isSameMainMode(r3, 16) == false) goto L17;
            this.a.d(com.yy.hiyo.channel.plugins.pickme.common.a.h, r0);
            if (r.G(this.a) != null) goto L14;
            return;
        L14:
            if (r.G(this.a).b() == null) goto L28;
            com.yy.hiyo.channel.plugins.pickme.common.b.d(r.G(this.a).b().getRoomId(), r4);
            return;
        L28:
            return;
        L17:
            if (PickMeSeatItem.isSameMainMode(r3, 64) == false) goto L30;
            this.a.d(com.yy.hiyo.channel.plugins.pickme.common.a.i, r0);
            if (r.G(this.a) != null) goto L21;
            return;
        L21:
            if (r.G(this.a).b() == null) goto L32;
            com.yy.hiyo.channel.plugins.pickme.common.b.o(r.G(this.a).b().getRoomId(), r4);
            return;
        L32:
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.d
        public boolean y0(long r2) {
            return r.J(this.a).e().y0(r2);
        }
    }

    class d implements com.yy.hiyo.channel.plugins.pickme.model.base.d<com.yy.hiyo.channel.plugins.pickme.bean.b> {
        final /* synthetic */ r a;

        d(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public void a(long r1, String r3) {
            com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "fetchUserInfo onFailure", new Object[0]);
        }

        public void b(com.yy.hiyo.channel.plugins.pickme.bean.b r4) {
            if (r.J(this.a) != null) goto L6;
            com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "mViewManagerProvider == null", new Object[0]);
            return;
        L6:
            r4.p(r.M(this.a, Long.valueOf(r4.a())));
            if (r.J(this.a) == null) goto L10;
            r.J(this.a).a().d(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.d
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.plugins.pickme.bean.b r1) {
            b(r1);
        }
    }

    class e implements a0 {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.bean.b a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.model.base.d b;
        final /* synthetic */ r c;

        e(r r1, com.yy.hiyo.channel.plugins.pickme.bean.b r2, com.yy.hiyo.channel.plugins.pickme.model.base.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, String r4, String r5) {
            com.yy.base.featurelog.d.b("FTPickMe#PickMeViewController", "queryUserInfo error: left: %s  right: %s  msg: %s", new Object[]{Long.valueOf(this.a.d()), Long.valueOf(this.a.h()), r4});
            this.b.a(-1, r4);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r8, List<UserInfoKS> r9) {
            int r0 = 0;
            if (com.yy.base.utils.r.t(r9) != 0) goto L6;
            com.yy.base.featurelog.d.b("FTPickMe#PickMeViewController", "queryUserInfo onSelected userInfoKSList error: left: %s  right: %s", new Object[]{Long.valueOf(this.a.d()), Long.valueOf(this.a.h())});
            return;
        L6:
            int r10 = r9.size();
        L7:
            if (r0 >= r10) goto L18;
            UserInfoKS r1 = r9.get(r0);
            if (r1 == null) goto L17;
            if (this.a.d() != r1.uid) goto L15;
            this.a.o(r1);
        L15:
            if (this.a.h() != r1.uid) goto L17;
            this.a.t(r1);
        L17:
            r0 = r0 + 1;
            goto L7
        L18:
            this.b.onSuccess(this.a);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    class f implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ List a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b c;
        final /* synthetic */ r d;

        f(r r1, List r2, long r3, com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        public void a(List<GiftItemInfo> r5) {
            if (r5 == null) goto L7;
            Iterator<GiftItemInfo> r6 = r5.iterator();
        L5:
            if (r6.hasNext() == false) goto L7;
            GiftItemInfo r0 = r6.next();
            PackageGiftInfo r1 = new PackageGiftInfo(r0.getPropsId());
            r1.setGiftItemInfo(r0);
            this.a.add(r1);
        L7:
            r.N(this.d, this.b, this.c, this.a);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    public r(@NonNull com.yy.hiyo.channel.cbase.context.c r8, @NonNull DefaultWindow r9, @NonNull com.yy.hiyo.channel.plugins.pickme.base.d r10, YYPlaceHolderView r11, YYPlaceHolderView r12, YYPlaceHolderView r13) {
        this.i = new com.yy.base.event.kvo.helper.a(this);
        this.k = false;
        this.l = true;
        this.d = r8;
        this.c = r10;
        this.f = new YYRelativeLayout(r9.getContext());
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -1);
        r9.getExtLayer().addView(this.f, 0, r14);
        this.g = new v(this.d, this.f, r11, r12, r13);
        Z();
    }

    public static /* synthetic */ void A(r r0) {
        r0.A0();
    }

    private void A0() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroy() == true) goto L10;
        ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).Of();
        com.yy.hiyo.channel.plugins.pickme.common.b.j(this.d.getChannel().e(), com.yy.hiyo.channel.plugins.pickme.common.b.t(T()), com.yy.hiyo.channel.plugins.pickme.common.b.s(this.d.getChannel().T2().Eb(com.yy.appbase.account.b.n())));
        return;
    }

    private void B0() {
        if (this.k == false) goto L5;
        return;
    L5:
        this.k = true;
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isDestroy() == true) goto L41;
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r1 = this.h;
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.getConfig() != null) goto L14;
        return;
    L14:
        if (com.yy.base.utils.r.f(this.h.getConfig().b()) == true) goto L45;
        CopyOnWriteArrayList r2 = new CopyOnWriteArrayList(this.h.getConfig().b());
        if (b0() == true) goto L19;
        return;
    L19:
        List<m1> r3 = this.d.getChannel().T2().E();
        if (r3.isEmpty() == false) goto L22;
        return;
    L22:
        if (r3.get(0).b <= 0) goto L46;
        long r5 = r3.get(0).b;
        if (r5 != com.yy.appbase.account.b.n()) goto L27;
        return;
    L27:
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r7 = ((PickMeSeatPresenter) this.d.getPresenter(PickMeSeatPresenter.class)).hh();
        if (r7 != null) goto L30;
        return;
    L30:
        ArrayList r4 = new ArrayList();
        com.yy.hiyo.wallet.base.k r6 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r6 != null) goto L33;
        return;
    L33:
        ArrayList r8 = new ArrayList();
        Iterator r9 = r2.iterator();
    L35:
        if (r9.hasNext() == false) goto L37;
        r8.add(Integer.valueOf((int) ((Long) r9.next()).longValue()));
        goto L35
    L37:
        r6.PF(r8, new f(this, r4, r5, r7));
        return;
    L46:
        return;
    L45:
        return;
    }

    public static /* synthetic */ void C(r r0, PlayerUpdateData r1) {
        r0.e0(r1);
    }

    private void C0(List<CPData> r6) {
        if (this.h.getStatus().f() == null) goto L5;
        int r0 = this.h.getStatus().f().intValue();
    L7:
        if (r0 != 4) goto L14;
        Long r7 = V(r6, com.yy.appbase.account.b.n());
        this.g.d().b(r7.longValue());
        if (r7.longValue() <= 0) goto L15;
        CPDescDialog r1 = this.j;
        if (r1 == null) goto L16;
        r1.J(r7.longValue());
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r0 = 0;
        goto L7
    }

    public static /* synthetic */ void D(r r0) {
        r0.k0();
    }

    private void D0() {
        if (a0() == false) goto L33;
        boolean r1 = false;
        if (this.h.getStatus().f() == null) goto L7;
        int r0 = this.h.getStatus().f().intValue();
    L8:
        if (r0 == 0) goto L33;
        FuncBtnStatus r2 = null;
        if (r0 != 1) goto L14;
        r2 = new FuncBtnStatus(0, true);
    L31:
        if (r2 == null) goto L35;
        this.g.c().c(r2);
        return;
    L35:
        return;
    L14:
        if (r0 != 2) goto L20;
        if (this.h.b().f() == null) goto L18;
        r1 = this.h.b().f().booleanValue();
    L18:
        r2 = new FuncBtnStatus(1, r1);
        goto L31
    L20:
        if (r0 != 3) goto L23;
        r2 = new FuncBtnStatus(2, false);
        goto L31
    L23:
        if (r0 != 4) goto L26;
        r2 = new FuncBtnStatus(3, true);
        goto L31
    L26:
        if (r0 != 5) goto L29;
        r2 = new FuncBtnStatus(4, false);
        goto L31
    L29:
        if (r0 != 6) goto L31;
        r2 = new FuncBtnStatus(4, true);
        goto L31
    L7:
        r0 = 0;
    L33:
        this.g.c().b();
    }

    private void E0() {
        if (U().isWhiteRoom() == false) goto L8;
        this.g.c().d(true);
        if (a0() == true) goto L9;
        this.g.b().d();
        return;
    L9:
        this.g.b().b();
        return;
    L8:
        this.g.c().d(false);
        goto L9
    }

    public static /* synthetic */ void F(r r0, int r1) {
        r0.j0(r1);
    }

    private void F0() {
        if (this.h.getStatus().f() == null) goto L5;
        int r0 = this.h.getStatus().f().intValue();
    L6:
        if (r0 != 0) goto L8;
        this.g.d().f();
        return;
    L8:
        this.g.d().e(r0, this.c.d());
        return;
    L5:
        r0 = 0;
        goto L6
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.base.d G(r r0) {
        return r0.c;
    }

    static /* synthetic */ void H(r r0) {
        r0.W();
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a I(r r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.base.h J(r r0) {
        return r0.g;
    }

    static /* synthetic */ void K(r r0) {
        r0.A0();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.context.c L(r r0) {
        return r0.d;
    }

    static /* synthetic */ MatchEffectLevel M(r r0, Long r1) {
        return r0.v0(r1);
    }

    static /* synthetic */ void N(r r0, long r1, com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r3, List r4) {
        r0.x0(r1, r3, r4);
    }

    private boolean O() {
        if ((System.currentTimeMillis() - this.h.m()) > 500) goto L5;
        return true;
    L5:
        return false;
    }

    private void P() {
        boolean r1 = false;
        if (this.h.getStatus().f() == null) goto L5;
        int r0 = this.h.getStatus().f().intValue();
    L6:
        if (r0 != 0) goto L9;
        return;
    L9:
        if (r0 != 2) goto L11;
        this.k = false;
    L11:
        int r3 = this.g.d().d();
        if (r0 == 2) goto L16;
        if (r0 == 1) goto L16;
        if (r0 == 6) goto L16;
    L18:
        if (r3 != 4) goto L23;
        if (r1 == false) goto L23;
        if (X() == false) goto L23;
        y0();
    L23:
        if (r0 != 4) goto L26;
        com.yy.base.taskexecutor.u.V(300, new h(this));
        return;
    L26:
        return;
    L16:
        r1 = true;
        goto L18
    L5:
        r0 = 0;
        goto L6
    }

    private List<com.yy.hiyo.channel.plugins.pickme.bean.a> Q(List<CPData> r5) {
        if (this.d != null) goto L5;
        return null;
    L5:
        if (com.yy.base.utils.r.f(r5) == true) goto L15;
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(this.d.getChannel().T2().E());
        ArrayList r1 = new ArrayList();
        Iterator<CPData> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L11;
        CPData r2 = r6.next();
        r1.add(com.yy.hiyo.channel.plugins.pickme.bean.a.f.a(r2, r0));
        goto L9
    L11:
        return r1;
    L15:
        return null;
    }

    private void R(@NonNull com.yy.hiyo.channel.plugins.pickme.bean.b r4, @NonNull com.yy.hiyo.channel.plugins.pickme.model.base.d<com.yy.hiyo.channel.plugins.pickme.bean.b> r5) {
        ArrayList r0 = new ArrayList(2);
        r0.add(Long.valueOf(r4.d()));
        r0.add(Long.valueOf(r4.h()));
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new e(this, r4, r5));
    }

    private Long S(List<CPData> r7) {
        if (r7 == null) goto L15;
        Iterator<CPData> r8 = r7.iterator();
    L5:
        if (r8.hasNext() == false) goto L15;
        CPData r0 = r8.next();
        if (r0.uid.longValue() == com.yy.appbase.account.b.n()) goto L9;
        if (r0.cp_uid.longValue() != com.yy.appbase.account.b.n()) goto L5;
        return r0.uid;
    L9:
        return r0.cp_uid;
    L15:
        return -1L;
    }

    private int T() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
    L15:
        return 0;
    L5:
        if (r0.isDestroy() == true) goto L15;
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r1 = ((PickMePresenter) this.d.getPresenter(PickMePresenter.class)).Df();
        if (r1 == null) goto L15;
        if (r1.getStatus() == null) goto L15;
        if (r1.getStatus().f() == null) goto L15;
        return r1.getStatus().f().intValue();
    }

    private WaitingSeatKvoData U() {
        return ((com.yy.hiyo.channel.service.seat.b) this.d.getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).t1();
    }

    private Long V(List<CPData> r5, long r6) {
        if (r5 == null) goto L13;
        Iterator<CPData> r7 = r5.iterator();
    L5:
        if (r7.hasNext() == false) goto L13;
        CPData r0 = r7.next();
        if (r6 == r0.cp_uid.longValue()) goto L11;
        if (r6 != r0.uid.longValue()) goto L5;
    L11:
        return r0.total_cp;
    L13:
        return -1L;
    }

    private void W() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getDialogLinkManager() == null) goto L10;
        this.d.getDialogLinkManager().x(new f0.e().e(x0.l(R.string.tips_close_pick_me_ensure, new Object[]{this.c.a()})).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new b(this)).c(true).g(true).a());
        return;
    }

    private boolean X() {
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = this.h;
        if (r0 != null) goto L7;
        return false;
    L7:
        return !com.yy.base.utils.r.f(r0.w().f());
    }

    private void Y() {
        com.yy.hiyo.channel.plugins.pickme.base.d r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c().isDestroy() == true) goto L9;
        ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).sf();
        return;
    }

    private void Z() {
        this.g.b().c(new com.yy.hiyo.channel.plugins.pickme.ui.c(this));
        this.g.d().c(new i(this));
        this.g.c().e(new a(this));
    }

    private boolean a0() {
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = this.h;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.L().f() != null) goto L8;
        return false;
    L8:
        if (this.h.L().f().intValue() != 2) goto L12;
        return true;
    L12:
        return false;
    }

    private boolean b0() {
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = this.h;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (S(r0.w().f()).longValue() < 0) goto L9;
        return true;
    L9:
        return false;
    }

    private /* synthetic */ void c0(Integer r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        q0(r1.intValue());
    }

    private /* synthetic */ void d0(Integer r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        s0(r1.intValue());
    }

    private /* synthetic */ void e0(PlayerUpdateData r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        r0(r1);
    }

    private /* synthetic */ void f0(Boolean r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        p0(r1.booleanValue());
    }

    public static /* synthetic */ void g(r r0, DialogInterface r1) {
        r0.o0(r1);
    }

    private /* synthetic */ void g0(com.yy.hiyo.channel.plugins.pickme.bean.g r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        t0(r1.a());
    }

    private /* synthetic */ void h0(List r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        C0(r1);
    }

    private /* synthetic */ void i0(Boolean r1) {
        if (r1.booleanValue() == false) goto L6;
        w0(true);
        return;
    }

    public static /* synthetic */ void j(r r0, Integer r1) {
        r0.d0(r1);
    }

    private /* synthetic */ void j0(int r4) {
        int r0 = com.yy.hiyo.channel.plugins.pickme.common.b.s(this.d.getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        if (r4 != 4) goto L5;
        com.yy.hiyo.channel.plugins.pickme.common.b.e(this.c.b().getRoomId(), r0, b0());
        w0(false);
        return;
    L5:
        com.yy.hiyo.channel.plugins.pickme.common.b.g(this.c.b().getRoomId(), com.yy.hiyo.channel.plugins.pickme.common.b.t(r4), r0);
        z0();
    }

    private /* synthetic */ void k0() {
        this.g.a().a();
    }

    public static /* synthetic */ void l(r r0, View r1) {
        r0.n0(r1);
    }

    private /* synthetic */ void l0() {
        this.g.a().c();
    }

    public static /* synthetic */ void m(r r0, Integer r1) {
        r0.c0(r1);
    }

    private /* synthetic */ void m0() {
        this.g.a().b();
    }

    private /* synthetic */ void n0(View r1) {
        u0();
    }

    private /* synthetic */ void o0(DialogInterface r1) {
        this.j = null;
    }

    private void p0(boolean r3) {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onCanPublishChanged, canStartPublish=%b", new Object[]{Boolean.valueOf(r3)});
        if (a0() == true) goto L5;
        return;
    L5:
        if (this.h.getStatus().f() != null) goto L7;
        return;
    L7:
        if (this.h.getStatus().f().intValue() != 2) goto L12;
        D0();
        return;
    }

    public static /* synthetic */ void q(r r0, com.yy.hiyo.channel.plugins.pickme.bean.g r1) {
        r0.g0(r1);
    }

    private void q0(int r4) {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onPlayStatusUpdate, status=" + r4, new Object[0]);
        if (a0() == false) goto L5;
        D0();
    L5:
        P();
        F0();
        if (O() == true) goto L8;
        return;
    L8:
        if (r4 != 1) goto L12;
        Runnable r5 = new com.yy.hiyo.channel.plugins.pickme.ui.e(this);
    L10:
        com.yy.base.taskexecutor.u.X(r5, 500);
        return;
    L12:
        if (r4 != 2) goto L15;
        r5 = new com.yy.hiyo.channel.plugins.pickme.ui.f(this);
        goto L10
    L15:
        if (r4 != 3) goto L19;
        r5 = new g(this);
        goto L10
    }

    private void r0(PlayerUpdateData r3) {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onPlayerUpdate, " + r3, new Object[0]);
    }

    public static /* synthetic */ void s(r r0, List r1) {
        r0.h0(r1);
    }

    private void s0(int r5) {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onRoleTypeUpdate, roleType=" + r5, new Object[0]);
        if (r5 != 2) goto L5;
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "is new pick me: %s", new Object[]{Boolean.valueOf(this.c.d())});
    L5:
        D0();
        F0();
    }

    private void t0(com.yy.hiyo.channel.plugins.pickme.bean.b r8) {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onShowMatchSuccessAnimNotify, " + r8, new Object[0]);
        String r1 = ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).rf(r8.d());
        String r0 = ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).rf(r8.h());
        if (p1.G(r1) == false) goto L6;
        r8.l(r1);
    L6:
        if (p1.G(r0) == false) goto L8;
        r8.s(r0);
    L8:
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "onShowMatchSuccessAnimNotify, leftHatUrl %s rightHatUrl : %s", new Object[]{r1, r0});
        R(r8, new d(this));
    }

    public static /* synthetic */ void u(r r0, Boolean r1) {
        r0.i0(r1);
    }

    private void u0() {
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(28);
        Long r1 = S(this.h.w().f());
        if (r1.longValue() <= 0) goto L5;
        ArrayList r2 = new ArrayList();
        r2.add(r1);
        r0.setSelectedUid(r2);
    L5:
        ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
    }

    public static /* synthetic */ void v(r r0) {
        r0.m0();
    }

    private MatchEffectLevel v0(Long r9) {
        com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0 = this.h;
        if (r0 != null) goto L7;
        com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "parseShowAnimLevel error, mDataProvider is null", new Object[0]);
    L6:
        return MatchEffectLevel.LOWER;
    L7:
        com.yy.hiyo.channel.plugins.pickme.bean.c r1 = r0.getConfig();
        if (r1 != null) goto L10;
        com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "parseShowAnimLevel error, config is null", new Object[0]);
        goto L6
    L10:
        List<CPShowConfig> r2 = r1.c();
        if (r2.isEmpty() == false) goto L13;
        com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "parseShowAnimLevel error, configList is empty", new Object[0]);
        goto L6
    L13:
        MatchEffectLevel r3 = MatchEffectLevel.LOWER;
        Iterator<CPShowConfig> r4 = r2.iterator();
    L15:
        if (r4.hasNext() == false) goto L30;
        CPShowConfig r5 = r4.next();
        if (r9.longValue() < r5.level_cp.longValue()) goto L15;
        if (ShowLevel.ShowLevelOne.getValue() == r5.level.intValue()) goto L20;
        if (ShowLevel.ShowLevelTwo.getValue() == r5.level.intValue()) goto L23;
        if (ShowLevel.ShowLevelThree.getValue() == r5.level.intValue()) goto L26;
        if (ShowLevel.ShowLevelFour.getValue() != r5.level.intValue()) goto L15;
        r3 = MatchEffectLevel.ULTIMATE;
        goto L15
    L26:
        r3 = MatchEffectLevel.MEDIUM;
        goto L15
    L23:
        r3 = MatchEffectLevel.PRIMARY;
        goto L15
    L20:
        r3 = MatchEffectLevel.LOWER;
        goto L15
    L30:
        return r3;
    }

    public static /* synthetic */ void w(r r0) {
        r0.l0();
    }

    private void w0(boolean r6) {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getDialogLinkManager() == null) goto L14;
        com.yy.hiyo.channel.plugins.pickme.bean.c r1 = this.h.getConfig();
        if (r1 != null) goto L11;
        com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "showCpDescDialog error, config == null", new Object[0]);
        return;
    L11:
        Long r2 = V(this.h.w().f(), com.yy.appbase.account.b.n());
        List<com.yy.hiyo.channel.plugins.pickme.bean.a> r3 = Q(this.h.w().f());
        this.j = new CPDescDialog.a(this.d.getContext()).n(r1.c(), r1.a()).r(r2.longValue()).o(r3).q(r6).p(new q(this)).i(new com.yy.hiyo.channel.plugins.pickme.ui.d(this)).a();
        this.d.getDialogLinkManager().x(this.j);
        com.yy.hiyo.channel.plugins.pickme.common.b.f(this.c.b().getRoomId(), com.yy.hiyo.channel.plugins.pickme.common.b.s(this.d.getChannel().T2().Eb(com.yy.appbase.account.b.n())), b0());
        return;
    }

    private void x0(long r9, com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r11, List<PackageGiftInfo> r12) {
        if (com.yy.base.utils.r.f(r12) == false) goto L5;
        return;
    L5:
        ((IRevenueToolsModulePresenter) this.d.getPresenter(IRevenueToolsModulePresenter.class)).Nf(r11.a().E(), r9, BubbleStyle.ArrowDirection.Up, x0.k(R.string.pickme_manager_send_gift_guide), r12);
    }

    public static /* synthetic */ void y(r r0) {
        r0.B0();
    }

    private void y0() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getDialogLinkManager() == null) goto L10;
        com.yy.appbase.ui.dialog.l r1 = com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(x0.k(R.string.pickme_limit_error_version_tips)).j();
        this.d.getDialogLinkManager().x(r1);
        return;
    }

    public static /* synthetic */ void z(r r0, Boolean r1) {
        r0.f0(r1);
    }

    private void z0() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getDialogLinkManager() == null) goto L17;
        com.yy.hiyo.channel.plugins.pickme.bean.c r1 = this.h.getConfig();
        CPDiamond r2 = null;
        if (r1 == null) goto L10;
        r2 = r1.a();
        List<CPShowConfig> r3 = r1.c();
    L11:
        this.d.getDialogLinkManager().x(new PickMeRuleDialog.a(this.d.getContext()).n(r2, r3).l());
        int r4 = 0;
        if (this.h.getStatus().f() == null) goto L14;
        r4 = this.h.getStatus().f().intValue();
    L14:
        com.yy.hiyo.channel.plugins.pickme.common.b.h(this.c.b().getRoomId(), com.yy.hiyo.channel.plugins.pickme.common.b.t(r4), com.yy.hiyo.channel.plugins.pickme.common.b.s(this.d.getChannel().T2().Eb(com.yy.appbase.account.b.n())));
        return;
    L10:
        r3 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.a, com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void clear() {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "clear", new Object[0]);
        super.clear();
        RelativeLayout r1 = this.f;
        if (r1 != null) goto L15;
    L13:
        this.h = null;
        return;
    L15:
    L10:
        e = move-exception;
        com.yy.base.logger.m.d("FTPickMe#PickMeViewController", "mWindow.getExtLayer() removeView error, " + e.getMessage(), new Object[0]);
    L12:
        this.f = null;
        goto L13
    L5:
        if (r1.getParent() == null) goto L12;
        if ((this.f.getParent() instanceof ViewGroup) == false) goto L12;
        ((ViewGroup) this.f.getParent()).removeView(this.f);     // Catch: Exception -> L10
        goto L12
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void n() {
        Y();
        this.i.a();
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public void onListChange(com.yy.base.event.kvo.b r1) {
        if ((r1.o() instanceof List) == false) goto L6;
        E0();
        return;
    }

    @KvoMethodAnnotation(name = "key_auto_invite", sourceClass = WaitingSeatKvoData.class)
    public void onSeatAutoInviteChange(com.yy.base.event.kvo.b r3) {
        if ((r3.o() instanceof Boolean) == true) goto L5;
        return;
    L5:
        if (this.l == false) goto L8;
        this.l = false;
        return;
    L8:
        boolean r4 = ((Boolean) r3.o()).booleanValue();
        com.yy.hiyo.channel.plugins.pickme.common.b.i(this.d.getChannel().e(), com.yy.hiyo.channel.plugins.pickme.common.b.t(T()), r4);
    }

    @KvoMethodAnnotation(name = "kvo_has_entrance", sourceClass = WaitingSeatKvoData.class)
    public void onSeatChange(com.yy.base.event.kvo.b r1) {
        if ((r1.o() instanceof Boolean) == false) goto L6;
        E0();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_waiting_queue", sourceClass = WaitingSeatKvoData.class)
    public void onTotalChange(com.yy.base.event.kvo.b r2) {
        if ((r2.o() instanceof Integer) == false) goto L6;
        int r3 = ((Integer) r2.o()).intValue();
        this.g.c().a(r3);
        this.g.b().a(r3);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_opened_queue_white", sourceClass = WaitingSeatKvoData.class)
    public void onWhiteRoomChange(com.yy.base.event.kvo.b r1) {
        if ((r1.o() instanceof com.yy.hiyo.channel.cbase.model.data.a) == false) goto L6;
        E0();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.a, com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void pause() {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "pause", new Object[0]);
        super.pause();
        com.yy.hiyo.channel.plugins.pickme.ui.base.h r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() == null) goto L9;
        this.g.a().onPause();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.a, com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void resume() {
        com.yy.base.logger.m.l("FTPickMe#PickMeViewController", "resume", new Object[0]);
        super.resume();
        com.yy.hiyo.channel.plugins.pickme.ui.base.h r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.e() == null) goto L9;
        this.g.e().onResume();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void x(@NotNull com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r4) {
        this.h = r4;
        this.g.e().qb(new c(this));
        this.g.e().wd(this.c);
        this.g.e().O6(this.h, a());
        r4.getStatus().j(a(), new j(this));
        r4.L().j(a(), new k(this));
        r4.s().j(a(), new l(this));
        r4.b().j(a(), new m(this));
        r4.j().j(a(), new n(this));
        r4.w().j(a(), new o(this));
        r4.A().j(a(), new p(this));
        this.i.d(U().getWaitingList());
        this.i.d(U());
    }
}
