package com.yy.hiyo.channel.plugins.cp.room;

import android.content.Context;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.plugins.cp.room.panel.CpApplyPanel;
import com.yy.hiyo.channel.plugins.cp.room.panel.d;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.couples.EasyGiftCpInvite;
import net.ihago.money.api.couples.ProcessApplicationReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpApplyManager implements d {

    @NotNull
    private static final a f = null;

    @NotNull
    private final m a;
    private final long b;

    @Nullable
    private CpApplyPanel c;

    @NotNull
    private final j d;

    @NotNull
    private Runnable e;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements e<GiftItemInfo> {
        final /* synthetic */ CpApplyManager a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ EasyGiftCpInvite c;

        b(CpApplyManager r1, AbstractWindow r2, EasyGiftCpInvite r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r5) {
            if (r5 == null) goto L5;
            CpApplyManager r0 = this.a;
            AbstractWindow r1 = this.b;
            EasyGiftCpInvite r2 = this.c;
            Intrinsics.checkNotNullExpressionValue(r1, "window");
            CpApplyManager.h(r0, (DefaultWindow) r1, r2, r5);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ CpApplyManager a;

        c(CpApplyManager r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r2) {
            super.o9(r2);
            u.Z(CpApplyManager.f(this.a));
            CpApplyPanel r3 = CpApplyManager.e(this.a);
            if (r3 == null) goto L5;
            r3.setListener(null);
        L5:
            CpApplyManager.g(this.a, null);
        }
    }

    static {
        f = new a(null);
    }

    public CpApplyManager(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = 120000;
        this.d = k.b(CpApplyManager$rpcService$2.INSTANCE);
        this.e = new com.yy.hiyo.channel.plugins.cp.room.a(this);
    }

    public static /* synthetic */ void d(CpApplyManager r0) {
        s(r0);
    }

    public static final /* synthetic */ CpApplyPanel e(CpApplyManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ Runnable f(CpApplyManager r0) {
        return r0.e;
    }

    public static final /* synthetic */ void g(CpApplyManager r0, CpApplyPanel r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void h(CpApplyManager r0, DefaultWindow r1, EasyGiftCpInvite r2, GiftItemInfo r3) {
        r0.t(r1, r2, r3);
    }

    public static final /* synthetic */ void i(CpApplyManager r0, DefaultWindow r1, com.yy.hiyo.cp.base.bean.c r2, long r3) {
        r0.u(r1, r2, r3);
    }

    private final com.yy.hiyo.cp.base.bean.c k(EasyGiftCpInvite r5, GiftItemInfo r6) {
        com.yy.hiyo.cp.base.bean.c r0 = new com.yy.hiyo.cp.base.bean.c();
        r0.q(false);
        r0.m(r6.getPropsId());
        r0.r(r5.sender);
        r0.p(r5.receiver);
        String r2 = r6.getStaticIcon();
        Intrinsics.checkNotNullExpressionValue(r2, "result.staticIcon");
        r0.n(r2);
        String r7 = x0.l(R.string.tips_cp_send_accept, new Object[]{r5.sender.nick, r6.getName()});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_…sender.nick, result.name)");
        r0.s(r7);
        String r8 = x0.k(R.string.tips_cp_accept_content);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_cp_accept_content)");
        r0.k(r8);
        String r9 = x0.k(R.string.tips_cp_accept);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_cp_accept)");
        r0.j(r9);
        String r10 = x0.k(R.string.tips_cp_reject);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_cp_reject)");
        r0.o(r10);
        return r0;
    }

    private final CpApplyPanel m() {
        if (this.c != null) goto L5;
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        CpApplyPanel r0 = new CpApplyPanel(r1, this);
        this.c = r0;
        r0.setListener(new c(this));
    L5:
        CpApplyPanel r2 = this.c;
        Intrinsics.e(r2);
        return r2;
    }

    private final net.ihago.money.api.couples.a n() {
        return (net.ihago.money.api.couples.a) this.d.getValue();
    }

    private final void o(DefaultWindow r3, String r4, String r5) {
        String r1 = "";
        if (Intrinsics.c(r3.getName(), "ChannelWindow") == false) goto L17;
        com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r6 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r7 = r6.R2();
        if (r7 == null) goto L11;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L11;
        String r9 = r8.getId();
    L12:
        if (r9 == null) goto L15;
        r1 = r9;
    L15:
        String r10 = "1";
    L20:
        com.yy.hiyo.channel.plugins.cp.hiido.a.a.b(r1, r10, r4, r5);
        return;
    L11:
        r9 = null;
        goto L12
    L17:
        if (Intrinsics.c(r3.getName(), "MessagePage") == false) goto L19;
        r1 = "im";
        r10 = "2";
        goto L20
    L19:
        r10 = "";
        goto L20
    }

    private final void p(DefaultWindow r3, String r4) {
        String r1 = "";
        if (Intrinsics.c(r3.getName(), "ChannelWindow") == false) goto L17;
        com.yy.hiyo.channel.base.service.j r5 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r5 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 == null) goto L11;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L11;
        String r8 = r7.getId();
    L12:
        if (r8 == null) goto L15;
        r1 = r8;
    L15:
        String r9 = "1";
    L20:
        com.yy.hiyo.channel.plugins.cp.hiido.a.a.c(r1, r9, r4);
        return;
    L11:
        r8 = null;
        goto L12
    L17:
        if (Intrinsics.c(r3.getName(), "MessagePage") == false) goto L19;
        r1 = "im";
        r9 = "2";
        goto L20
    L19:
        r9 = "";
        goto L20
    }

    private final void q(final com.yy.hiyo.cp.base.bean.c r6) {
        net.ihago.money.api.couples.a r0 = n();
        Boolean r2 = Boolean.TRUE;
        if (r6 == null) goto L7;
        UserInfo r3 = r6.g();
        if (r3 == null) goto L7;
        Long r4 = r3.uid;
    L8:
        r0.f(new ProcessApplicationReq(r2, Long.valueOf(CommonExtensionsKt.p(r4)))).a().a(new CpApplyManager$rpcAccept$1(this, r6));
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void r(final com.yy.hiyo.cp.base.bean.c r6) {
        net.ihago.money.api.couples.a r0 = n();
        Boolean r2 = Boolean.FALSE;
        if (r6 == null) goto L7;
        UserInfo r3 = r6.g();
        if (r3 == null) goto L7;
        Long r4 = r3.uid;
    L8:
        r0.f(new ProcessApplicationReq(r2, Long.valueOf(CommonExtensionsKt.p(r4)))).a().a(new CpApplyManager$rpcReject$1(r6)).a(CpApplyManager$rpcReject$2.INSTANCE);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void s(CpApplyManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        CpApplyPanel r2 = r1.c;
        if (r2 == null) goto L6;
        r2.X();
        return;
    }

    private final void t(DefaultWindow r4, EasyGiftCpInvite r5, GiftItemInfo r6) {
        u.Z(this.e);
        u.X(this.e, this.b);
        CpApplyPanel r0 = m();
        e0 r1 = r4.getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r1, "window.panelLayer");
        r0.Z(r1);
        m().setData(k(r5, r6));
        p(r4, "1");
    }

    private final void u(DefaultWindow r4, com.yy.hiyo.cp.base.bean.c r5, long r6) {
        CpApplyPanel r0 = m();
        e0 r1 = r4.getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r1, "window.panelLayer");
        r0.Z(r1);
        m().setData(v(r5, r6));
        p(r4, "2");
    }

    private final com.yy.hiyo.cp.base.bean.c v(com.yy.hiyo.cp.base.bean.c r2, long r3) {
        r2.q(true);
        r2.l(r3);
        String r4 = x0.l(R.string.tips_cp_get, new Object[]{Long.valueOf(r3)});
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_cp_get, cPValue)");
        r2.s(r4);
        String r5 = x0.k(R.string.tips_cp_return);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_cp_return)");
        r2.k(r5);
        String r6 = x0.k(R.string.tips_cp_return_btn);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_cp_return_btn)");
        r2.j(r6);
        String r7 = x0.k(R.string.tips_cp_return_ignore);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_cp_return_ignore)");
        r2.o(r7);
        return r2;
    }

    @Override // com.yy.hiyo.channel.plugins.cp.room.panel.d
    public void a(@Nullable com.yy.hiyo.cp.base.bean.c r3) {
        CpApplyPanel r0 = this.c;
        if (r0 == null) goto L5;
        r0.X();
    L5:
        boolean r1 = true;
        if (r3 != null) goto L8;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L13;
        String r4 = "2";
    L14:
        AbstractWindow r2 = this.a.k2().f();
        if ((r2 instanceof DefaultWindow) == false) goto L18;
        o((DefaultWindow) r2, r4, "5");
        return;
    L18:
        return;
    L13:
        r4 = "1";
        goto L14
    L8:
        if (r3.i() != true) goto L10;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.cp.room.panel.d
    public void b(@Nullable com.yy.hiyo.cp.base.bean.c r5) {
        CpApplyPanel r0 = this.c;
        if (r0 == null) goto L5;
        r0.X();
    L5:
        boolean r1 = true;
        if (r5 != null) goto L8;
    L10:
        r1 = false;
    L11:
        String r2 = "2";
        if (r1 == false) goto L14;
        String r6 = "4";
    L15:
        AbstractWindow r3 = this.a.k2().f();
        if ((r3 instanceof DefaultWindow) == false) goto L19;
        o((DefaultWindow) r3, r2, r6);
        return;
    L19:
        return;
    L14:
        r(r5);
        r2 = "1";
        r6 = "2";
        goto L15
    L8:
        if (r5.i() != true) goto L10;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.cp.room.panel.d
    public void c(@Nullable com.yy.hiyo.cp.base.bean.c r6) {
        CpApplyPanel r0 = this.c;
        if (r0 == null) goto L5;
        r0.X();
    L5:
        boolean r1 = true;
        if (r6 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L18;
        AbstractWindow r3 = this.a.k2().f();
        if (Intrinsics.c(r3.getName(), "ChannelWindow") == false) goto L16;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO("hago://channel/openGiftPanel?prop_id=" + r6.c());
    L19:
        if (r6 != null) goto L21;
    L23:
        r1 = false;
    L24:
        String r7 = "1";
        if (r1 == false) goto L27;
        r7 = "2";
        String r4 = "3";
    L28:
        AbstractWindow r5 = this.a.k2().f();
        if ((r5 instanceof DefaultWindow) == false) goto L32;
        o((DefaultWindow) r5, r7, r4);
        return;
    L32:
        return;
    L27:
        r4 = "1";
        goto L28
    L21:
        if (r6.i() != true) goto L23;
    L16:
        if (Intrinsics.c(r3.getName(), "MessagePage") == false) goto L19;
        com.yy.base.logger.m.l("CpApplyManager", "return, acceptClick is im", new Object[0]);
        goto L19
    L18:
        q(r6);
        goto L19
    L8:
        if (r6.i() != true) goto L10;
        r2 = true;
        goto L11
    }

    public final void j(@NotNull EasyGiftCpInvite r5) {
        Intrinsics.checkNotNullParameter(r5, "easyGiftCpInvite");
        AbstractWindow r0 = this.a.k2().f();
        if (Intrinsics.c(r0.getName(), "ChannelWindow") == true) goto L6;
        return;
    L6:
        if ((r0 instanceof DefaultWindow) == false) goto L9;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).K6((int) r5.prop_id.longValue(), new b(this, r0, r5));
        return;
    }

    @NotNull
    public final m l() {
        return this.a;
    }
}
