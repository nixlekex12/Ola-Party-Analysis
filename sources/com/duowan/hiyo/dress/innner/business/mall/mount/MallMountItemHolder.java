package com.duowan.hiyo.dress.innner.business.mall.mount;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.duowan.hiyo.dress.databinding.b2;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.dress.innner.business.mall.panels.DressMountPriceItemView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemBottomLabel;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class MallMountItemHolder extends BaseItemBinder.ViewHolder<MallItem> {

    @NotNull
    private final b2 b;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.mall.a c;
    private final boolean d;
    private final boolean f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;
    private boolean h;

    public MallMountItemHolder(@NotNull ViewGroup r17, @NotNull b2 r18, @NotNull com.duowan.hiyo.dress.innner.business.mall.a r19, boolean r20, boolean r21) {
        Intrinsics.checkNotNullParameter(r17, "parent");
        Intrinsics.checkNotNullParameter(r18, "vb");
        Intrinsics.checkNotNullParameter(r19, "behavior");
        super(r18.b());
        this.b = r18;
        this.c = r19;
        this.d = r20;
        this.f = r21;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        if (r20 == false) goto L5;
        E();
        RecycleImageView r3 = r18.g;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.dressItemBg");
        k.Y(r3);
        g.Z(R.drawable.dress_wish_mall_mount_item_holder_bg, r18.g, com.yy.base.imageloader.d.a());
    L6:
        k.k(r18.j, 0, new AnonymousClass1(this), 1, null);
        k.k(r18.k, 0, new AnonymousClass2(this), 1, null);
        getAdapterPosition();
        return;
    L5:
        RecycleImageView r4 = r18.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.dressItemBg");
        k.E(r4);
        goto L6
    }

    public /* synthetic */ MallMountItemHolder(ViewGroup r8, b2 r9, com.duowan.hiyo.dress.innner.business.mall.a r10, boolean r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        r9 = b2.c(LayoutInflater.from(r8.getContext()), r8, false);
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        b2 r3 = r9;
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

    private static final boolean A(MallMountItemHolder r0, MallItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        boolean r3 = r0.c.a().c(r1).getCollected();
        r0.c.d(r1, r3);
        return true;
    }

    private final void B(Object r3) {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.l;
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
        RecycleImageView r0 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.isBuyIcon");
        k.E(r0);
        if (getData() == null) goto L34;
        DressMountPriceItemView r1 = this.b.j;
        MallItem r2 = getData();
        Long r3 = null;
        if (r2 == null) goto L14;
        List<PriceItem> r4 = r2.getPriceList();
        if (r4 == null) goto L14;
        PriceItem r5 = (PriceItem) r.k0(r4, 0);
    L15:
        r1.setPrice(r5);
        DressMountPriceItemView r6 = this.b.k;
        MallItem r7 = getData();
        if (r7 == null) goto L20;
        List<PriceItem> r8 = r7.getPriceList();
        if (r8 == null) goto L20;
        PriceItem r9 = (PriceItem) r.k0(r8, 1);
    L21:
        r6.setPrice(r9);
        com.duowan.hiyo.dress.innner.business.mall.b r10 = this.c.a();
        MallItem r11 = getData();
        Intrinsics.checkNotNullExpressionValue(r11, RemoteMessageConst.DATA);
        long r12 = 0;
        if (r10.c(r11).getSelectPrice() != 0) goto L34;
        com.duowan.hiyo.dress.innner.business.mall.b r13 = this.c.a();
        MallItem r14 = getData();
        Intrinsics.checkNotNullExpressionValue(r14, RemoteMessageConst.DATA);
        ItemUiState r15 = r13.c(r14);
        MallItem r16 = getData();
        if (r16 == null) goto L30;
        List<PriceItem> r17 = r16.getPriceList();
        if (r17 == null) goto L30;
        PriceItem r18 = (PriceItem) r.k0(r17, 0);
        if (r18 == null) goto L30;
        r3 = r18.id;
    L30:
        if (r3 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue(r3, "data?.priceList?.getOrNull(0)?.id ?: 0");
        r12 = r3.longValue();
    L33:
        r15.setSelectPrice(r12);
    L20:
        r9 = null;
    L14:
        r5 = null;
    L34:
        D();
        return;
    L5:
        if (this.c.e() == true) goto L7;
        RecycleImageView r19 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r19, "vb.isBuyIcon");
        k.Y(r19);
        this.b.h.setImageResource(R.drawable.dress_mall_buyed);
        DressMountPriceItemView r20 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r20, "vb.priceLeft");
        k.E(r20);
        DressMountPriceItemView r21 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r21, "vb.priceRight");
        k.E(r21);
        goto L34
    }

    private final void D() {
        boolean r1 = true;
        if (getData().isBuyed() == false) goto L7;
        if (this.c.e() == true) goto L7;
    L9:
        boolean r0 = false;
    L11:
        if (r0 == false) goto L20;
        DressItemBottomLabel r2 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.bottomLabel");
        if (r2.getVisibility() == 0) goto L16;
        r1 = false;
    L16:
        DressDiscountView r3 = this.b.d;
        if (r1 == true) goto L21;
        r3.setDiscount(getData().getDiscount());
        DressDiscountView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.discountText");
        k.Y(r4);
        return;
    L21:
        Intrinsics.checkNotNullExpressionValue(r3, "vb.discountText");
        k.E(r3);
        return;
    L20:
        this.b.d.setDiscount(0);
        r3 = this.b.d;
    L7:
        if (getData().getDiscount() <= 0) goto L9;
        r0 = true;
        goto L11
    }

    private final void E() {
        ViewGroup.LayoutParams r0 = this.b.b().getLayoutParams();
        ConstraintLayout.LayoutParams r2 = null;
        if ((r0 instanceof GridLayoutManager.LayoutParams) == false) goto L5;
        GridLayoutManager.LayoutParams r1 = (GridLayoutManager.LayoutParams) r0;
    L6:
        if (r1 == null) goto L8;
        r1.setMarginStart(w0.d(5.0f));
        r1.setMarginEnd(w0.d(5.0f));
        ((ViewGroup.MarginLayoutParams) r1).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r1).bottomMargin = w0.d(15.0f);
    L8:
        androidx.constraintlayout.widget.b r3 = new androidx.constraintlayout.widget.b();
        r3.l(this.b.b());
        r3.I(R.id.dressIcon, "w,103:160");
        r3.I(R.id.bottomHeight, "w,60:160");
        r3.d(this.b.b());
        ViewGroup.LayoutParams r4 = this.b.j.getLayoutParams();
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L11;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
    L13:
        if (r5 == null) goto L15;
        r5.k = w0.d(3.0f);
    L15:
        ViewGroup.LayoutParams r6 = this.b.k.getLayoutParams();
        if ((r6 instanceof ConstraintLayout.LayoutParams) == false) goto L18;
        r2 = (ConstraintLayout.LayoutParams) r6;
    L18:
        if (r2 == null) goto L21;
        r2.k = w0.d(3.0f);
        return;
    L21:
        return;
    L11:
        r5 = null;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final void F(long r1, boolean r3) {
        if (this.d == false) goto L5;
        this.b.j.hc(r1);
        this.b.k.hc(r1);
        return;
    L5:
        this.b.j.gc(r1);
        this.b.k.gc(r1);
    }

    private final void G(boolean r4) {
        this.h = r4;
        if (r4 == false) goto L9;
        this.b.b().setBackgroundResource(R.drawable.self_mall_dress_selected_bg);
        if (this.d == true) goto L7;
        this.b.f.setBackgroundResource(R.drawable.dress_mall_selected_bg_inner);
    L8:
        com.duowan.hiyo.dress.innner.business.mall.b r5 = this.c.a();
        MallItem r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        long r2 = r5.c(r1).getSelectPrice();
    L10:
        F(r2, false);
        return;
    L7:
        e.a.f(getData().getKey(), this.f);
        goto L8
    L9:
        this.b.b().setBackground(null);
        this.b.f.setBackgroundResource(0);
        r2 = 0;
        goto L10
    }

    @KvoMethodAnnotation(name = "isBuyed", sourceClass = MallItem.class, thread = 1)
    private final void onBuyChanged(com.yy.base.event.kvo.b r1) {
        C();
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = MallItem.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r3) {
        Object r4 = v();
        MallItem r0 = getData();
        String r1 = null;
        if (r0 == null) goto L5;
        com.duowan.hiyo.dress.innner.service.c r2 = r0.getKey();
    L7:
        if (Intrinsics.c(r4, r2) == false) goto L13;
        MallItem r5 = getData();
        if (r5 == null) goto L12;
        r1 = r5.getIcon();
    L12:
        if (CommonExtensionsKt.k(r1) == true) goto L13;
        return;
    L13:
        w(getData().getIcon());
        return;
    L5:
        r2 = null;
        goto L7
    }

    @KvoMethodAnnotation(name = "labels", sourceClass = MallItem.class, thread = 1)
    private final void onLabelsChanged(com.yy.base.event.kvo.b r3) {
        this.b.i.setLabelId((Long) r.k0(getData().getLabels(), 0));
    }

    public static /* synthetic */ boolean s(MallMountItemHolder r0, MallItem r1, View r2) {
        return A(r0, r1, r2);
    }

    public static /* synthetic */ void t(MallItem r0, MallMountItemHolder r1, SelectState r2, View r3) {
        z(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void u(MallMountItemHolder r0, DressMountPriceItemView r1) {
        r0.x(r1);
    }

    private final Object v() {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.l;
    L7:
        return r0.getTag(R.id.dress_icon_id);
    L5:
        r0 = this.b.f;
        goto L7
    }

    private final void w(String r5) {
        if (this.d == false) goto L5;
        RecycleImageView r0 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.wishListDressIcon");
        k.Y(r0);
        RecycleImageView r1 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.dressIcon");
        k.J(r1);
        RecycleImageView r2 = this.b.l;
        int r3 = 138;
    L6:
        g.C(r2, r5, r3, 90);
        return;
    L5:
        RecycleImageView r4 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.wishListDressIcon");
        k.E(r4);
        RecycleImageView r6 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.dressIcon");
        k.Y(r6);
        r2 = this.b.f;
        r3 = 158;
        goto L6
    }

    private final void x(DressMountPriceItemView r4) {
        if (this.h == true) goto L6;
        this.itemView.performClick();
    L6:
        if (getData() != null) goto L8;
        return;
    L8:
        if (r4.getPriceItem() == null) goto L12;
        com.duowan.hiyo.dress.innner.business.mall.b r0 = this.c.a();
        MallItem r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        ItemUiState r2 = r0.c(r1);
        PriceItem r5 = r4.getPriceItem();
        Intrinsics.e(r5);
        Long r6 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r6, "view.priceItem!!.id");
        r2.setSelectPrice(r6.longValue());
        return;
    }

    private static final void z(MallItem r2, MallMountItemHolder r3, SelectState r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$selectState");
        m.l("FTDress.MallListPage", "holder itemClick " + r2, new Object[0]);
        r3.c.c(r2, r4);
    }

    @KvoMethodAnnotation(name = "kvo_selectPrice", sourceClass = ItemUiState.class, thread = 1)
    public final void onPriceSelectedChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Object r0 = r4.n(0L);
        Intrinsics.checkNotNullExpressionValue(r0, "event.caseNewValue(0L)");
        long r1 = ((Number) r0).longValue();
        if (this.h == false) goto L6;
        F(r1, !Intrinsics.c(r4.p(), r4.o()));
        return;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        G(((Boolean) r3).booleanValue());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(MallItem r1) {
        y(r1);
    }

    public void y(@NotNull final MallItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (Intrinsics.c(getData(), r5) == false) goto L5;
        return;
    L5:
        super.setData(r5);
        if (Intrinsics.c(v(), r5.getKey()) == true) goto L8;
    L9:
        w(r5.getIcon());
    L10:
        B(r5.getKey());
        SubMallTab r0 = r5.getParentTab();
        if (r0 == null) goto L13;
        TopMallTab r1 = r0.getTopTab();
    L15:
        if ((r1 instanceof CollectTab) == false) goto L17;
        this.b.i.q((Long) r.k0(r5.getLabels(), 0), null);
    L18:
        this.b.c.setData(r5);
        C();
        ItemUiState r2 = this.c.a().c(r5);
        final SelectState r3 = r2.getSelect();
        G(r3.getSelected());
        this.g.a();
        this.g.d(r5);
        this.g.d(r3);
        this.g.d(r2);
        this.itemView.setOnClickListener(new a(r5, this, r3));
        this.itemView.setOnLongClickListener(new b(this, r5));
        return;
    L17:
        this.b.i.q((Long) r.k0(r5.getLabels(), 0), this.c.a().c(r5));
        goto L18
    L13:
        r1 = null;
        goto L15
    L8:
        if (CommonExtensionsKt.k(r5.getIcon()) == false) goto L10;
        goto L9
    }
}
