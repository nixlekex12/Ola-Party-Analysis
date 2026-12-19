package com.yy.hiyo.channel.component.channellist.ui;

import android.text.Html;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.channellist.DrawerContext;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.ihago.money.api.anchorlevel.GetIncomeNoticeConfigReq;
import net.ihago.money.api.anchorlevel.GetIncomeNoticeConfigRes;
import net.ihago.money.api.anchorlevel.IncomeNoticeInfo;
import net.ihago.money.api.anchorlevel.StatType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class BeanTipsViewModel extends BasePresenter<DrawerContext> {

    @NotNull
    private CharSequence a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Pair<Boolean, CharSequence>> b;

    @Nullable
    private Function1<? super Boolean, Unit> c;

    @NotNull
    private final PartyDataModel d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<IncomeNoticeInfo> g;

    private static final class a {
        private int a;

        @Nullable
        private IncomeNoticeInfo b;

        public a() {
            this.a = Integer.MIN_VALUE;
        }

        @Nullable
        public final IncomeNoticeInfo a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public final void c(@Nullable IncomeNoticeInfo r1) {
            this.b = r1;
        }

        public final void d(int r1) {
            this.a = r1;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetIncomeNoticeConfigRes> {
        final /* synthetic */ BeanTipsViewModel g;

        b(BeanTipsViewModel r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetIncomeNoticeConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetIncomeNoticeConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetIncomeNoticeConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L6;
            BeanTipsViewModel.cf(this.g).q(r2.info);
            return;
        }
    }

    public BeanTipsViewModel() {
        this.a = "";
        this.b = new com.yy.appbase.safelivedata.a();
        this.d = new PartyDataModel();
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(BeanTipsViewModel r0, a r1) {
        hf(r0, r1);
    }

    public static /* synthetic */ void Ye(Function1 r0, Object r1) {
        ff(r0, r1);
    }

    public static /* synthetic */ void Ze(Function1 r0, Object r1) {
        gf(r0, r1);
    }

    public static final /* synthetic */ void af(BeanTipsViewModel r0, int r1, int r2, IncomeNoticeInfo r3) {
        r0.jf(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a bf(BeanTipsViewModel r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a cf(BeanTipsViewModel r0) {
        return r0.g;
    }

    private final void ef() {
        final androidx.lifecycle.r r0 = new androidx.lifecycle.r();
        final a r1 = new a();
        final Ref$BooleanRef r2 = new Ref$BooleanRef();
        final Ref$BooleanRef r3 = new Ref$BooleanRef();
        com.yy.appbase.safelivedata.a<Integer> r4 = this.f;
        final Function1<Integer, Unit> r5 = new BeanTipsViewModel$combine$1(r2, r1, r3, r0);
        r0.r(r4, new com.yy.hiyo.channel.component.channellist.ui.a(r5));
        LiveData<IncomeNoticeInfo> r6 = m753if();
        final Function1<IncomeNoticeInfo, Unit> r7 = new BeanTipsViewModel$combine$2(r3, r1, r2, r0);
        r0.r(r6, new com.yy.hiyo.channel.component.channellist.ui.b(r7));
        r0.j(mo770getLifeCycleOwner(), new c(this));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void fetchTodayData() {
        this.d.a(StatType.StatTypeAll, getMvpContext().g(), new AnonymousClass1(this));
    }

    private static final void ff(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void gf(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void hf(final BeanTipsViewModel r2, final a r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        new PartyDataModel().f(new BeanTipsViewModel$combine$3$1(r3, r2));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final LiveData<IncomeNoticeInfo> m753if() {
        if (this.g.f() != null) goto L6;
        GetIncomeNoticeConfigReq r0 = new GetIncomeNoticeConfigReq.Builder().sequence(Long.valueOf(System.nanoTime())).build();
        com.yy.hiyo.proto.r.o().H(r0, new b(this, "FTVoiceRoom.Drawer.BeanTips.GetIncomeNoticeConfig"));
    L6:
        return this.g;
    }

    private final void jf(int r8, int r9, IncomeNoticeInfo r10) {
        boolean r0 = true;
        if (r9 <= 0) goto L7;
        float r3 = 100;
        if (pf(r8, r9) < (r10.beanIncreaseRatio.floatValue() * r3)) goto L7;
        StringBuilder r2 = new StringBuilder();
        r2.append((int) (r10.beanIncreaseRatio.floatValue() * r3));
        r2.append('%');
        CharSequence r11 = x0.l(R.string.short_tips_drawer_bean_rise, new Object[]{r2.toString()});
        Intrinsics.checkNotNullExpressionValue(r11, "{\n                useStr…toInt()}%\")\n            }");
        boolean r12 = true;
    L25:
        if (r11.length() <= 0) goto L27;
        boolean r13 = true;
    L28:
        if (r13 == true) goto L30;
        return;
    L30:
        if (Intrinsics.c(r11, this.a) == false) goto L32;
        return;
    L32:
        if (r11.length() > 0) goto L35;
        r0 = false;
    L35:
        if (r0 == false) goto L37;
        this.a = r11;
        qf(r11);
    L37:
        lf().n(new Pair(Boolean.valueOf(r12), r11));
        return;
    L27:
        r13 = false;
    L7:
        long r14 = r8;
        Long r4 = r10.beanExchangeDiamondMin;
        Intrinsics.checkNotNullExpressionValue(r4, "config.beanExchangeDiamondMin");
        if (r14 < r4.longValue()) goto L15;
        Long r5 = r10.beanExchangeDiamondMax;
        Intrinsics.checkNotNullExpressionValue(r5, "config.beanExchangeDiamondMax");
        if (r14 > r5.longValue()) goto L15;
        com.yy.hiyo.channel.cbase.e r6 = com.yy.hiyo.channel.cbase.e.b;
        if (r6.getBoolean(com.yy.appbase.account.b.n() + "_diamond_tips_showed", false) == true) goto L15;
        r6.putBoolean(com.yy.appbase.account.b.n() + "_diamond_tips_showed", true);
        r11 = Html.fromHtml(x0.l(R.string.short_tips_drawer_diamond_exchange, new Object[]{r10.beanExchangeDiamond}));
        String r15 = "{\n                Channe…geDiamond))\n            }";
    L14:
        Intrinsics.checkNotNullExpressionValue(r11, r15);
    L23:
        r12 = false;
    L15:
        Long r7 = r10.beanExchangeMoneyMin;
        Intrinsics.checkNotNullExpressionValue(r7, "config.beanExchangeMoneyMin");
        if (r14 < r7.longValue()) goto L22;
        Long r16 = r10.beanExchangeMoneyMax;
        Intrinsics.checkNotNullExpressionValue(r16, "config.beanExchangeMoneyMax");
        if (r14 > r16.longValue()) goto L22;
        com.yy.hiyo.channel.cbase.e r17 = com.yy.hiyo.channel.cbase.e.b;
        if (r17.getBoolean(com.yy.appbase.account.b.n() + "_money_tips_showed", false) == true) goto L22;
        r17.putBoolean(com.yy.appbase.account.b.n() + "_money_tips_showed", true);
        r11 = Html.fromHtml(x0.l(R.string.short_tips_drawer_money_exchange, new Object[]{r10.beanExchangeMoney, r10.exchangeMoney}));
        r15 = "{\n                Channe…angeMoney))\n            }";
    L22:
        r11 = "";
        goto L23
    }

    private final CharSequence mf() {
        int r1 = (int) (System.currentTimeMillis() / com.yy.base.utils.m.a);
        String r0 = com.yy.hiyo.channel.cbase.e.b.getString("drawer_bean_tips_" + com.yy.appbase.account.b.n(), "");
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (kotlin.text.h.P(r0, String.valueOf(r1), false, 2, null) == false) goto L9;
        StringBuilder r2 = new StringBuilder();
        r2.append(r1);
        r2.append('#');
        String r3 = r0.substring(r2.toString().length());
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).substring(startIndex)");
        return r3;
    L9:
        return "";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onDrawerClosed() {
        df();
        Function1<Boolean, Unit> r0 = kf();
        if (r0 == null) goto L6;
        r0.invoke(Boolean.FALSE);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onDrawerOpen() {
        Function1<Boolean, Unit> r0 = kf();
        if (r0 == null) goto L6;
        r0.invoke(Boolean.TRUE);
        return;
    }

    private final int pf(int r2, int r3) {
        if (r3 > 0) goto L6;
        return 100;
    L6:
        return (int) (((r2 - r3) / r3) * 100);
    }

    private final void qf(CharSequence r5) {
        int r1 = (int) (System.currentTimeMillis() / com.yy.base.utils.m.a);
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        r0.append('#');
        r0.append(r5);
        String r6 = r0.toString();
        com.yy.hiyo.channel.cbase.e.b.putString("drawer_bean_tips_" + com.yy.appbase.account.b.n(), r6);
    }

    public void df() {
        lf().q(new Pair(Boolean.FALSE, ""));
    }

    @Nullable
    public Function1<Boolean, Unit> kf() {
        return this.c;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Pair<Boolean, CharSequence>> lf() {
        return this.b;
    }

    public void nf(@NotNull DrawerContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        this.a = mf();
        ef();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        nf((DrawerContext) r1);
    }
}
