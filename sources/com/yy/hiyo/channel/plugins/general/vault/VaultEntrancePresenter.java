package com.yy.hiyo.channel.plugins.general.vault;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.component.familygroup.views.FamilyLuckyBagCanBeDividedTipsLayout;
import com.yy.hiyo.channel.component.familygroup.views.FamilyLuckyBagToastLayout;
import com.yy.hiyo.channel.component.familygroup.views.GetLuckyBagResultLayout;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.money.api.family.Prize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VaultEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a u = null;

    @Nullable
    private Function0<Unit> h;

    @Nullable
    private h i;

    @Nullable
    private FamilyLuckyBagToastLayout j;

    @Nullable
    private GetLuckyBagResultLayout k;

    @Nullable
    private FamilyLuckyBagCanBeDividedTipsLayout l;

    @NotNull
    private final j m;

    @Nullable
    private String n;

    @NotNull
    private String o;

    @Nullable
    private com.yy.hiyo.channel.base.bean.family.b p;
    private boolean q;
    private boolean r;

    @NotNull
    private String s;

    @Nullable
    private com.yy.hiyo.channel.base.service.j t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ VaultEntrancePresenter a;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.family.b b;

        b(VaultEntrancePresenter r1, com.yy.hiyo.channel.base.bean.family.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            h r4 = VaultEntrancePresenter.sf(this.a);
            if (r4 == null) goto L6;
            r4.v0();
            return;
        }

        public void a(@Nullable z r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 == null) goto L13;
            String r0 = r5.d();
            if (r0 == null) goto L13;
            com.yy.hiyo.channel.base.service.j r1 = ((l) ServiceManagerProxy.getService(l.class)).tm(r0);
            if (r1 == null) goto L13;
            g0 r2 = r1.E3();
            if (r2 == null) goto L13;
            FamilyData r3 = r2.k0();
            if (r3 == null) goto L13;
            boolean r4 = r3.getFuncCoffer();
        L14:
            if (r5 != null) goto L16;
        L47:
            h r7 = VaultEntrancePresenter.sf(this.a);
            if (r7 == null) goto L50;
            r7.v0();
        L50:
            h r8 = VaultEntrancePresenter.sf(this.a);
            if (r8 == null) goto L53;
            r8.u0();
        L53:
            h r9 = VaultEntrancePresenter.sf(this.a);
            if (r9 == null) goto L61;
            r9.t0();
            return;
        L61:
            return;
        L16:
            if (VaultEntrancePresenter.uf(this.a, r5) == true) goto L47;
            if (r4 == false) goto L47;
            StringBuilder r10 = new StringBuilder();
            r10.append("fid=");
            r10.append(VaultEntrancePresenter.qf(this.a));
            r10.append(", hadGain=");
            com.yy.hiyo.channel.base.bean.family.b r11 = this.b;
            Integer r12 = null;
            if (r11 == null) goto L22;
            Boolean r13 = Boolean.valueOf(r11.e());
        L23:
            r10.append(r13);
            r10.append(", countdownTime=");
            com.yy.hiyo.channel.base.bean.family.b r14 = this.b;
            if (r14 == null) goto L26;
            r12 = Integer.valueOf(r14.c());
        L26:
            r10.append(r12);
            m.b("VaultEntrancePresenter", r10.toString(), new Object[0]);
            com.yy.hiyo.channel.base.bean.family.b r15 = this.b;
            if (r15 != null) goto L29;
        L40:
            VaultEntrancePresenter.wf(this.a, r5.d());
            h r16 = VaultEntrancePresenter.sf(this.a);
            if (r16 == null) goto L43;
            r16.t0();
        L43:
            h r17 = VaultEntrancePresenter.sf(this.a);
            if (r17 == null) goto L46;
            r17.u0();
        L46:
            this.a.Df();
            return;
        L29:
            if (r15.e() == true) goto L40;
            if (this.b.c() <= 0) goto L36;
            h r18 = VaultEntrancePresenter.sf(this.a);
            if (r18 == null) goto L57;
            r18.B0(this.b.c());
            return;
        L57:
            return;
        L36:
            h r19 = VaultEntrancePresenter.sf(this.a);
            if (r19 == null) goto L39;
            r19.G0(this.b.f(), this.b.a());
        L39:
            VaultEntrancePresenter r20 = this.a;
            VaultEntrancePresenter.vf(r20, "blessing_bag_entry_show", j0.m(new Pair[]{o.a("pg_location", VaultEntrancePresenter.rf(r20))}));
            return;
        L22:
            r13 = null;
        L13:
            r4 = false;
            goto L14
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Boolean.FALSE);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Boolean.valueOf(r2.m()));
        }
    }

    public static final class d implements h.d {
        final /* synthetic */ VaultEntrancePresenter a;

        d(VaultEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.vault.h.d
        public void a() {
            h r0 = VaultEntrancePresenter.sf(this.a);
            if (r0 == null) goto L6;
            VaultEntrancePresenter r1 = this.a;
            int[] r2 = new int[2];
            r0.getLocationOnScreen(r2);
            r1.Zf(r2[1] + r0.getMeasuredHeight());
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.general.vault.h.d
        public void onAnimationEnd() {
            FamilyLuckyBagCanBeDividedTipsLayout r0 = this.a.Jf();
            if (r0 == null) goto L6;
            k.E(r0);
            return;
        }
    }

    static {
        u = new a(null);
    }

    public VaultEntrancePresenter() {
        this.m = kotlin.k.b(new VaultEntrancePresenter$mBinder$2(this));
        this.o = "2";
        this.q = true;
        this.s = "";
    }

    public static /* synthetic */ void Bf(VaultEntrancePresenter r0, boolean r1, FamilyNoticeType r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = FamilyNoticeType.None;
    L5:
        r0.Af(r1, r2);
    }

    private final void Cf() {
        if (this.r == false) goto L5;
        return;
    L5:
        this.r = true;
        f0 r0 = Gf();
        if (r0 == null) goto L9;
        r0.Sq(new VaultEntrancePresenter$gainLuckyBag$1(this));
        return;
    }

    private final String Ef() {
        if (Intrinsics.c(this.o, "2") == false) goto L6;
        return this.s;
    L6:
        return e();
    }

    private final void Ff(com.yy.hiyo.channel.base.bean.family.b r5) {
        com.yy.hiyo.channel.base.service.j r0 = this.t;
        if (r0 == null) goto L8;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        r1.t6(com.yy.appbase.account.b.n(), new b(this, r5));
        return;
    L9:
        return;
    }

    private final f0 Gf() {
        return (f0) ServiceManagerProxy.getService(f0.class);
    }

    private final void Hf(String r3) {
        if (r3 != null) goto L7;
        h r4 = this.i;
        if (r4 == null) goto L11;
        r4.v0();
        return;
    L11:
        return;
    L7:
        f0 r0 = Gf();
        if (r0 == null) goto L12;
        r0.yH(r3, new VaultEntrancePresenter$getFamilyVault$1(this));
        return;
    }

    private final com.yy.base.event.kvo.helper.a If() {
        return (com.yy.base.event.kvo.helper.a) this.m.getValue();
    }

    private final void Mf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(f0.class, new com.yy.hiyo.channel.plugins.general.vault.a(this));
        return;
    }

    private static final void Nf(final VaultEntrancePresenter r4, f0 r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L8;
        t<com.yy.hiyo.channel.base.bean.family.b> r0 = r5.l9();
        if (r0 == null) goto L8;
        r0.j(r4.mo770getLifeCycleOwner(), new com.yy.hiyo.channel.plugins.general.vault.c(r4));
    L8:
        if (Intrinsics.c(r4.o, "1") == true) goto L10;
        return;
    L10:
        if (r4.getChannel().E3().k0().getFuncCoffer() == true) goto L12;
        return;
    L12:
        if (r5 == null) goto L16;
        LiveData<com.yy.appbase.eventobserver.a<Boolean>> r1 = r5.yF();
        if (r1 == null) goto L16;
        r1.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new VaultEntrancePresenter$initObserve$1$2(r4)));
    L16:
        if (r5 == null) goto L20;
        r5.sM();
        return;
    }

    private static final void Of(VaultEntrancePresenter r1, com.yy.hiyo.channel.base.bean.family.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p = r2;
        r1.Ff(r2);
    }

    private final void Pf(Function1<? super Boolean, Unit> r4) {
        String r0 = Ef();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r4.invoke(Boolean.FALSE);
        return;
    L11:
        ((n) ServiceManagerProxy.getService(n.class)).H0(r0, new c(r4));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final boolean Qf(z r3) {
        if (1 == getChannel().R2().yf().mode) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r3.d(), e()) == true) goto L7;
        return true;
    }

    private static final void Rf(VaultEntrancePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isDestroyed() == true) goto L12;
        r2.Ff(r2.p);
        if (Intrinsics.c(r2.o, "1") == true) goto L7;
        return;
    L7:
        if (r2.getChannel().E3().k0().getFuncCoffer() == false) goto L14;
        f0 r3 = r2.Gf();
        if (r3 == null) goto L15;
        r3.sM();
        return;
    L15:
        return;
    L14:
        return;
    }

    public static /* synthetic */ void Tf(VaultEntrancePresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.Sf(r1);
    }

    private final void Uf(String r3, Map<String, String> r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", r3);
        if (r4 == null) goto L8;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Map.Entry<String, String> r0 = r6.next();
        r5.p(r0.getKey(), r0.getValue());
    L8:
        i.O(r5);
    }

    private final void ag(com.yy.hiyo.channel.base.bean.family.c r5) {
        if (ef() != null) goto L6;
        m.d("VaultEntrancePresenter", "showLuckyBagResult window null", new Object[0]);
        return;
    L6:
        boolean r0 = true;
        if (r5 == null) goto L13;
        List<Prize> r2 = r5.b();
        if (r2 == null) goto L13;
        if ((!r2.isEmpty()) != true) goto L13;
    L14:
        if (r0 == true) goto L18;
        String r6 = x0.k(R.string.channel_gain_lucky_bag_failed_tips);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.chann…in_lucky_bag_failed_tips)");
        cg(this, r6, 0, 2, null);
        return;
    L18:
        if (this.k != null) goto L20;
        this.k = new GetLuckyBagResultLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13, -1);
        ef().getExtLayer().addView(this.k, r1);
    L20:
        Prize r7 = r5.b().get(0);
        GetLuckyBagResultLayout r3 = this.k;
        if (r3 == null) goto L24;
        String r4 = r7.icon;
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.ICON);
        r3.z3(r4, r7.name + " x " + r7.count);
        return;
    L24:
        return;
    L13:
        r0 = false;
        goto L14
    }

    private final void bg(String r4, int r5) {
        if (ef() != null) goto L7;
        m.d("VaultEntrancePresenter", "showToast window null", new Object[0]);
        return;
    L7:
        if (this.j != null) goto L9;
        this.j = new FamilyLuckyBagToastLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(13, -1);
        ef().getExtLayer().addView(this.j, r0);
    L9:
        FamilyLuckyBagToastLayout r1 = this.j;
        if (r1 == null) goto L13;
        r1.u(r4, r5);
        return;
    }

    static /* synthetic */ void cg(VaultEntrancePresenter r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.bg(r1, r2);
    }

    public static /* synthetic */ void jf(VaultEntrancePresenter r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        Of(r0, r1);
    }

    public static /* synthetic */ void kf(VaultEntrancePresenter r0) {
        Rf(r0);
    }

    public static /* synthetic */ void lf(VaultEntrancePresenter r0, f0 r1) {
        Nf(r0, r1);
    }

    public static final /* synthetic */ void mf(VaultEntrancePresenter r0) {
        r0.Cf();
    }

    public static final /* synthetic */ String nf(VaultEntrancePresenter r0) {
        return r0.Ef();
    }

    public static final /* synthetic */ void pf(VaultEntrancePresenter r0, String r1) {
        r0.Hf(r1);
    }

    public static final /* synthetic */ String qf(VaultEntrancePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ String rf(VaultEntrancePresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ h sf(VaultEntrancePresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void tf(VaultEntrancePresenter r0, Function1 r1) {
        r0.Pf(r1);
    }

    public static final /* synthetic */ boolean uf(VaultEntrancePresenter r0, z r1) {
        return r0.Qf(r1);
    }

    public static final /* synthetic */ void vf(VaultEntrancePresenter r0, String r1, Map r2) {
        r0.Uf(r1, r2);
    }

    public static final /* synthetic */ void wf(VaultEntrancePresenter r0, String r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void xf(VaultEntrancePresenter r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void yf(VaultEntrancePresenter r0, com.yy.hiyo.channel.base.bean.family.c r1) {
        r0.ag(r1);
    }

    public static final /* synthetic */ void zf(VaultEntrancePresenter r0, String r1, int r2) {
        r0.bg(r1, r2);
    }

    public final void Af(boolean r2, @NotNull FamilyNoticeType r3) {
        Intrinsics.checkNotNullParameter(r3, "noticeType");
        this.q = r2;
        h r0 = this.i;
        if (r0 == null) goto L5;
        r0.r0(r2);
    L5:
        if (r2 == true) goto L7;
        h r4 = this.i;
        if (r4 == null) goto L15;
        r4.K0();
    L15:
        FamilyLuckyBagCanBeDividedTipsLayout r5 = this.l;
        if (r5 == null) goto L21;
        k.E(r5);
        return;
    L21:
        return;
    L7:
        if (r3 != FamilyNoticeType.LuckyBagCanBeDivided) goto L9;
        Yf();
    L9:
        h r6 = this.i;
        if (r6 == null) goto L19;
        r6.L0();
        return;
    }

    public final void Df() {
        f0 r0 = Gf();
        if (r0 == null) goto L6;
        r0.xv(new VaultEntrancePresenter$getFamilyConfig$1(this));
        return;
    }

    @Nullable
    public final FamilyLuckyBagCanBeDividedTipsLayout Jf() {
        return this.l;
    }

    @Nullable
    public final Function0<Unit> Kf() {
        return this.h;
    }

    @Nullable
    public final View Lf() {
        return this.i;
    }

    public final void Sf(final boolean r2) {
        Pf(new VaultEntrancePresenter$openVaultWebView$1(this, r2));
    }

    public final void Vf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "fid");
        this.s = r2;
    }

    public final void Wf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.o = r2;
    }

    public final void Xf(@Nullable Function0<Unit> r1) {
        this.h = r1;
    }

    public final void Yf() {
        h r0 = this.i;
        if (r0 == null) goto L6;
        r0.E0();
        return;
    }

    public final void Zf(int r3) {
        if (ef() != null) goto L6;
        return;
    L6:
        if (this.l != null) goto L8;
        this.l = new FamilyLuckyBagCanBeDividedTipsLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.topMargin = r3;
        r0.addRule(11, -1);
        ef().getExtLayer().addView(this.l, r0);
    L8:
        FamilyLuckyBagCanBeDividedTipsLayout r4 = this.l;
        if (r4 == null) goto L12;
        k.Y(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        If().a();
        FamilyLuckyBagToastLayout r0 = this.j;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        h r1 = this.i;
        if (r1 == null) goto L9;
        r1.x0();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        m.l("VaultEntrancePresenter", r3 + " onMyRoleChanged " + r4, new Object[0]);
        u.r(new com.yy.hiyo.channel.plugins.general.vault.b(this), 1500);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        final h r0 = new h(r1);
        ((YYPlaceHolderView) r4).c(r0);
        r0.w0();
        r0.setOnGainLuckBagClick(new VaultEntrancePresenter$setContainer$1$1(this));
        r0.setOnVaultClick(new VaultEntrancePresenter$setContainer$1$2(this, r0));
        r0.v0();
        r0.u0();
        r0.setMScanListener(new d(this));
        this.i = r0;
        m.l("VaultEntrancePresenter", "The channel id = " + getChannel(), new Object[0]);
        this.t = ((l) ServiceManagerProxy.getService(l.class)).tm(e());
        Mf();
        h r5 = this.i;
        if (r5 == null) goto L9;
        r5.setFrom(this.o);
        return;
    }
}
