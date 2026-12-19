package com.duowan.hiyo.dress.innner.business.mall.detail;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.duowan.hiyo.dress.base.e;
import com.duowan.hiyo.dress.databinding.l1;
import com.duowan.hiyo.dress.innner.business.mall.detail.banner.MallProductBannerAdapter;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroView;
import com.duowan.hiyo.dress.innner.business.mall.detail.validtime.DetailMountValidTime;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.page.DressPage;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.o0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.viewpager.YYViewPager;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.dressup.BannerItem;
import net.ihago.money.api.dressup.DataReport;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallProductInfoPanel extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final MallItem a;

    @Nullable
    private final DressPage b;

    @NotNull
    private final ItemUiState c;
    private final int d;

    @NotNull
    private final l1 f;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.mall.widget.a g;

    @Nullable
    private Runnable h;
    private int i;

    @Nullable
    private MallProductBannerAdapter j;
    private long k;

    @Nullable
    private e l;

    @NotNull
    private final j m;

    @Nullable
    private h n;

    @NotNull
    private final j o;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ DressMallProductInfoPanel a;

        a(DressMallProductInfoPanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            DressMallProductInfoPanel.L(this.a, r2);
            DressMallProductInfoPanel.F(this.a, r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements e {
        final /* synthetic */ DressMallProductInfoPanel a;

        b(DressMallProductInfoPanel r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.base.e
        public void a(long r1) {
        }

        @Override // com.duowan.hiyo.dress.base.e
        public void b(boolean r8, @NotNull List<DressItem> r9) {
            Intrinsics.checkNotNullParameter(r9, "list");
            DressMallProductInfoPanel r0 = this.a;
            Iterator<T> r10 = r9.iterator();
        L4:
            if (r10.hasNext() == false) goto L20;
            DressItem r1 = (DressItem) r10.next();
            Long r2 = r1.id;
            long r3 = r0.e0().getKey().b();
            if (r2 == null) goto L4;
            if (r2.longValue() != r3) goto L4;
            Integer r4 = r1.category;
            int r5 = r0.e0().getKey().a();
            if (r4 == null) goto L4;
            if (r4.intValue() != r5) goto L4;
            long r6 = DressMallProductInfoPanel.v(r0);
            if (r8 == false) goto L18;
            long r7 = r6 + 1;
        L19:
            DressMallProductInfoPanel.I(r0, r7);
            r0.e0().setCollected(r8);
            DressMallProductInfoPanel.R(r0, r0.e0());
            DressMallProductInfoPanel.P(r0);
            goto L4
        L18:
            r7 = r6 - 1;
            goto L19
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ DressMallProductInfoPanel a;

        public c(DressMallProductInfoPanel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((com.duowan.hiyo.dress.innner.business.send.services.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.send.services.b.class)).Kf(DressMallProductInfoPanel.C(this.a), DressMallProductInfoPanel$send$1$1.INSTANCE);
        }
    }

    public static final class d extends o0 {
        final /* synthetic */ DressMallProductInfoPanel a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        d(DressMallProductInfoPanel r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.o0, com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            DressMallProductInfoPanel.K(this.a, null);
            this.b.invoke(Boolean.FALSE);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            DressMallProductInfoPanel.K(this.a, null);
            this.b.invoke(Boolean.TRUE);
        }
    }

    public DressMallProductInfoPanel(@NotNull Context r3, @NotNull MallItem r4, @Nullable DressPage r5, @NotNull ItemUiState r6, int r7) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "mallItem");
        Intrinsics.checkNotNullParameter(r6, "itemUiState");
        super(r3, R.style.normal_yydialog);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        LayoutInflater r8 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        l1 r9 = l1.c(r8);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(context, …ductInfoBinding::inflate)");
        this.f = r9;
        this.m = k.b(new DressMallProductInfoPanel$shopCartData$2(this));
        this.o = k.b(new DressMallProductInfoPanel$kvoBinder$2(this));
        setContentView(r9.b());
        Window r10 = getWindow();
        if (r10 == null) goto L10;
        WindowManager.LayoutParams r11 = r10.getAttributes();
    L11:
        if (r11 == null) goto L13;
        r11.gravity = 80;
        r11.width = -1;
        r11.height = -2;
        r11.dimAmount = 0.5f;
    L13:
        if (r10 == null) goto L15;
        r10.setAttributes(r11);
        r10.getDecorView().setPadding(0, 0, 0, 0);
        r10.setWindowAnimations(R.style.bottom_dialog_anim);
    L15:
        YYTextView r12 = r9.w;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.tvBtnBuy");
        com.yy.weight.extensions.k.S(r12);
        YYTextView r13 = r9.o;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.productInfoTitleTv");
        com.yy.weight.extensions.k.S(r13);
        YYTextView r14 = r9.t;
        Intrinsics.checkNotNullExpressionValue(r14, "vb.productNameTv");
        com.yy.weight.extensions.k.S(r14);
        YYTextView r15 = r9.s;
        Intrinsics.checkNotNullExpressionValue(r15, "vb.productLimitTimeTv");
        com.yy.weight.extensions.k.T(r15);
        r9.z.addOnPageChangeListener(new a(this));
        YYImageView r16 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r16, "vb.collectBtn");
        tv.athena.util.infix.a.a(r16, new AnonymousClass2(this));
        this.c.setOpenAutoRenewal(true);
        Y();
        i0();
        j0();
        return;
    L10:
        r11 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r17 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r9 = l1.c(r17);
        goto L7
    }

    public static final /* synthetic */ DressPage B(DressMallProductInfoPanel r0) {
        return r0.b;
    }

    public static final /* synthetic */ ShoppingCartData C(DressMallProductInfoPanel r0) {
        return r0.f0();
    }

    public static final /* synthetic */ l1 D(DressMallProductInfoPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ void E(DressMallProductInfoPanel r0, BannerItem r1) {
        r0.h0(r1);
    }

    public static final /* synthetic */ void F(DressMallProductInfoPanel r0, int r1) {
        r0.l0(r1);
    }

    public static final /* synthetic */ void H(DressMallProductInfoPanel r0) {
        r0.n0();
    }

    public static final /* synthetic */ void I(DressMallProductInfoPanel r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void K(DressMallProductInfoPanel r0, h r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void L(DressMallProductInfoPanel r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void N(DressMallProductInfoPanel r0, Function1 r1) {
        r0.q0(r1);
    }

    public static final /* synthetic */ void P(DressMallProductInfoPanel r0) {
        r0.s0();
    }

    public static final /* synthetic */ void R(DressMallProductInfoPanel r0, MallItem r1) {
        r0.t0(r1);
    }

    private final void S() {
        Runnable r0 = new com.duowan.hiyo.dress.innner.business.mall.detail.a(this);
        this.h = r0;
        u.X(r0, 8000);
    }

    private static final void T(DressMallProductInfoPanel r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        PagerAdapter r0 = r3.f.z.getAdapter();
        if (r0 == null) goto L5;
        int r1 = r0.getCount();
    L7:
        if (r1 <= 1) goto L14;
        int r2 = r3.i;
        if (r1 <= r2) goto L15;
        int r4 = (r2 + 1) % r1;
        r3.f.z.setCurrentItem(r4, true);
        Runnable r5 = r3.h;
        if (r5 == null) goto L16;
        u.X(r5, 8000);
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r1 = 0;
        goto L7
    }

    private final void U() {
        d0().d(this.c);
    }

    private final void V() {
        com.duowan.hiyo.dress.innner.service.pay.a r1 = (com.duowan.hiyo.dress.innner.service.pay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.pay.a.class);
        dismiss();
        DressPage r0 = this.b;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        com.duowan.hiyo.dress.base.bean.e r2 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        DataReport r3 = new DataReport.Builder().gid(r2.b()).room_id(r2.a()).build();
        ShoppingCartData r4 = f0();
        Intrinsics.e(r4);
        Intrinsics.checkNotNullExpressionValue(r3, "dataReport");
        r1.r7(r4, r3, new DressMallProductInfoPanel$buy$1(this), new DressMallProductInfoPanel$buy$2(this), new DressMallProductInfoPanel$buy$3(this));
    }

    private final boolean W(List<BannerItem> r8) {
        ArrayList r0 = new ArrayList();
        if (r8 == null) goto L12;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L12;
        BannerItem r1 = (BannerItem) r9.next();
        long r2 = c0();
        Long r4 = r1.begin_ts;
        Intrinsics.checkNotNullExpressionValue(r4, "it.begin_ts");
        if (r2 < r4.longValue()) goto L6;
        Long r5 = r1.end_ts;
        Intrinsics.checkNotNullExpressionValue(r5, "it.end_ts");
        if (r2 > r5.longValue()) goto L6;
        r0.add(r1);
    L12:
        k0();
        if (r0.isEmpty() == false) goto L16;
        YYView r10 = this.f.u;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.productPriceDivide");
        com.yy.weight.extensions.k.E(r10);
        YYViewPager r11 = this.f.z;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.vpProductBanner");
        com.yy.weight.extensions.k.E(r11);
        return false;
    L16:
        YYView r12 = this.f.u;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.productPriceDivide");
        com.yy.weight.extensions.k.Y(r12);
        YYViewPager r13 = this.f.z;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.vpProductBanner");
        com.yy.weight.extensions.k.Y(r13);
        this.i = 0;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        MallProductBannerAdapter r14 = new MallProductBannerAdapter(r3, new DressMallProductInfoPanel$checkShowBanner$2(this));
        this.j = r14;
        this.f.z.setAdapter(r14);
        MallProductBannerAdapter r15 = this.j;
        Intrinsics.e(r15);
        r15.f(r0);
        if (r0.size() <= 1) goto L20;
        S();
    L20:
        if (this.i != 0) goto L22;
        l0(0);
    L22:
        this.f.z.setCurrentItem(0);
        return true;
    }

    private final boolean X(MallItem r6) {
        if (r6.getKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        this.f.q.u3(r6.getIcon(), r6.getCommodityItem());
        DressProductIntroView r7 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.productIntroView");
        com.yy.weight.extensions.k.Y(r7);
        YYView r8 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.productIntroBannerDivide");
        com.yy.weight.extensions.k.Y(r8);
        return true;
    L9:
        DressProductIntroView r9 = this.f.q;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.productIntroView");
        com.yy.weight.extensions.k.E(r9);
        YYView r10 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.productIntroBannerDivide");
        com.yy.weight.extensions.k.E(r10);
        return false;
    L5:
        r0 = false;
        goto L7
    }

    private final void Y() {
        com.yy.weight.extensions.k.k(this.f.w, 0, new DressMallProductInfoPanel$checkWardrobe$1(this), 1, null);
        com.yy.weight.extensions.k.k(this.f.x, 0, new DressMallProductInfoPanel$checkWardrobe$2(this), 1, null);
        p0(true);
        long r1 = 0;
        if (this.a.isBuyed() == false) goto L8;
        if (this.a.getValidSeconds() != 0) goto L8;
        this.f.w.setVisibility(8);
        return;
    L8:
        if (this.c.getSelectPrice() > 0) goto L19;
        ItemUiState r0 = this.c;
        PriceItem r3 = (PriceItem) r.j0(this.a.getPriceList());
        if (r3 == null) goto L12;
        Long r4 = r3.id;
    L13:
        if (r4 == null) goto L16;
        r1 = r4.longValue();
    L16:
        r0.setSelectPrice(r1);
        return;
    L12:
        r4 = null;
        goto L13
    }

    private final void Z() {
        List<DressItem> r1 = r.e(com.duowan.hiyo.dress.innner.service.d.d(com.duowan.hiyo.dress.innner.service.d.b(this.a)));
        boolean r2 = this.a.getCollected();
        com.duowan.hiyo.dress.base.c r0 = (com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class);
        if (r2 == false) goto L5;
        r0.C5(r1, DressMallProductInfoPanel$collectionButtonClick$1$1.INSTANCE);
        return;
    L5:
        r0.Ae(r1, DressMallProductInfoPanel$collectionButtonClick$1$2.INSTANCE);
    }

    private final void b0(long r3) {
        if (this.g != null) goto L6;
        this.g = new com.duowan.hiyo.dress.innner.business.mall.widget.a(r3, new DressMallProductInfoPanel$countdown$1(this));
        return;
    }

    private final long c0() {
        long r0 = SystemClock.elapsedRealtime() - com.yy.hiyo.proto.r.o().h();
        return (com.yy.hiyo.proto.r.o().r() + r0) / ((long) 1000);
    }

    private final com.yy.base.event.kvo.helper.a d0() {
        return (com.yy.base.event.kvo.helper.a) this.o.getValue();
    }

    private final ShoppingCartData f0() {
        return (ShoppingCartData) this.m.getValue();
    }

    private final String g0(long r4) {
        if (r4 <= 0) goto L5;
        String r5 = x0.l(R.string.dress_product_downtime_stamp, new Object[]{Long.valueOf(s1.f.a(r4))});
        String r6 = "{//商品有效期\n            val…me_stamp, days)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        return r5;
    L5:
        r5 = x0.k(R.string.dress_product_downtime_forever);
        r6 = "{\n            ResourceUt…wntime_forever)\n        }";
        goto L6
    }

    private final void h0(BannerItem r3) {
        if (TextUtils.isEmpty(r3.jump_url) == false) goto L6;
        m.d("DressMallProductInfoPanel", "handleClickBanner url empty!", new Object[0]);
        return;
    L6:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3.jump_url);
    }

    private final void i0() {
        if (this.a.getCommodityItem() == null) goto L6;
        CommodityItem r0 = this.a.getCommodityItem();
        Intrinsics.e(r0);
    L5:
        o0(r0);
        return;
    L6:
        List r1 = com.duowan.hiyo.virtualmall.resource.b.a.b((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r.e(this.a.getKey()), false, 2, null);
        if ((!r1.isEmpty()) == false) goto L10;
        r0 = (CommodityItem) r.h0(r1);
        goto L5
    }

    private final void j0() {
        this.l = new b(this);
        com.duowan.hiyo.dress.base.c r0 = (com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class);
        e r1 = this.l;
        Intrinsics.e(r1);
        r0.Bb(r1);
    }

    private final void k0() {
        Runnable r0 = this.h;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        this.h = null;
    }

    private final void l0(int r3) {
        MallProductBannerAdapter r0 = this.j;
        if (r0 == null) goto L8;
        BannerItem r4 = r0.c(r3);
        if (r4 == null) goto L9;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.u(String.valueOf(r4.activity_id), ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a().b());
        return;
    L9:
        return;
    }

    private final void m0(MallItem r3) {
        List<DressItem> r4 = r.e(com.duowan.hiyo.dress.innner.service.d.d(com.duowan.hiyo.dress.innner.service.d.b(r3)));
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class)).B7(r4, new DressMallProductInfoPanel$reqCollectCount$1(this));
    }

    private final void n0() {
        dismiss();
        u.X(new c(this), 200);
        com.duowan.hiyo.dress.innner.business.hiido.e r0 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        com.duowan.hiyo.dress.innner.service.c r1 = this.a.getKey();
        String r2 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a().b();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r0.v(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0(CommodityItem r13) {
        g.Q(this.f.m, r13.getIcon());
        MallItem r0 = this.a;
        int r3 = 2;
        if (r13.getIdKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L5;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        DetailMountValidTime r1 = new DetailMountValidTime(r2, null, r3, 0 == true ? 1 : 0);
        this.f.y.c(r1);
        r1.r(this.a, this.c);
        U();
    L7:
        if (this.f.w.getVisibility() == 0) goto L9;
    L11:
        DressAutoRenewalView r4 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.autoRenewal");
        com.yy.weight.extensions.k.E(r4);
    L12:
        long r5 = r0.getDownTimestamp();
        YYTextView r6 = this.f.s;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.productLimitTimeTv");
        if (r5 <= 0) goto L15;
        com.yy.weight.extensions.k.Y(r6);
        b0(r0.getDownTimestamp());
    L16:
        long r7 = r0.getStock();
        int r8 = 8;
        boolean r9 = true;
        if (r7 != 0) goto L19;
        this.f.r.setVisibility(8);
    L20:
        SubMallTab r10 = this.a.getParentTab();
        String r11 = "";
        if (r10 == null) goto L24;
        String r12 = r10.getName();
        if (r12 == null) goto L24;
    L25:
        SubMallTab r14 = this.a.getParentTab();
        if (r14 == null) goto L34;
        TopMallTab r15 = r14.getTopTab();
        if (r15 == null) goto L34;
        String r16 = r15.getName();
        if (r16 == null) goto L34;
        r11 = r16;
    L34:
        if (r12.length() != 0) goto L36;
        boolean r17 = true;
    L37:
        if (r17 == false) goto L40;
        YYTextView r18 = this.f.t;
        StringBuilder r19 = new StringBuilder();
        r19.append(r11);
        r18.setText(r19);
    L46:
        this.f.t.setText(this.a.getTopAndSubTabTitle());
        this.f.k.setLabelId((Long) r.k0(this.a.getLabels(), 0));
        DressDiscountView r110 = this.f.j;
        if (this.a.isBuyed() == false) goto L49;
    L53:
        r110.setVisibility(r8);
        this.f.j.setDiscount(this.a.getDiscount());
        W(this.a.getBanners());
        X(this.a);
        t0(r0);
        m0(r0);
        return;
    L49:
        if (this.a.getDiscount() <= 0) goto L53;
        if (this.a.getPrice() <= 0) goto L53;
        r8 = 0;
        goto L53
    L40:
        if (r11.length() == 0) goto L43;
        r9 = false;
    L43:
        if (r9 == false) goto L45;
        this.f.t.setText(r13.getName());
        goto L46
    L45:
        YYTextView r111 = this.f.t;
        StringBuilder r20 = new StringBuilder();
        r20.append(r11);
        r20.append("/");
        r20.append(r12);
        r111.setText(r20);
        goto L46
    L36:
        r17 = false;
    L24:
        r12 = "";
        goto L25
    L19:
        this.f.r.setText(x0.l(R.string.dress_product_limit_count, new Object[]{Long.valueOf(r7)}));
        goto L20
    L15:
        com.yy.weight.extensions.k.E(r6);
        goto L16
    L9:
        if (r0.getValidSeconds() <= 0) goto L11;
        this.f.b.setSource(2);
        DressAutoRenewalView r21 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r21, "vb.autoRenewal");
        DressAutoRenewalView.D(r21, this.a, this.c, false, 4, null);
        goto L12
    L5:
        YYPlaceHolderView r22 = this.f.y;
        Intrinsics.checkNotNullExpressionValue(r22, "vb.validDay");
        com.yy.weight.extensions.k.E(r22);
        goto L7
    }

    public static /* synthetic */ void p(DressMallProductInfoPanel r0) {
        T(r0);
    }

    private final void p0(boolean r5) {
        this.f.l.setSource(2);
        u0(this.a.getValidSeconds(), this.a.getPrice());
        if (r5 == false) goto L5;
        int r6 = 170;
        this.f.l.setShoppingData(f0());
    L6:
        this.f.v.setMaxHeight(w0.d(475 - r6));
        return;
    L5:
        r6 = LocationRequest.PRIORITY_NO_POWER;
        this.f.l.setForbidCoupon(true);
        goto L6
    }

    private final void q0(Function1<? super Boolean, Unit> r6) {
        f0 r0 = new f0(x0.k(R.string.dress_auto_renewal_only_buy), x0.k(R.string.btn_ok), x0.k(R.string.cancel), new d(this, r6));
        if (this.n != null) goto L5;
        this.n = new h(getContext());
    L5:
        h r7 = this.n;
        Intrinsics.e(r7);
        r7.x(r0);
    }

    public static final /* synthetic */ void r(DressMallProductInfoPanel r0) {
        r0.V();
    }

    private final void r0() {
        e r0 = this.l;
        if (r0 == null) goto L6;
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class)).n8(r0);
        return;
    }

    public static final /* synthetic */ void s(DressMallProductInfoPanel r0) {
        r0.Z();
    }

    private final void s0() {
        this.f.i.setText(s0.a.d(this.k));
    }

    private final void t0(MallItem r6) {
        if (r6.getCollected() == true) goto L11;
        if (r6.isBuyed() == true) goto L7;
    L9:
        YYImageView r7 = this.f.g;
        int r0 = R.drawable.dress_mall_uncollected;
    L16:
        r7.setSrcAsync(r0);
        return;
    L7:
        if (r6.getValidSeconds() != 0) goto L9;
        r7 = this.f.g;
        r0 = R.drawable.dress_mall_uncollected_buyed;
        goto L16
    L11:
        if (r6.isBuyed() == true) goto L13;
    L15:
        r7 = this.f.g;
        r0 = R.drawable.dress_mall_collected;
        goto L16
    L13:
        if (r6.getValidSeconds() != 0) goto L15;
        r7 = this.f.g;
        r0 = R.drawable.dress_mall_collected_buyed;
        goto L16
    }

    private final void u0(long r2, long r4) {
        this.f.l.setValidTime(g0(r2));
        this.f.l.setTotalPrice(r4);
    }

    public static final /* synthetic */ long v(DressMallProductInfoPanel r2) {
        return r2.k;
    }

    public static final /* synthetic */ ItemUiState z(DressMallProductInfoPanel r0) {
        return r0.c;
    }

    public final void destroy() {
        dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.duowan.hiyo.dress.innner.business.mall.widget.a r0 = this.g;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        this.g = null;
        k0();
        this.f.q.destroy();
        r0();
    }

    @NotNull
    public final MallItem e0() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "kvo_selectPrice", sourceClass = ItemUiState.class, thread = 1)
    public final void onPriceSelectedChange(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        Object r8 = r7.n(0L);
        Intrinsics.checkNotNullExpressionValue(r8, "event.caseNewValue(0L)");
        long r0 = ((Number) r8).longValue();
        Iterator<T> r9 = this.a.getPriceList().iterator();
    L4:
        if (r9.hasNext() == false) goto L14;
        Object r2 = r9.next();
        Long r3 = ((PriceItem) r2).id;
        if (r3 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L4;
    L15:
        PriceItem r5 = (PriceItem) r2;
        if (r5 == null) goto L24;
        Long r10 = r5.valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r10, "it.valid_seconds");
        long r1 = r10.longValue();
        Long r11 = r5.price;
        Intrinsics.checkNotNullExpressionValue(r11, "it.price");
        u0(r1, r11.longValue());
        return;
    L24:
        return;
    L9:
        if (r0 != r3.longValue()) goto L11;
        r4 = true;
        goto L12
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        com.duowan.hiyo.dress.innner.business.hiido.e r0 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        r0.z(this.a.getKey());
        r0.w(this.d);
    }
}
