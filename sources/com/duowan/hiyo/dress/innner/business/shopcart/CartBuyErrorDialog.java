package com.duowan.hiyo.dress.innner.business.shopcart;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class CartBuyErrorDialog extends YYFrameLayout {
    private final boolean a;

    @NotNull
    private final com.duowan.hiyo.dress.databinding.i b;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            float r6 = 10;
            r2.bottom = w0.d(r6);
            r2.left = w0.d(r6);
            r2.right = w0.d(r6);
        }
    }

    @JvmOverloads
    public CartBuyErrorDialog(@NotNull Context r3, boolean r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r5);
        this.a = r4;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.dress.databinding.i r8 = com.duowan.hiyo.dress.databinding.i.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Dre…ilDialogBinding::inflate)");
        this.b = r8;
        setAlpha(0.0f);
        setOnClickListener(new com.duowan.hiyo.dress.innner.business.shopcart.a());
        r8.b.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.duowan.hiyo.dress.databinding.i.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ CartBuyErrorDialog(Context r1, boolean r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(CartBuyErrorDialog r0) {
        qc(r0);
    }

    public static /* synthetic */ void hc(View r0) {
        mc(r0);
    }

    public static /* synthetic */ void jc(CartBuyErrorDialog r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void lc(CartBuyErrorDialog r0, View r1) {
        wc(r0, r1);
    }

    private static final void mc(View r0) {
    }

    private static final void pc(CartBuyErrorDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.duowan.hiyo.dress.innner.business.hiido.e.a.a(r1.a, ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
    }

    private static final void qc(CartBuyErrorDialog r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i) ServiceManagerProxy.getService(i.class)).aL(r2);
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private static final void wc(CartBuyErrorDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.hide();
        com.duowan.hiyo.dress.innner.business.hiido.e.m0(com.duowan.hiyo.dress.innner.business.hiido.e.a, "buy_surplus_goods_click", null, 2, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        ViewCompat.e(this).b(0.0f).r(new d(this)).o();
    }

    public final void uc(@NotNull List<String> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "dressIcons");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(r4);
        CommonExtensionsKt.s(r0, String.class, CartBuyErrorDialog$setData$1.INSTANCE);
        this.b.d.setAdapter(r0);
        this.b.d.addItemDecoration(new a());
        this.b.c.setOnClickListener(new c(this));
        if (TextUtils.isEmpty(r5) == true) goto L6;
        this.b.f.setText(r5);
    L6:
        if ((!r4.isEmpty()) == true) goto L8;
    L12:
        ViewGroup.LayoutParams r6 = this.b.d.getLayoutParams();
        if (r6 == null) goto L18;
        r6.width = -2;
        this.b.d.setLayoutParams(r6);
        return;
    L18:
        return;
    L8:
        if (r4.size() >= 3) goto L12;
        ViewGroup.LayoutParams r7 = this.b.d.getLayoutParams();
        if (r7 == null) goto L16;
        r7.width = CommonExtensionsKt.d(80).intValue() * r4.size();
        this.b.d.setLayoutParams(r7);
        return;
    }

    public final void xc(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "failReason");
        ((i) ServiceManagerProxy.getService(i.class)).kt(this);
        ViewCompat.e(this).b(1.0f).o();
        com.duowan.hiyo.dress.innner.business.hiido.e.a.b(this.a, r4, ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
    }
}
