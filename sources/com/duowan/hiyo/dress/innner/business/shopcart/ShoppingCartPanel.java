package com.duowan.hiyo.dress.innner.business.shopcart;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ShoppingCartPanel {

    @Nullable
    private ShoppingCartLayout a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public ShoppingCartPanel() {
        this.b = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void a(Function1 r0, ShoppingCartPanel r1, View r2) {
        g(r0, r1, r2);
    }

    public static final /* synthetic */ void b(ShoppingCartPanel r0, ShoppingCartLayout r1) {
        r0.a = r1;
    }

    private final void c(ShoppingCartData r5) {
        this.b.a();
        Iterator<T> r0 = r5.getCartList().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        CartItem r1 = (CartItem) r0.next();
        this.b.e(String.valueOf(r1.getId()), r1.getSelected());
        goto L4
    L6:
        this.b.d(r5);
    }

    public static /* synthetic */ void f(ShoppingCartPanel r6, ViewGroup r7, ShoppingCartData r8, boolean r9, String r10, Function1 r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L5;
        boolean r3 = false;
    L7:
        if ((r12 & 8) == 0) goto L9;
        r10 = com.duowan.hiyo.dress.innner.business.hiido.e.a.p();
    L9:
        r6.e(r7, r8, r3, r10, r11);
        return;
    L5:
        r3 = r9;
        goto L7
    }

    private static final void g(Function1 r0, ShoppingCartPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$onClick");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.invoke(r1.a);
    }

    @KvoMethodAnnotation(name = "kvo_cartList", sourceClass = ShoppingCartData.class)
    private final void onCartChanged(com.yy.base.event.kvo.b r1) {
        ShoppingCartLayout r2 = this.a;
        if (r2 == null) goto L6;
        r2.Bc();
        return;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    private final void onSelectedChanged(com.yy.base.event.kvo.b r1) {
        ShoppingCartLayout r2 = this.a;
        if (r2 == null) goto L6;
        r2.Ac();
        return;
    }

    public final boolean d() {
        ShoppingCartLayout r0 = this.a;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.wc() == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final void e(@NotNull final ViewGroup r9, @NotNull ShoppingCartData r10, boolean r11, @NotNull String r12, @NotNull final Function1<? super ShoppingCartLayout, Unit> r13) {
        Intrinsics.checkNotNullParameter(r9, "rootView");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r12, "route");
        Intrinsics.checkNotNullParameter(r13, "onClick");
        ShoppingCartLayout r0 = this.a;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isAttachToWindow());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.context");
        final ShoppingCartLayout r3 = new ShoppingCartLayout(r2, r11, r12, null, 8, null);
        r3.setOnHideClick(new ShoppingCartPanel$openCart$1(r9, r3, this));
        r9.addView(r3, -1, -1);
        this.a = r3;
        r3.xc(r10, new m(r13, this));
        c(r10);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.t0(r12);
        return;
    L5:
        r1 = null;
        goto L7
    }
}
