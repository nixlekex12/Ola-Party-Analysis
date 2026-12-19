package com.yy.hiyo.wallet.base.pay.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.proto.f;
import com.yy.hiyo.proto.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BalanceKvoInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_ad_amount")
    private long adAmount;

    @KvoFieldAnnotation(name = "kvo_bean_amount")
    private long beanAmount;

    @NotNull
    private final com.yy.hiyo.wallet.base.pay.a callback;

    @KvoFieldAnnotation(name = "kvo_coupon_list")
    @Nullable
    private List<? extends CouponBean> couponList;

    @KvoFieldAnnotation(name = "kvo_crystal_amount")
    private long crystalAmount;

    @KvoFieldAnnotation(name = "kvo_diamond_amount")
    private long diamondAmount;

    @KvoFieldAnnotation(name = "kvo_period_diamond_amount")
    @Nullable
    private PeriodBalanceInfo diamondPeriodInfo;

    @KvoFieldAnnotation(name = "kvo_game_amount")
    private long gameAmount;

    @KvoFieldAnnotation(name = "kvo_super_bean_amount")
    @Nullable
    private SuperBeanInfo superBeanInfo;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.pay.callback.a<BalanceResponse> {
        final /* synthetic */ n<BalanceResponse> a;

        b(n<BalanceResponse> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(BalanceResponse r1) {
            d(r1);
        }

        public void d(@Nullable BalanceResponse r2) {
            Function1<BalanceResponse, Unit> r0 = this.a.c();
            if (r0 == null) goto L6;
            r0.invoke(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r5, @Nullable String r6) {
            kotlin.jvm.functions.n<BalanceResponse, Long, String, Unit> r0 = this.a.b().b();
            if (r0 == null) goto L9;
            Long r7 = Long.valueOf(r5);
            if (r6 != null) goto L7;
            r6 = "";
        L7:
            r0.invoke(null, r7, r6);
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public BalanceKvoInfo(@NotNull com.yy.hiyo.wallet.base.pay.a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.callback = r3;
        this.diamondAmount = Long.MIN_VALUE;
        this.adAmount = Long.MIN_VALUE;
        this.crystalAmount = Long.MIN_VALUE;
        this.beanAmount = Long.MIN_VALUE;
        this.gameAmount = Long.MIN_VALUE;
    }

    @NotNull
    public final f<BalanceResponse> forceReq() {
        n r0 = new n();
        this.callback.a(new b(r0));
        return r0;
    }

    public final long getAdAmount() {
        return this.adAmount;
    }

    public final long getBeanAmount() {
        return this.beanAmount;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.pay.a getCallback() {
        return this.callback;
    }

    @Nullable
    public final List<CouponBean> getCouponList() {
        return this.couponList;
    }

    public final long getCrystalAmount() {
        return this.crystalAmount;
    }

    public final long getDiamondAmount() {
        return this.diamondAmount;
    }

    @Nullable
    public final PeriodBalanceInfo getDiamondPeriodInfo() {
        return this.diamondPeriodInfo;
    }

    public final long getGameAmount() {
        return this.gameAmount;
    }

    @Nullable
    public final SuperBeanInfo getSuperBeanInfo() {
        return this.superBeanInfo;
    }

    public final void reset() {
        setCrystalAmount(0);
        setGameAmount(0);
        setDiamondAmount(0);
        setAdAmount(0);
        setBeanAmount(0);
    }

    public final void setAdAmount(long r1) {
        setValue("kvo_ad_amount", Long.valueOf(r1));
    }

    public final void setBeanAmount(long r1) {
        setValue("kvo_bean_amount", Long.valueOf(r1));
    }

    public final void setCouponList(@Nullable List<? extends CouponBean> r2) {
        setValue("kvo_coupon_list", r2);
    }

    public final void setCrystalAmount(long r1) {
        setValue("kvo_crystal_amount", Long.valueOf(r1));
    }

    public final void setDiamondAmount(long r1) {
        setValue("kvo_diamond_amount", Long.valueOf(r1));
    }

    public final void setDiamondPeriodInfo(@Nullable PeriodBalanceInfo r2) {
        setValue("kvo_period_diamond_amount", r2);
    }

    public final void setGameAmount(long r1) {
        setValue("kvo_game_amount", Long.valueOf(r1));
    }

    public final void setSuperBeanInfo(@Nullable SuperBeanInfo r2) {
        setValue("kvo_super_bean_amount", r2);
    }
}
