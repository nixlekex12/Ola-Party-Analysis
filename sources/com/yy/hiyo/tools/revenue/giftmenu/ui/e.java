package com.yy.hiyo.tools.revenue.giftmenu.ui;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends YYFrameLayout {

    @Nullable
    private com.yy.hiyo.tools.revenue.giftmenu.callback.a a;

    @Nullable
    private com.yy.weight.bubble.g b;

    @NotNull
    private final List<GiftMenuItemView> c;

    @Nullable
    private YYLinearLayout d;

    @Nullable
    private String f;

    @Nullable
    private Runnable g;

    @Nullable
    private Runnable h;

    @NotNull
    private final a i;

    public static final class a implements com.yy.hiyo.tools.revenue.giftmenu.callback.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
        public void Wb() {
            com.yy.hiyo.tools.revenue.giftmenu.callback.a r0 = e.mc(this.a);
            if (r0 == null) goto L6;
            r0.Wb();
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
        public void onHidden() {
            com.yy.hiyo.tools.revenue.giftmenu.callback.a r0 = e.mc(this.a);
            if (r0 == null) goto L6;
            r0.onHidden();
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
        public void w0(@NotNull PackageGiftInfo r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            com.yy.hiyo.tools.revenue.giftmenu.callback.a r0 = e.mc(this.a);
            if (r0 == null) goto L6;
            r0.w0(r3);
        L6:
            if (e.pc(this.a) == null) goto L9;
            e.qc(this.a, 5000);
            return;
        }
    }

    public e(@NotNull Context r2, @Nullable com.yy.hiyo.tools.revenue.giftmenu.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r3;
        this.c = new ArrayList();
        this.i = new a(this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    private final void Ac() {
        Runnable r0 = this.g;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.g = null;
    }

    public static /* synthetic */ void Cc(e r6, List r7, View r8, BubbleStyle.ArrowDirection r9, long r10, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = 0;
    L5:
        r6.Bc(r7, r8, r9, r10);
    }

    private static final void Ec(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wc();
    }

    private static final void Fc(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setVisibility(0);
        r1.invalidate();
    }

    private static final void Ic(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.appbase.account.a.a().getBoolean("key_gift_menu_guide", false) == true) goto L8;
        GiftMenuItemView r4 = (GiftMenuItemView) r.j0(r3.c);
        if (r4 == null) goto L9;
        r4.z3();
        return;
    L9:
        return;
    }

    private final void Jc(long r4) {
        xc();
        if (r4 > 0) goto L5;
        return;
    L5:
        Runnable r0 = new d(this);
        this.h = r0;
        u.V(r4, r0);
    }

    private static final void Kc(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wc();
    }

    public static /* synthetic */ void gc(e r0) {
        Kc(r0);
    }

    public static /* synthetic */ void hc(e r0) {
        Fc(r0);
    }

    public static /* synthetic */ void jc(e r0) {
        Ic(r0);
    }

    public static /* synthetic */ void lc(e r0) {
        Ec(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.giftmenu.callback.a mc(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ Runnable pc(e r0) {
        return r0.h;
    }

    public static final /* synthetic */ void qc(e r0, long r1) {
        r0.Jc(r1);
    }

    private final View uc(List<PackageGiftInfo> r10, BubbleStyle.ArrowDirection r11) {
        View r0 = View.inflate(getContext(), R.layout.gift_menu_container, null);
        this.d = (YYLinearLayout) r0.findViewById(R.id.item_container);
        BubbleLinearLayout r1 = (BubbleLinearLayout) r0.findViewById(R.id.seat_bubble);
        Intrinsics.checkNotNullExpressionValue(r1, "bubble");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L34;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        if (r11 != BubbleStyle.ArrowDirection.Down) goto L7;
        ((ViewGroup.MarginLayoutParams) r3).bottomMargin = CommonExtensionsKt.d(5).intValue();
    L8:
        r1.setLayoutParams(r3);
        r1.setFillColor(Color.parseColor("#e6272735"));
        r1.setCornerRadius(CommonExtensionsKt.d(10).floatValue());
        if (TextUtils.isEmpty(this.f) == true) goto L11;
        int r4 = 100;
    L12:
        int r5 = CommonExtensionsKt.d(Integer.valueOf(r4)).intValue();
        Iterator<PackageGiftInfo> r12 = r10.iterator();
    L14:
        if (r12.hasNext() == false) goto L18;
        PackageGiftInfo r6 = r12.next();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        GiftMenuItemView r8 = new GiftMenuItemView(r7, this.i, r11);
        r8.setData(r6);
        this.c.add(r8);
        YYLinearLayout r9 = this.d;
        if (r9 == null) goto L14;
        r9.addView(r8, -1, r5);
        goto L14
    L18:
        String r13 = this.f;
        if (r13 == null) goto L31;
        YYTextView r14 = (YYTextView) r0.findViewById(R.id.item_container_tips_tv);
        if (r14 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById<YYTextView>…d.item_container_tips_tv)");
        ViewGroup.LayoutParams r15 = r14.getLayoutParams();
        if (r15 == null) goto L30;
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r15;
        if (r11 != BubbleStyle.ArrowDirection.Up) goto L27;
        int r17 = 10;
    L28:
        ((ViewGroup.MarginLayoutParams) r16).topMargin = CommonExtensionsKt.d(r17).intValue();
        r14.setLayoutParams(r16);
        r14.setText(r13);
        k.Y(r14);
        goto L31
    L27:
        r17 = 5;
        goto L28
    L30:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L31:
        Intrinsics.checkNotNullExpressionValue(r0, "contentView");
        return r0;
    L11:
        r4 = 90;
        goto L12
    L7:
        ((ViewGroup.MarginLayoutParams) r3).topMargin = CommonExtensionsKt.d(5).intValue();
        goto L8
    L34:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final void xc() {
        Runnable r0 = this.h;
        if (r0 == null) goto L6;
        u.Y(r0);
        this.h = null;
        return;
    }

    public final void Bc(@NotNull List<PackageGiftInfo> r3, @NotNull View r4, @NotNull BubbleStyle.ArrowDirection r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "menus");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "arrow");
        if (this.b == null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L7;
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(this);
    L7:
        View r7 = uc(r3, r5);
        View r1 = r7.findViewById(R.id.seat_bubble);
        Intrinsics.checkNotNullExpressionValue(r1, "contentView.findViewById(R.id.seat_bubble)");
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(this, (BubbleLinearLayout) r1);
        this.b = r2;
        Intrinsics.e(r2);
        r2.setOnDismissListener(new com.yy.hiyo.tools.revenue.giftmenu.ui.a(this));
        setVisibility(4);
        addView(r7, -2, -2);
        com.yy.weight.bubble.g r8 = this.b;
        Intrinsics.e(r8);
        r8.r(r4, r5, com.yy.appbase.f.B);
        postDelayed(new b(this), 100);
        if (r6 != 0) goto L10;
        Runnable r9 = new c(this);
        this.g = r9;
        u.X(r9, 1000);
        return;
    L10:
        Jc(r6);
    }

    public final void Mc(@NotNull List<PackageGiftInfo> r6) {
        Intrinsics.checkNotNullParameter(r6, "filterGift");
        Iterator<T> r0 = this.c.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        GiftMenuItemView r4 = (GiftMenuItemView) r2;
        if (r1 >= r6.size()) goto L11;
        r4.setData(r6.get(r1));
    L14:
        r1 = r3;
        goto L4
    L11:
        YYLinearLayout r5 = this.d;
        if (r5 == null) goto L14;
        r5.removeView(r4);
        goto L14
    }

    public final void destroy() {
        Ac();
        xc();
        this.a = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xc();
    }

    public final void setTips(@Nullable String r1) {
        this.f = r1;
    }

    public final void wc() {
        xc();
        Ac();
        com.yy.weight.bubble.g r0 = this.b;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.b = null;
        this.c.clear();
        this.d = null;
        this.i.onHidden();
    }
}
