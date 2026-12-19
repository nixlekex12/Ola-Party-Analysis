package com.duowan.hiyo.dress.innner.business.collect.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.f0;
import com.duowan.hiyo.dress.innner.business.collect.bean.DressCollectionData;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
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
import java.lang.ref.WeakReference;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f extends com.yy.framework.core.ui.dialog.frame.b<f0> {

    @Nullable
    private View.OnClickListener n;

    @Nullable
    private DialogInterface.OnKeyListener o;

    @NotNull
    private final com.yy.base.event.kvo.helper.a p;

    @Nullable
    private WeakReference<com.duowan.hiyo.dress.innner.business.shopcart.data.b> q;
    private boolean r;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f, f0> {

        @NotNull
        private final Context l;

        @Nullable
        private View.OnClickListener m;

        @Nullable
        private DialogInterface.OnKeyListener n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f a() {
            return l();
        }

        @NotNull
        public f l() {
            f r0 = new f();
            f(-1);
            e(-1);
            j(R.style.normal_yydialog);
            d(80);
            f0 r1 = f0.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull f r2, @NotNull f0 r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.E(this.m);
            r2.D(this.n);
        }

        @NotNull
        public final a n(@NotNull DialogInterface.OnKeyListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.n = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    public static final class b implements DialogInterface.OnKeyListener {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(@Nullable DialogInterface r2, int r3, @Nullable KeyEvent r4) {
            if (f.y(this.a) == null) goto L6;
            DialogInterface.OnKeyListener r0 = f.y(this.a);
            Intrinsics.e(r0);
            return r0.onKey(r2, r3, r4);
        L6:
            return false;
        }
    }

    public f() {
        super(g.K1);
        this.p = new com.yy.base.event.kvo.helper.a(this);
    }

    private static final void A(Dialog r0, View r1) {
        r0.dismiss();
    }

    private final void B(long r2, int r4) {
        Dialog r0 = i();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
        return;
    L9:
        f0 r3 = h();
        if (r3 == null) goto L13;
        r3.g.f(r2, r4);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @SuppressLint({"SetTextI18n"})
    private final void F() {
        f0 r0 = h();
        if (r0 == null) goto L28;
        YYTextView r1 = r0.i;
        if (r1 == null) goto L33;
        WeakReference<com.duowan.hiyo.dress.innner.business.shopcart.data.b> r2 = this.q;
        if (r2 == null) goto L29;
        com.duowan.hiyo.dress.innner.business.shopcart.data.b r3 = r2.get();
        if (r3 == null) goto L30;
        ShoppingCartData r4 = r3.d();
        if (r4.getHasUnBuyDress() == false) goto L26;
        int r5 = r4.getCartList().size();
        if (r5 <= 0) goto L26;
        if (this.r == false) goto L18;
        StringBuilder r6 = new StringBuilder();
        int r7 = R.string.dress_product_buy;
    L19:
        r6.append(x0.k(r7));
        r6.append(' ');
        r6.append(r5);
        r1.setText(r6.toString());
        if (r1.getVisibility() != 8) goto L22;
        boolean r8 = true;
    L23:
        k.Y(r1);
        if (r8 == false) goto L31;
        com.duowan.hiyo.dress.innner.service.c r9 = ((CartItem) r.t0(r4.getCartList())).getId();
        B(r9.b(), r9.a());
        return;
    L31:
        return;
    L22:
        r8 = false;
        goto L23
    L18:
        r6 = new StringBuilder();
        r7 = R.string.dress_send_btn_text;
    L26:
        k.E(r1);
        return;
    L30:
        return;
    L29:
        return;
    L33:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cartList", sourceClass = ShoppingCartData.class, thread = 1)
    private final void onCartListChanged(com.yy.base.event.kvo.b r1) {
        F();
    }

    public static /* synthetic */ void w(f r0, f0 r1, View r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void x(Dialog r0, View r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ DialogInterface.OnKeyListener y(f r0) {
        return r0.o;
    }

    private static final void z(f r0, f0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$viewBinding");
        View.OnClickListener r3 = r0.n;
        if (r3 == null) goto L6;
        r3.onClick(r1.b());
        return;
    }

    public final void C(@NotNull DressCollectionData r4, @NotNull com.duowan.hiyo.dress.innner.business.mall.a r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "behavior");
        this.q = new WeakReference(r4.getShoppingCartListData());
        f0 r0 = h();
        if (r0 == null) goto L9;
        r0.g.d(r5, true);
        r0.g.setCollectWishData(r4.getMallData());
        if (r0.g.getListDataCount() != 0) goto L7;
        YYLinearLayout r6 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r6, "lyMallCommodity");
        k.J(r6);
        YYTextView r7 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r7, "tvEmptyStatus");
        k.Y(r7);
        r0.k.setCompoundDrawablesWithIntrinsicBounds(null, x0.e(R.drawable.dress_wish_list_empty_icon), null, null);
    L8:
        r0.j.setText(x0.k(R.string.dress_collect_wish_list_user_like));
        goto L9
    L7:
        YYLinearLayout r8 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r8, "lyMallCommodity");
        k.Y(r8);
        YYTextView r9 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r9, "tvEmptyStatus");
        k.E(r9);
    L9:
        this.p.d(r4.getShoppingCartListData().d());
    }

    public final void D(@Nullable DialogInterface.OnKeyListener r1) {
        this.o = r1;
    }

    public final void E(@Nullable View.OnClickListener r1) {
        this.n = r1;
    }

    public final void G(@NotNull UserInfoKS r5) {
        Intrinsics.checkNotNullParameter(r5, "user");
        f0 r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5.avatar3d) == true) goto L7;
        String r1 = r5.avatar3d;
    L8:
        com.yy.base.imageloader.g.C(r0.c, r1, 70, 70);
        r0.l.setText(r5.nick);
        if (r5.uid != com.yy.appbase.account.b.n()) goto L11;
        boolean r6 = true;
    L12:
        this.r = r6;
        return;
    L11:
        r6 = false;
        goto L12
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
        final f0 r0 = h();
        if (r0 == null) goto L8;
        r0.i.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r0.i.setOnClickListener(new d(this, r0));
        r0.m.setOnClickListener(new e(r4));
    L8:
        r4.setOnKeyListener(new b(this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        this.p.a();
    }
}
