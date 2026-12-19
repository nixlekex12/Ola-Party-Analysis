package com.yy.hiyo.me.drawer.wallet;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ViewSwitcher;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.home.base.widget.DrawerOptionView;
import com.yy.hiyo.me.drawer.n;
import com.yy.hiyo.me.drawer.p;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.BannerLocation;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class WalletEntry {

    @NotNull
    public static final a k = null;

    @NotNull
    private final n a;

    @NotNull
    private final p b;
    private boolean c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private com.yy.appbase.widget.d e;

    @Nullable
    private ViewSwitcher f;

    @Nullable
    private ViewSwitcher.ViewFactory g;

    @Nullable
    private ActivityBannerInfo h;

    @NotNull
    private final c i;

    @NotNull
    private final Runnable j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<GetActivityBannerInfoRsp, Unit> {
        final /* synthetic */ WalletEntry a;

        b(WalletEntry r1) {
            this.a = r1;
        }

        public void a(@Nullable GetActivityBannerInfoRsp r5) {
            WalletEntry r0 = this.a;
            ActivityBannerInfo r1 = null;
            if (r5 == null) goto L5;
            ActivityBannerInfo r2 = r5.info;
        L7:
            if (WalletEntry.e(r0, r2) == false) goto L12;
            m.l("WalletModel", "getWalletBannerInfo success", new Object[0]);
            WalletEntry r3 = this.a;
            if (r5 == null) goto L11;
            r1 = r5.info;
        L11:
            WalletEntry.g(r3, r1);
            WalletEntry.h(this.a, r5);
            return;
        L12:
            m.l("WalletModel", "getWalletBannerInfo empty， request balance", new Object[0]);
            WalletEntry.g(this.a, null);
            WalletEntry.h(this.a, null);
            WalletEntry.f(this.a);
            return;
        L5:
            r2 = null;
            goto L7
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GetActivityBannerInfoRsp r1) {
            a(r1);
            return Unit.a;
        }
    }

    public static final class c implements Function2<View, Integer, Unit> {
        final /* synthetic */ WalletEntry a;

        c(WalletEntry r1) {
            this.a = r1;
        }

        public void a(@NotNull View r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "view");
            WalletEntry.d(this.a).Mn();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View r1, Integer r2) {
            a(r1, r2.intValue());
            return Unit.a;
        }
    }

    public static final class d implements com.yy.appbase.common.c {
        final /* synthetic */ WalletEntry a;

        d(WalletEntry r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            WalletEntry.f(this.a);
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public e(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.wallet.base.m.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        k = new a(null);
    }

    public WalletEntry(@NotNull n r2, @NotNull p r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        this.a = r2;
        this.b = r3;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.i = new c(this);
        ServiceManagerProxy.b(new e(new AnonymousClass1(this)));
        this.j = new f(this);
    }

    public static /* synthetic */ void a(WalletEntry r0) {
        u(r0);
    }

    public static /* synthetic */ View b(Context r0, WalletEntry r1) {
        return k(r0, r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a c(WalletEntry r0) {
        return r0.d;
    }

    public static final /* synthetic */ p d(WalletEntry r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean e(WalletEntry r0, ActivityBannerInfo r1) {
        return r0.m(r1);
    }

    public static final /* synthetic */ void f(WalletEntry r0) {
        r0.r();
    }

    public static final /* synthetic */ void g(WalletEntry r0, ActivityBannerInfo r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void h(WalletEntry r0, GetActivityBannerInfoRsp r1) {
        r0.t(r1);
    }

    private final void i() {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.f, com.yy.appbase.abtest.newab.d.m.getTest()) == false) goto L5;
        l();
        return;
    L5:
        this.a.setRightActivityHide(R.id.drawer_wallet);
        r();
    }

    private final void j(final Context r2) {
        if (this.g == null) goto L5;
        return;
    L5:
        ViewSwitcher.ViewFactory r0 = new com.yy.hiyo.me.drawer.wallet.e(r2, this);
        this.g = r0;
        ViewSwitcher r3 = this.f;
        if (r3 == null) goto L9;
        r3.setFactory(r0);
        return;
    }

    private static final View k(Context r2, WalletEntry r3) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MeDrawerListWalletBalanceLayout r0 = new MeDrawerListWalletBalanceLayout(r2);
        r0.setMBtnClickCallback(r3.i);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return r0;
    }

    private final void l() {
        b r0 = new b(this);
        com.yy.hiyo.wallet.base.e r1 = (com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class);
        if (r1 != null) goto L5;
        m.l("WalletModel", "get IActivityService null", new Object[0]);
        r();
        return;
    L5:
        r1.au(BannerLocation.OutsideWallet.getValue(), true, true, r0);
    }

    private final boolean m(ActivityBannerInfo r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        Integer r1 = r4.countdown_remain_seconds;
        Intrinsics.checkNotNullExpressionValue(r1, "info.countdown_remain_seconds");
        if (r1.intValue() <= 0) goto L8;
    L11:
        return true;
    L8:
        if (TextUtils.isEmpty(r4.pic_url) == false) goto L11;
        if (TextUtils.isEmpty(r4.title) == false) goto L11;
        return false;
    }

    private final void n() {
        com.yy.hiyo.me.drawer.e r0 = this.a.eb(R.id.drawer_wallet);
        if (r0 == null) goto L32;
        DrawerOptionView r1 = r0.a();
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.f != null) goto L10;
        ViewSwitcher r2 = new ViewSwitcher(r1.getContext());
        this.f = r2;
        r1.u3(r2);
    L10:
        ViewSwitcher r3 = this.f;
        if (r3 == null) goto L13;
        k.Y(r3);
    L13:
        Context r4 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.context");
        j(r4);
        ViewSwitcher r5 = this.f;
        Animation r6 = null;
        if (r5 == null) goto L16;
        Animation r7 = r5.getInAnimation();
    L17:
        if (r7 != null) goto L22;
        ViewSwitcher r8 = this.f;
        if (r8 == null) goto L22;
        r8.setInAnimation(AnimationUtils.loadAnimation(r1.getContext(), R.anim.slide_in_bottom));
    L22:
        ViewSwitcher r9 = this.f;
        if (r9 == null) goto L25;
        r6 = r9.getOutAnimation();
    L25:
        if (r6 != null) goto L30;
        ViewSwitcher r10 = this.f;
        if (r10 == null) goto L30;
        r10.setOutAnimation(AnimationUtils.loadAnimation(r1.getContext(), R.anim.slide_out_top));
    L30:
        s();
        return;
    L16:
        r7 = null;
        goto L17
    }

    private final void r() {
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
        com.yy.hiyo.wallet.base.b.a.a((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class), false, 1, null);
    }

    private final void s() {
        ViewSwitcher r0 = this.f;
        MeDrawerListWalletBalanceLayout r1 = null;
        if (r0 == null) goto L5;
        View r2 = r0.getCurrentView();
    L7:
        if ((r2 instanceof MeDrawerListWalletBalanceLayout) == false) goto L9;
        r1 = (MeDrawerListWalletBalanceLayout) r2;
    L9:
        if (r1 != null) goto L11;
        return;
    L11:
        BalanceKvoInfo r3 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf();
        com.yy.hiyo.me.drawer.wallet.d r4 = new com.yy.hiyo.me.drawer.wallet.d(r3.getDiamondAmount(), r3.getCouponList());
        ViewSwitcher r5 = this.f;
        boolean r6 = true;
        if (r5 != null) goto L14;
    L16:
        boolean r7 = false;
    L17:
        r1.C(r4, !r7);
        List<CouponBean> r8 = r4.b();
        if (r8 != null) goto L20;
    L23:
        boolean r9 = true;
    L24:
        if (r9 == false) goto L38;
        ViewSwitcher r10 = this.f;
        if (r10 != null) goto L28;
    L30:
        r6 = false;
    L31:
        if (r6 == true) goto L41;
        ViewSwitcher r11 = this.f;
        if (r11 == null) goto L42;
        r11.setDisplayedChild(0);
        return;
    L42:
        return;
    L41:
        return;
    L28:
        if (r10.getDisplayedChild() != 0) goto L30;
    L38:
        if (this.c == false) goto L43;
        u.Z(this.j);
        u.X(this.j, 1600);
        return;
    L43:
        return;
    L20:
        if (r8.isEmpty() == true) goto L23;
        r9 = false;
        goto L24
    L14:
        if (r5.getDisplayedChild() != 0) goto L16;
        r7 = true;
        goto L17
    L5:
        r2 = null;
        goto L7
    }

    private final void t(GetActivityBannerInfoRsp r3) {
        this.a.p6(r3, new d(this));
    }

    private static final void u(WalletEntry r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewSwitcher r0 = r1.f;
        if (r0 == null) goto L5;
        r0.showNext();
    L5:
        r1.s();
    }

    private final void v() {
        n();
    }

    public final void o() {
        v();
    }

    public final void p() {
        this.c = false;
        com.yy.appbase.widget.d r0 = this.e;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        com.yy.hiyo.me.drawer.e r1 = this.a.eb(R.id.drawer_wallet);
        if (r1 == null) goto L11;
        DrawerOptionView r2 = r1.a();
        if (r2 == null) goto L12;
        r2.y3();
        return;
    L12:
        return;
    }

    public final void q() {
        this.c = true;
        i();
        com.yy.hiyo.me.drawer.e r0 = this.a.eb(R.id.drawer_wallet);
        if (r0 == null) goto L8;
        DrawerOptionView r1 = r0.a();
        if (r1 == null) goto L9;
        r1.z3();
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_diamond_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        v();
    }

    @KvoMethodAnnotation(name = "kvo_coupon_list", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateCouponList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        v();
    }
}
