package com.duowan.hiyo.dress.innner.business.send.dialog.mall;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.duowan.hiyo.dress.databinding.d1;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.mall.panels.DressMallLayout;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import commodity.CommodityType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallSelectDialog extends com.yy.framework.core.ui.dialog.frame.b<d1> {

    @Nullable
    private View.OnClickListener n;

    @Nullable
    private DialogInterface.OnKeyListener o;

    @Nullable
    private Function1<? super Integer, Unit> p;

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;

    @Nullable
    private WeakReference<com.duowan.hiyo.dress.innner.business.shopcart.data.b> r;

    @NotNull
    private List<com.duowan.hiyo.dress.innner.business.send.dialog.mall.b> s;
    private int t;

    @Nullable
    private DressPageData u;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<DressMallSelectDialog, d1> {

        @NotNull
        private final Context l;

        @Nullable
        private View.OnClickListener m;

        @Nullable
        private DialogInterface.OnKeyListener n;

        @Nullable
        private Function1<? super Integer, Unit> o;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ DressMallSelectDialog a() {
            return l();
        }

        @NotNull
        public DressMallSelectDialog l() {
            DressMallSelectDialog r0 = new DressMallSelectDialog();
            f(-1);
            e(-1);
            j(R.style.normal_yydialog);
            d(80);
            d1 r1 = d1.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull DressMallSelectDialog r2, @NotNull d1 r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.K(this.m);
            r2.J(this.n);
            r2.L(this.o);
        }

        @NotNull
        public final a n(@NotNull DialogInterface.OnKeyListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.n = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull Function1<? super Integer, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.o = r2;
            return this;
        }

        @NotNull
        public final a p(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    public static final class b implements DialogInterface.OnKeyListener {
        final /* synthetic */ DressMallSelectDialog a;

        b(DressMallSelectDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(@Nullable DialogInterface r2, int r3, @Nullable KeyEvent r4) {
            if (DressMallSelectDialog.y(this.a) == null) goto L6;
            DialogInterface.OnKeyListener r0 = DressMallSelectDialog.y(this.a);
            Intrinsics.e(r0);
            return r0.onKey(r2, r3, r4);
        L6:
            return false;
        }
    }

    public DressMallSelectDialog() {
        super(g.C1);
        this.q = new com.yy.base.event.kvo.helper.a(this);
        this.s = new ArrayList();
        this.t = -1;
    }

    public static final /* synthetic */ void A(DressMallSelectDialog r0, int r1) {
        r0.G(r1);
    }

    public static final /* synthetic */ boolean B(DressMallSelectDialog r0, int r1) {
        return r0.H(r1);
    }

    private static final void C(DressMallSelectDialog r0, d1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$viewBinding");
        View.OnClickListener r3 = r0.n;
        if (r3 == null) goto L6;
        r3.onClick(r1.b());
        return;
    }

    private static final void D(Dialog r0, View r1) {
        r0.dismiss();
    }

    private final void E(Context r13) {
        if (this.s.isEmpty() == false) goto L33;
        int r10 = 0;
    L6:
        if (r10 >= 3) goto L27;
        if (r10 != 0) goto L9;
        CommodityType r1 = CommodityType.CommodityTypeMakeUp;
    L13:
        int r2 = r1.getValue();
        if (r2 != CommodityType.CommodityTypeMakeUp.getValue()) goto L18;
        int r3 = R.string.dress_top_tab_name1;
    L16:
        String r4 = x0.k(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "text");
        int r5 = r10;
        View r11 = new com.duowan.hiyo.dress.innner.business.send.dialog.mall.b(r13, r2, r5, r4, new DressMallSelectDialog$initTopTab$view$1(this), null, 32, null);
        this.s.add((com.duowan.hiyo.dress.innner.business.send.dialog.mall.b) r11);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(0, -1);
        r6.weight = 1.0f;
        r11.setLayoutParams(r6);
        d1 r7 = h();
        if (r7 == null) goto L26;
        YYLinearLayout r8 = r7.c;
        if (r8 == null) goto L26;
        r8.addView(r11);
    L26:
        r10 = r10 + 1;
        goto L6
    L18:
        if (r2 != CommodityType.CommodityTypeMount.getValue()) goto L20;
        r3 = R.string.dress_top_tab_name3;
        goto L16
    L20:
        r3 = R.string.dress_top_tab_name2;
        goto L16
    L9:
        if (r10 == 2) goto L11;
        r1 = CommodityType.CommodityTypePersonalDecorate;
        goto L13
    L11:
        r1 = CommodityType.CommodityTypeMount;
        goto L13
    L27:
        H(1);
        return;
    }

    private final void F(long r2, int r4) {
        Dialog r0 = i();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
        return;
    L9:
        d1 r3 = h();
        if (r3 == null) goto L15;
        DressMallLayout r5 = r3.h;
        if (r5 == null) goto L16;
        r5.f0(r2, r4);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void G(int r3) {
        DressPageData r0 = this.u;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getCurSelectedCategory() != r3) goto L8;
        return;
    L8:
        r0.setCurSelectedCategory(r3);
        DressMallCategoryData r4 = r0.getMallData();
        d1 r1 = h();
        if (r1 == null) goto L14;
        DressMallLayout r2 = r1.h;
        if (r2 == null) goto L15;
        r2.setData(r4);
        return;
    L15:
        return;
    }

    private final boolean H(int r5) {
        if (r5 < this.s.size()) goto L5;
    L20:
        return false;
    L5:
        if (this.t >= this.s.size()) goto L20;
        if (this.t == r5) goto L20;
        this.s.get(r5).setTabSelected(true);
        int r0 = this.t;
        if (r0 < 0) goto L12;
        this.s.get(r0).setTabSelected(false);
    L12:
        this.t = r5;
        if (r5 != 0) goto L15;
        e.a.G(1);
    L19:
        return true;
    L15:
        if (r5 == 2) goto L17;
        e.a.h(1);
        goto L19
    L17:
        e.a.W(1);
        goto L19
    }

    @SuppressLint({"SetTextI18n"})
    private final void M() {
        d1 r0 = h();
        if (r0 == null) goto L24;
        YYTextView r1 = r0.j;
        if (r1 == null) goto L29;
        WeakReference<com.duowan.hiyo.dress.innner.business.shopcart.data.b> r2 = this.r;
        if (r2 == null) goto L25;
        com.duowan.hiyo.dress.innner.business.shopcart.data.b r3 = r2.get();
        if (r3 == null) goto L26;
        ShoppingCartData r4 = r3.d();
        if (r4.getHasUnBuyDress() == false) goto L22;
        int r5 = r4.getCartList().size();
        if (r5 <= 0) goto L22;
        r1.setText(x0.k(R.string.btn_buy_and_send_commodity) + ' ' + r5);
        if (r1.getVisibility() != 8) goto L18;
        boolean r6 = true;
    L19:
        k.Y(r1);
        if (r6 == false) goto L27;
        com.duowan.hiyo.dress.innner.service.c r7 = ((CartItem) r.t0(r4.getCartList())).getId();
        F(r7.b(), r7.a());
        return;
    L27:
        return;
    L18:
        r6 = false;
    L22:
        k.E(r1);
        return;
    L26:
        return;
    L25:
        return;
    L29:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cartList", sourceClass = ShoppingCartData.class, thread = 1)
    private final void onCartListChanged(com.yy.base.event.kvo.b r1) {
        M();
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void x(DressMallSelectDialog r0, d1 r1, View r2) {
        C(r0, r1, r2);
    }

    public static final /* synthetic */ DialogInterface.OnKeyListener y(DressMallSelectDialog r0) {
        return r0.o;
    }

    public static final /* synthetic */ Function1 z(DressMallSelectDialog r0) {
        return r0.p;
    }

    public final void I(@NotNull DressPageData r3, @NotNull IMallLayoutBehavior r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "behavior");
        this.r = new WeakReference(r3.getShoppingCartListData());
        d1 r0 = h();
        if (r0 == null) goto L5;
        r0.h.setBehavior(r4);
        r0.h.setData(r3.getMallData());
        this.q.d(r3.getShoppingCartListData().d());
    L5:
        this.u = r3;
    }

    public final void J(@Nullable DialogInterface.OnKeyListener r1) {
        this.o = r1;
    }

    public final void K(@Nullable View.OnClickListener r1) {
        this.n = r1;
    }

    public final void L(@Nullable Function1<? super Integer, Unit> r1) {
        this.p = r1;
    }

    public final void N(@NotNull UserInfoKS r5) {
        Intrinsics.checkNotNullParameter(r5, "user");
        d1 r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5.avatar3d) == true) goto L7;
        String r1 = r5.avatar3d;
    L8:
        com.yy.base.imageloader.g.C(r0.d, r1, 70, 70);
        r0.k.setText(x0.l(R.string.tips_select_receiver_dress_commodity, new Object[]{r5.nick}));
        return;
    L7:
        r1 = r5.avatar;
        goto L8
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        super.init(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.setCanceledOnTouchOutside(true);
        r4.setCancelable(true);
        Context r0 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        E(r0);
        final d1 r1 = h();
        if (r1 == null) goto L8;
        r1.j.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r1.j.setOnClickListener(new c(this, r1));
        r1.l.setOnClickListener(new d(r4));
    L8:
        r4.setOnKeyListener(new b(this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        this.q.a();
    }
}
