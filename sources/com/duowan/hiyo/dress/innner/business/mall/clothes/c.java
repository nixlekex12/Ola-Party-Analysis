package com.duowan.hiyo.dress.innner.business.mall.clothes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.duowan.hiyo.dress.databinding.y1;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemBottomLabel;
import com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView;
import com.duowan.hiyo.dress.innner.business.paint.ui.TabPaletteEnterView;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.ViewHolder<MallItem> {

    @NotNull
    private final y1 b;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.mall.a c;
    private final boolean d;
    private final boolean f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public static final class a implements PaletteEnterView.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView.b
        public void a(@Nullable MallBaseItem r2) {
            c.u(this.a).b(r2);
        }
    }

    public c(@NotNull ViewGroup r2, @NotNull y1 r3, @NotNull com.duowan.hiyo.dress.innner.business.mall.a r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        Intrinsics.checkNotNullParameter(r4, "behavior");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        if (r5 == false) goto L5;
        E();
        RecycleImageView r7 = r3.g;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.dressItemBg");
        k.Y(r7);
        g.Z(R.drawable.dress_wish_mall_item_holder_bg, r3.g, com.yy.base.imageloader.d.a());
    L6:
        YYTextView r8 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.originPriceText");
        k.H(r8);
        r3.j.getPaint().setFlags(16);
        YYTextView r9 = r3.l;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.priceText");
        k.H(r9);
        YYTextView r10 = r3.m;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.timeOutText");
        k.H(r10);
        return;
    L5:
        RecycleImageView r11 = r3.g;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.dressItemBg");
        k.E(r11);
        goto L6
    }

    public /* synthetic */ c(ViewGroup r8, y1 r9, com.duowan.hiyo.dress.innner.business.mall.a r10, boolean r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        r9 = y1.c(LayoutInflater.from(r8.getContext()), r8, false);
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        y1 r3 = r9;
        if ((r13 & 8) == 0) goto L8;
        boolean r5 = false;
    L10:
        if ((r13 & 16) == 0) goto L12;
        boolean r6 = false;
    L13:
        this(r8, r3, r10, r5, r6);
        return;
    L12:
        r6 = r12;
        goto L13
    L8:
        r5 = r11;
        goto L10
    }

    private static final boolean A(c r0, MallItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        boolean r3 = r0.c.a().c(r1).getCollected();
        r0.c.d(r1, r3);
        return true;
    }

    private final void B(Object r3) {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.n;
    L6:
        r0.setTag(R.id.dress_icon_id, r3);
        return;
    L5:
        r0 = this.b.f;
        goto L6
    }

    private final void C() {
        if (getData().isBuyed() == true) goto L5;
    L7:
        YYTextView r0 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.priceText");
        k.Y(r0);
        View r1 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.isBuyIcon");
    L8:
        k.E(r1);
        D();
        return;
    L5:
        if (this.c.e() == true) goto L7;
        RecycleImageView r2 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.isBuyIcon");
        k.Y(r2);
        this.b.h.setImageResource(R.drawable.dress_mall_buyed);
        r1 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.priceText");
        goto L8
    }

    private final void D() {
        boolean r1 = true;
        if (getData().isBuyed() == false) goto L7;
        if (this.c.e() == true) goto L7;
    L9:
        boolean r0 = false;
    L11:
        if (r0 == false) goto L21;
        DressItemBottomLabel r2 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.bottomLabel");
        if (r2.getVisibility() == 0) goto L16;
        r1 = false;
    L16:
        DressDiscountView r3 = this.b.d;
        if (r1 == false) goto L19;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.discountText");
        k.E(r3);
    L20:
        YYTextView r4 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.originPriceText");
        k.Y(r4);
        YYTextView r5 = this.b.j;
        long r6 = getData().getOriginalPrice();
        r5.setText(s0.a.c(r6));
        return;
    L19:
        r3.setDiscount(getData().getDiscount());
        DressDiscountView r7 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.discountText");
        k.Y(r7);
        goto L20
    L21:
        this.b.d.setDiscount(0);
        DressDiscountView r8 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.discountText");
        k.E(r8);
        YYTextView r9 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.originPriceText");
        k.E(r9);
        return;
    L7:
        if (getData().getDiscount() <= 0) goto L9;
        r0 = true;
        goto L11
    }

    private final void E() {
        ViewGroup.LayoutParams r0 = this.b.b().getLayoutParams();
        if ((r0 instanceof GridLayoutManager.LayoutParams) == false) goto L5;
        GridLayoutManager.LayoutParams r1 = (GridLayoutManager.LayoutParams) r0;
    L6:
        if (r1 == null) goto L8;
        r1.setMarginStart(w0.d(5.0f));
        r1.setMarginEnd(w0.d(5.0f));
        ((ViewGroup.MarginLayoutParams) r1).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r1).bottomMargin = w0.d(15.0f);
    L8:
        androidx.constraintlayout.widget.b r2 = new androidx.constraintlayout.widget.b();
        r2.l(this.b.b());
        r2.I(R.id.dressIcon, "w,85:103");
        r2.I(R.id.bottomHeight, "w,40:103");
        r2.d(this.b.b());
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void F(boolean r3) {
        if (r3 == false) goto L8;
        this.b.b().setBackgroundResource(R.drawable.self_mall_dress_selected_bg);
        if (this.d == true) goto L6;
        this.b.f.setBackgroundResource(R.drawable.dress_mall_selected_bg_inner);
    L7:
        MallItem r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        v(r4);
        return;
    L6:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.f(getData().getKey(), this.f);
        goto L7
    L8:
        this.b.b().setBackground(null);
        this.b.f.setBackgroundResource(0);
        this.b.k.hide();
    }

    @KvoMethodAnnotation(name = "isBuyed", sourceClass = MallItem.class, thread = 1)
    private final void onBuyChanged(com.yy.base.event.kvo.b r1) {
        if (this.c.e() == false) goto L5;
        return;
    L5:
        C();
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = MallItem.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r3) {
        Object r4 = w();
        String r0 = null;
        if (r4 == null) goto L10;
        MallItem r1 = getData();
        if (r1 == null) goto L7;
        com.duowan.hiyo.dress.innner.service.c r2 = r1.getKey();
    L9:
        if (Intrinsics.c(r4, r2) == true) goto L10;
    L15:
        x(getData().getIcon());
        return;
    L7:
        r2 = null;
    L10:
        MallItem r5 = getData();
        if (r5 == null) goto L14;
        r0 = r5.getIcon();
    L14:
        if (CommonExtensionsKt.k(r0) == true) goto L15;
    }

    @KvoMethodAnnotation(name = "labels", sourceClass = MallItem.class, thread = 1)
    private final void onLabelsChanged(com.yy.base.event.kvo.b r3) {
        this.b.i.setLabelId((Long) r.k0(getData().getLabels(), 0));
    }

    public static /* synthetic */ boolean s(c r0, MallItem r1, View r2) {
        return A(r0, r1, r2);
    }

    public static /* synthetic */ void t(MallItem r0, c r1, SelectState r2, View r3) {
        z(r0, r1, r2, r3);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.mall.a u(c r0) {
        return r0.c;
    }

    private final void v(MallBaseItem r5) {
        if (this.c.e() == false) goto L5;
        return;
    L5:
        TabPaletteEnterView r0 = this.b.k;
        com.duowan.hiyo.dress.base.bean.e r1 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        String r2 = r1.a();
        String r3 = "";
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        r0.setFromRoomId(r2);
        String r4 = r1.b();
        if (r4 == null) goto L12;
        r3 = r4;
    L12:
        r0.setFromGid(r3);
        SubMallTab r6 = getData().getParentTab();
        if (r6 == null) goto L15;
        TopMallTab r7 = r6.getTopTab();
    L17:
        if ((r7 instanceof WardrobeTab) == false) goto L19;
        String r8 = "2";
    L20:
        r0.setSource(r8);
        this.b.k.u3(r5);
        this.b.k.setMCallback(new a(this));
        return;
    L19:
        r8 = "1";
        goto L20
    L15:
        r7 = null;
        goto L17
    }

    private final Object w() {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.n;
    L7:
        return r0.getTag(R.id.dress_icon_id);
    L5:
        r0 = this.b.f;
        goto L7
    }

    private final void x(String r4) {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.wishListDressIcon");
        k.Y(r0);
        RecycleImageView r1 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.dressIcon");
        k.J(r1);
        RecycleImageView r2 = this.b.n;
        int r3 = 70;
    L6:
        g.C(r2, r4, r3, r3);
        return;
    L5:
        RecycleImageView r5 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.wishListDressIcon");
        k.E(r5);
        RecycleImageView r6 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.dressIcon");
        k.Y(r6);
        r2 = this.b.f;
        r3 = 62;
        goto L6
    }

    private static final void z(MallItem r2, c r3, SelectState r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$selectState");
        m.l("FTDress.MallListPage", "holder itemClick " + r2, new Object[0]);
        r3.c.c(r2, r4);
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        F(((Boolean) r3).booleanValue());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(MallItem r1) {
        y(r1);
    }

    public void y(@NotNull final MallItem r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        if (Intrinsics.c(getData(), r6) == false) goto L5;
        return;
    L5:
        super.setData(r6);
        YYTextView r0 = this.b.m;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.timeOutText");
        k.E(r0);
        Object r1 = w();
        if (r1 == null) goto L10;
        if (Intrinsics.c(r1, r6.getKey()) == true) goto L10;
    L11:
        x(r6.getIcon());
    L12:
        B(r6.getKey());
        SubMallTab r2 = r6.getParentTab();
        if (r2 == null) goto L15;
        TopMallTab r3 = r2.getTopTab();
    L17:
        if ((r3 instanceof CollectTab) == false) goto L19;
        this.b.i.q((Long) r.k0(r6.getLabels(), 0), null);
    L21:
        if (r6.isBuyed() == false) goto L25;
        if (this.c.e() == true) goto L25;
    L28:
        this.b.c.setData(r6);
        C();
        final SelectState r4 = this.c.a().c(r6).getSelect();
        F(r4.getSelected());
        this.g.a();
        this.g.d(r6);
        this.g.d(r4);
        this.itemView.setOnClickListener(new com.duowan.hiyo.dress.innner.business.mall.clothes.a(r6, this, r4));
        this.itemView.setOnLongClickListener(new b(this, r6));
        return;
    L25:
        if (this.d == false) goto L27;
        float r5 = 15;
        this.b.l.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.icon_currency_crystal, com.yy.weight.span.d.a(w0.d(r5), w0.d(r5)), com.yy.weight.span.c.f()).d().append(s0.a.c(r6.getPrice())).l());
        this.b.l.setTextSize(16.0f);
        goto L28
    L27:
        float r7 = 10;
        this.b.l.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.icon_currency_crystal, com.yy.weight.span.d.a(w0.d(r7), w0.d(r7)), com.yy.weight.span.c.f()).d().append(s0.a.c(r6.getPrice())).l());
        goto L28
    L19:
        this.b.i.q((Long) r.k0(r6.getLabels(), 0), this.c.a().c(r6));
        goto L21
    L15:
        r3 = null;
    L10:
        if (CommonExtensionsKt.k(r6.getIcon()) == false) goto L12;
        goto L11
    }
}
