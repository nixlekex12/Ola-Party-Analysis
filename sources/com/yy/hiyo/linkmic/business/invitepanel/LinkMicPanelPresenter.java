package com.yy.hiyo.linkmic.business.invitepanel;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import com.yy.hiyo.linkmic.business.dialog.AudienceLinkPayDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkMicPanelPresenter implements com.yy.hiyo.linkmic.business.invitepanel.c {

    @NotNull
    private static final a m = null;

    @NotNull
    private final LinkMicMvpContext a;

    @Nullable
    private LinkMicInvitePanel b;

    @NotNull
    private final LinkMicMvpContext c;

    @NotNull
    private final List<com.yy.appbase.data.o> d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final List<com.yy.hiyo.linkmic.data.entity.f> f;

    @NotNull
    private final List<com.yy.hiyo.linkmic.data.entity.f> g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final androidx.lifecycle.t<Boolean> i;

    @NotNull
    private final androidx.lifecycle.t<List<Long>> j;
    private boolean k;

    @NotNull
    private final kotlin.j l;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function2<Integer, String, Unit> {
        final /* synthetic */ LinkMicPanelPresenter a;
        final /* synthetic */ boolean b;

        b(LinkMicPanelPresenter r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(int r1, @Nullable String r2) {
            if (com.yy.hiyo.proto.r.u(r1) == false) goto L6;
            LinkMicPanelPresenter.l(this.a).q(Boolean.valueOf(this.b));
            return;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class c implements Function2<Integer, String, Unit> {
        final /* synthetic */ LinkMicPanelPresenter a;

        c(LinkMicPanelPresenter r1) {
            this.a = r1;
        }

        public void a(int r3, @Nullable String r4) {
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
            LinkMicPanelPresenter.k(this.a).o(com.yy.appbase.account.b.n(), "3");
            return;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class d implements Function2<Integer, String, Unit> {
        final /* synthetic */ LinkMicPanelPresenter a;

        d(LinkMicPanelPresenter r1) {
            this.a = r1;
        }

        public void a(int r3, @Nullable String r4) {
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
            LinkMicPanelPresenter.k(this.a).o(com.yy.appbase.account.b.n(), "3");
            return;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class e implements Function2<Integer, String, Unit> {
        final /* synthetic */ com.yy.hiyo.linkmic.data.entity.f a;
        final /* synthetic */ LinkMicPanelPresenter b;

        e(com.yy.hiyo.linkmic.data.entity.f r1, LinkMicPanelPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(int r13, @Nullable String r14) {
            if (r13 != ECode.NO_IN_JOIN_MIC_QUEUE.getValue()) goto L10;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_anchor_accept_error, 0);
            com.yy.hiyo.linkmic.data.entity.f r15 = this.a;
            if (r15 == null) goto L11;
            UserInfoKS r16 = r15.c();
            if (r16 == null) goto L12;
            LinkMicPanelPresenter r17 = this.b;
            com.yy.hiyo.linkmic.data.entity.d r11 = new com.yy.hiyo.linkmic.data.entity.d(r16.uid, com.yy.appbase.account.b.n(), JoinMicType.JOIN_MIC_TYPE_NONE.getValue(), true, null, null, 48, null);
            r17.m().h().n(r11);
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class f implements Function2<Integer, String, Unit> {
        final /* synthetic */ long a;
        final /* synthetic */ LinkMicPanelPresenter b;

        f(long r1, LinkMicPanelPresenter r3) {
            this.a = r1;
            this.b = r3;
        }

        public void a(int r12, @Nullable String r13) {
            com.yy.hiyo.linkmic.data.entity.d r14 = new com.yy.hiyo.linkmic.data.entity.d(this.a, com.yy.appbase.account.b.n(), JoinMicType.JOIN_MIC_TYPE_NONE.getValue(), true, null, null, 48, null);
            this.b.m().h().n(r14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class g implements Function2<Integer, String, Unit> {
        g() {
        }

        public void a(int r1, @Nullable String r2) {
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
            a(r1.intValue(), r2);
            return Unit.a;
        }
    }

    public static final class h extends com.yy.framework.core.ui.l.f {
        h() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.Yd(r1, r2);
        }
    }

    public static final class i implements kotlin.jvm.functions.o<Boolean, List<? extends Long>, Long, List<? extends Long>, Unit> {
        final /* synthetic */ LinkMicPanelPresenter a;

        i(LinkMicPanelPresenter r1) {
            this.a = r1;
        }

        public void a(boolean r1, @Nullable List<Long> r2, long r3, @NotNull List<Long> r5) {
            Intrinsics.checkNotNullParameter(r5, "priceList");
            LinkMicPanelPresenter.l(this.a).q(Boolean.valueOf(r1));
            LinkMicPanelPresenter.g(this.a).q(r5);
        }

        @Override // kotlin.jvm.functions.o
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r7, List<? extends Long> r8, Long r9, List<? extends Long> r10) {
            a(r7.booleanValue(), r8, r9.longValue(), r10);
            return Unit.a;
        }
    }

    static {
        m = new a(null);
    }

    public LinkMicPanelPresenter(@NotNull LinkMicMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.c = r2;
        this.d = new ArrayList();
        this.e = kotlin.k.b(new LinkMicPanelPresenter$micModel$2(this));
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = kotlin.k.b(LinkMicPanelPresenter$linkMicTabHelper$2.INSTANCE);
        this.i = new androidx.lifecycle.t();
        this.j = new androidx.lifecycle.t();
        this.k = true;
        this.l = kotlin.k.b(new LinkMicPanelPresenter$linkMicStatus$2(this));
    }

    public static /* synthetic */ void f(boolean r0, LinkMicPanelPresenter r1, View r2) {
        t(r0, r1, r2);
    }

    public static final /* synthetic */ androidx.lifecycle.t g(LinkMicPanelPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ a0 h(LinkMicPanelPresenter r0) {
        return r0.o();
    }

    public static final /* synthetic */ List i(LinkMicPanelPresenter r0) {
        return r0.f;
    }

    public static final /* synthetic */ LinkMicMvpContext j(LinkMicPanelPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.business.invitepanel.h k(LinkMicPanelPresenter r0) {
        return r0.p();
    }

    public static final /* synthetic */ androidx.lifecycle.t l(LinkMicPanelPresenter r0) {
        return r0.i;
    }

    private final a0 o() {
        return (a0) this.h.getValue();
    }

    private final com.yy.hiyo.linkmic.business.invitepanel.h p() {
        return (com.yy.hiyo.linkmic.business.invitepanel.h) this.e.getValue();
    }

    private final boolean s(final boolean r4, long r5) {
        if (com.yy.appbase.account.a.a().getBoolean("audience_link_pay_dialog_no_tips", false) == false) goto L5;
        return false;
    L5:
        new AudienceLinkPayDialog.a(this.a.getContext()).o(r5, r4).n(new z(r4, this)).h(false).a().v();
        return true;
    }

    private static final void t(boolean r2, LinkMicPanelPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 == false) goto L5;
        com.yy.hiyo.linkmic.business.invitepanel.c.a.b(r3, false, 1, null);
        return;
    L5:
        com.yy.hiyo.linkmic.business.invitepanel.c.a.c(r3, false, 1, null);
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.b
    public void a(@Nullable com.yy.hiyo.linkmic.data.entity.f r7) {
        com.yy.hiyo.linkmic.data.model.b r0 = this.c.h();
        if (r7 == null) goto L7;
        UserInfoKS r1 = r7.c();
        if (r1 == null) goto L7;
        long r2 = r1.uid;
    L8:
        r0.F(r2, this.c.g(), new g());
        if (r7 == null) goto L14;
        UserInfoKS r8 = r7.c();
        if (r8 == null) goto L15;
        com.yy.hiyo.linkmic.report.a.a.l(r8.uid, c(), l1());
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r2 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.b
    public void b(@Nullable com.yy.hiyo.linkmic.data.entity.f r6) {
        com.yy.hiyo.linkmic.business.invitepanel.c.a.a(this, false, 1, null);
        com.yy.hiyo.linkmic.data.model.b r0 = this.c.h();
        String r1 = this.c.g();
        if (r6 == null) goto L7;
        UserInfoKS r2 = r6.c();
        if (r2 == null) goto L7;
        long r3 = r2.uid;
    L8:
        r0.v(r1, r3, new e(r6, this));
        if (r6 == null) goto L14;
        UserInfoKS r7 = r6.c();
        if (r7 == null) goto L15;
        com.yy.hiyo.linkmic.report.a.a.q(r7.uid);
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r3 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public boolean c() {
        return this.a.k().a().c();
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.b
    public void d(long r8, boolean r10) {
        this.c.h().s(this.c.g(), r8, r10, new f(r8, this));
        if (r10 == false) goto L5;
        com.yy.hiyo.linkmic.report.a.a.r(r8);
        return;
    L5:
        com.yy.hiyo.linkmic.report.a.a.c();
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.b
    public void e(@Nullable com.yy.hiyo.linkmic.data.entity.f r3) {
        s1(false);
        if (r3 == null) goto L8;
        UserInfoKS r4 = r3.c();
        if (r4 == null) goto L9;
        long r0 = r4.uid;
        this.c.k().a().b(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public long l1() {
        Long r0 = this.c.h().l().f();
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.longValue();
    }

    @NotNull
    public final LinkMicMvpContext m() {
        return this.a;
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void m1(boolean r2) {
        if (this.k == false) goto L7;
        LinkMicInvitePanel r0 = this.b;
        if (r0 == null) goto L7;
        r0.setCurrentTab(r2 ? 1 : 0);
    L7:
        this.k = false;
    }

    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.e> n() {
        return (LiveData) this.l.getValue();
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void n1(boolean r8, long r9) {
        this.c.h().B(this.c.g(), r8, r9, new b(this, r8));
        com.yy.hiyo.linkmic.report.a.a.a(r8 ? 1 : 0);
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    @NotNull
    public androidx.lifecycle.t<List<Long>> o1() {
        return this.j;
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void p1(boolean r9) {
        long r4 = l1();
        if (r9 == true) goto L11;
        if (r4 <= 0) goto L11;
        if (s(false, r4) == false) goto L11;
        com.yy.base.logger.m.l("FTLinkMic.LinkMicPanelPresenter", "joinVoice show Pay dialog tips", new Object[0]);
        return;
    L11:
        if (r4 <= 0) goto L16;
        long r1 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getDiamondAmount();
        com.yy.base.logger.m.l("FTLinkMic.LinkMicPanelPresenter", "joinVoice price:" + r4 + ", amount:" + r1, new Object[0]);
        if (r1 >= r4) goto L16;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).showPayErrorToast(false, this.c.g());
        return;
    L16:
        this.c.h().j(this.c.g(), this.c.k().a().getOwnerUid(), r4, JoinMicType.JAT_RADIO.getValue(), new d(this));
    }

    public final void q() {
        s1(false);
        this.b = null;
        o().b();
        p().p();
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void q1(boolean r9) {
        long r4 = l1();
        if (r9 == true) goto L11;
        if (r4 <= 0) goto L11;
        if (s(true, r4) == false) goto L11;
        com.yy.base.logger.m.l("FTLinkMic.LinkMicPanelPresenter", "joinVoice show Pay dialog tips", new Object[0]);
        return;
    L11:
        if (r4 <= 0) goto L16;
        long r1 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getDiamondAmount();
        com.yy.base.logger.m.l("FTLinkMic.LinkMicPanelPresenter", "joinVoice price:" + r4 + ", amount:" + r1, new Object[0]);
        if (r1 >= r4) goto L16;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).showPayErrorToast(false, this.c.g());
        return;
    L16:
        this.c.h().j(this.c.g(), this.c.k().a().getOwnerUid(), r4, JoinMicType.JAT_VIDEO.getValue(), new c(this));
    }

    public final void r(boolean r13) {
        com.yy.base.logger.m.l("FTLinkMic.LinkMicPanelPresenter", "showInvitePanel", new Object[0]);
        LinkMicInvitePanel r1 = this.b;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        p().r(r13);
        if (r13 == true) goto L16;
    L17:
        if (r13 == false) goto L19;
    L22:
        if (this.b != null) goto L30;
        List<com.yy.appbase.data.o> r3 = this.d;
        a0 r4 = o();
        Context r5 = this.c.getContext();
        if (r13 == false) goto L26;
        String r7 = x0.k(R.string.tips_waiting_tittle);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(\n             …                        )");
        r3.add(r4.a(r5, "1", r7, this, this.c, this.f, n()));
        List<com.yy.appbase.data.o> r6 = this.d;
        a0 r8 = o();
        Context r9 = this.c.getContext();
        String r10 = x0.k(R.string.tips_online_tittle);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(\n             …                        )");
        r6.add(r8.a(r9, "2", r10, this, this.c, this.g, n()));
        p().m("1", this.f);
        com.yy.hiyo.linkmic.business.invitepanel.h r11 = p();
        List<com.yy.hiyo.linkmic.data.entity.f> r12 = this.g;
        String r14 = "2";
    L27:
        r11.m(r14, r12);
        LinkMicInvitePanel r15 = new LinkMicInvitePanel(this.c, this, r13, new LinkMicPanelPresenter$showInvitePanel$1(this));
        this.b = r15;
        r15.setListener(new h());
        LinkMicInvitePanel r16 = this.b;
        if (r16 == null) goto L36;
        r16.setPageEntityList(this.d);
    L36:
        u();
        this.k = true;
        this.c.k().a().a().xc(this.b, true);
        com.yy.hiyo.linkmic.data.entity.e r17 = this.a.h().c().f();
        if (r17 != null) goto L39;
        return;
    L39:
        if (r17.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L54;
        Long r18 = r17.f();
        long r19 = com.yy.appbase.account.b.n();
        if (r18 != null) goto L44;
        return;
    L44:
        if (r18.longValue() != r19) goto L55;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_no_invite_link_mic, 0);
        return;
    L55:
        return;
    L54:
        return;
    L26:
        String r20 = x0.k(R.string.tips_guest_tittle);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(\n             …                        )");
        r3.add(r4.a(r5, "3", r20, this, this.c, this.f, n()));
        r11 = p();
        r12 = this.f;
        r14 = "3";
        goto L27
    L30:
        Iterator<T> r110 = this.d.iterator();
    L32:
        if (r110.hasNext() == false) goto L36;
        com.yy.appbase.data.o r21 = (com.yy.appbase.data.o) r110.next();
        LinkMicInviteTab r22 = o().c().get(r21.a());
        if (r22 == null) goto L32;
        LinkMicInviteTab.c4(r22, false, 1, null);
        goto L32
    L19:
        if (this.d.size() != 2) goto L22;
    L20:
        this.d.clear();
        this.b = null;
        goto L22
    L16:
        if (this.d.size() == 1) goto L20;
    L10:
        if (this.b == null) goto L52;
        s1(false);
        return;
    L52:
        return;
    L5:
        if (r1.isShowing() != true) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void r1(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "tabType");
        p().l(r2, r3);
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    public void s1(boolean r3) {
        this.c.k().a().a().jc(this.b, r3);
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    @NotNull
    public androidx.lifecycle.t<Boolean> t1() {
        return this.i;
    }

    public final void u() {
        this.c.h().g(this.c.g(), this.c.k().a().getOwnerUid(), new i(this), false);
    }

    @Override // com.yy.hiyo.linkmic.business.invitepanel.c
    @NotNull
    public LiveData<Long> u1() {
        return this.c.h().l();
    }
}
