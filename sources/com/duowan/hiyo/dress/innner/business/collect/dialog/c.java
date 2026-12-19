package com.duowan.hiyo.dress.innner.business.collect.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.duowan.hiyo.dress.databinding.e0;
import com.duowan.hiyo.dress.innner.business.collect.bean.DressCollectionData;
import com.duowan.hiyo.dress.innner.business.collect.dialog.list.DressCollectWishContentView;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends com.yy.framework.core.ui.dialog.frame.b<e0> {

    @Nullable
    private View.OnClickListener n;

    @Nullable
    private DialogInterface.OnKeyListener o;

    @NotNull
    private final com.yy.base.event.kvo.helper.a p;

    @Nullable
    private WeakReference<com.duowan.hiyo.dress.innner.business.shopcart.data.b> q;
    private boolean r;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<c, e0> {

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
        public /* bridge */ /* synthetic */ c a() {
            return l();
        }

        @NotNull
        public c l() {
            c r0 = new c();
            f(-1);
            e(-1);
            j(R.style.cTransparentDialog);
            d(17);
            g(-1.0f);
            e0 r1 = e0.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull c r2, @NotNull e0 r3) {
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
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(@Nullable DialogInterface r2, int r3, @Nullable KeyEvent r4) {
            if (c.y(this.a) == null) goto L6;
            DialogInterface.OnKeyListener r0 = c.y(this.a);
            Intrinsics.e(r0);
            return r0.onKey(r2, r3, r4);
        L6:
            return false;
        }
    }

    public c() {
        super(g.J1);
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
        e0 r3 = h();
        if (r3 == null) goto L13;
        r3.f.f(r2, r4);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @SuppressLint({"SetTextI18n"})
    private final void F() {
        e0 r0 = h();
        if (r0 == null) goto L28;
        YYTextView r1 = r0.g;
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

    public static /* synthetic */ void w(Dialog r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void x(c r0, e0 r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ DialogInterface.OnKeyListener y(c r0) {
        return r0.o;
    }

    private static final void z(c r0, e0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$viewBinding");
        View.OnClickListener r3 = r0.n;
        if (r3 == null) goto L6;
        r3.onClick(r1.b());
        return;
    }

    public final void C(@NotNull DressCollectionData r11, @NotNull com.duowan.hiyo.dress.innner.business.mall.a r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r12, "behavior");
        this.q = new WeakReference(r11.getShoppingCartListData());
        e0 r0 = h();
        if (r0 == null) goto L14;
        r0.f.d(r12, false);
        r0.f.setCollectWishData(r11.getMallData());
        int r13 = r0.f.getListDataCount();
        DressCollectWishContentView r4 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r4, "rvMallCommodityList");
        if (r13 != 0) goto L7;
        k.E(r4);
        r0.i.setCompoundDrawablesWithIntrinsicBounds(null, x0.e(R.drawable.dress_wish_list_empty_icon), null, null);
        YYTextView r3 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r3, "tvEmptyStatus");
        k.Y(r3);
    L8:
        String r14 = String.valueOf(r13);
        String r1 = x0.l(R.string.dress_collect_wish_list_num_content, new Object[]{r14});
        Intrinsics.checkNotNullExpressionValue(r1, "text");
        int r2 = h.h0(r1, r14, 0, false, 6, null);
        if (r2 >= 0) goto L11;
    L13:
        r0.h.setText(r1);
        goto L14
    L11:
        if (r2 >= r1.length()) goto L13;
        SpannableString r5 = new SpannableString(r1);
        r5.setSpan(new ForegroundColorSpan(i.e("#FFC500")), r2, r14.length() + r2, 33);
        r0.h.setText(r5);
        goto L14
    L7:
        k.Y(r4);
        YYTextView r6 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r6, "tvEmptyStatus");
        k.E(r6);
    L14:
        this.p.d(r11.getShoppingCartListData().d());
    }

    public final void D(@Nullable DialogInterface.OnKeyListener r1) {
        this.o = r1;
    }

    public final void E(@Nullable View.OnClickListener r1) {
        this.n = r1;
    }

    public final void G(@NotNull UserInfoKS r5) {
        Intrinsics.checkNotNullParameter(r5, "user");
        e0 r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5.avatar3d) == true) goto L7;
        String r1 = r5.avatar3d;
    L8:
        com.yy.base.imageloader.g.C(r0.d, r1, 70, 70);
        r0.j.setText(r5.nick);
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
        final e0 r0 = h();
        if (r0 == null) goto L8;
        r0.g.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        YYTextView r1 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.tvDesc");
        k.H(r1);
        r0.g.setOnClickListener(new com.duowan.hiyo.dress.innner.business.collect.dialog.a(this, r0));
        r0.b.setOnClickListener(new com.duowan.hiyo.dress.innner.business.collect.dialog.b(r4));
    L8:
        r4.setOnKeyListener(new b(this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        this.p.a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void n(@NotNull WindowManager.LayoutParams r2) {
        Intrinsics.checkNotNullParameter(r2, "layoutParams");
        r2.horizontalMargin = 0.0f;
        r2.verticalMargin = 0.0f;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void t(@NotNull Window r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        r2.getDecorView().setPadding(0, 0, 0, 0);
    }
}
