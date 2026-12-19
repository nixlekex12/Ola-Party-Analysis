package com.yy.hiyo.tools.revenue.giftmenuv2.longclick;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.i;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.k;
import com.yy.weight.bubble.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends YYFrameLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a a;

    @Nullable
    private k b;

    @NotNull
    private final List<GiftItemView> c;

    @Nullable
    private YYLinearLayout d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public d(@NotNull Context r2, @NotNull com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        this.c = new ArrayList();
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(i.e("#000000"));
    }

    private final View gc(List<PackageGiftInfo> r7, BubbleStyle.ArrowDirection r8) {
        View r0 = View.inflate(getContext(), R.layout.gift_menu_container, null);
        this.d = (YYLinearLayout) r0.findViewById(R.id.item_container);
        BubbleLinearLayout r1 = (BubbleLinearLayout) r0.findViewById(R.id.seat_bubble);
        Intrinsics.checkNotNullExpressionValue(r1, "bubble");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L20;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        if (r8 != BubbleStyle.ArrowDirection.Down) goto L7;
        ((ViewGroup.MarginLayoutParams) r3).bottomMargin = CommonExtensionsKt.d(5).intValue();
    L8:
        r1.setLayoutParams(r3);
        r1.setFillColor(Color.parseColor("#e6272735"));
        r1.setCornerRadius(CommonExtensionsKt.d(10).floatValue());
        int r9 = CommonExtensionsKt.d(90).intValue();
        Iterator<PackageGiftInfo> r10 = r7.iterator();
    L10:
        if (r10.hasNext() == false) goto L14;
        PackageGiftInfo r4 = r10.next();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        GiftItemView r6 = new GiftItemView(r5, this.a);
        r6.setData(r4);
        this.c.add(r6);
        YYLinearLayout r11 = this.d;
        if (r11 == null) goto L10;
        r11.addView(r6, -1, r9);
        goto L10
    L14:
        YYLinearLayout r12 = this.d;
        if (r12 == null) goto L17;
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        r12.addView(new c(r13, this.a), -1, r9);
    L17:
        Intrinsics.checkNotNullExpressionValue(r0, "contentView");
        return r0;
    L7:
        ((ViewGroup.MarginLayoutParams) r3).topMargin = CommonExtensionsKt.d(5).intValue();
        goto L8
    L20:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final void clear() {
        this.b = null;
        this.c.clear();
        this.d = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc() {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.lc();
        return;
    }

    public final void jc(@NotNull List<PackageGiftInfo> r3, @NotNull View r4, @NotNull ViewGroup r5, @NotNull BubbleStyle.ArrowDirection r6, @NotNull l r7) {
        Intrinsics.checkNotNullParameter(r3, "menus");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "parentView");
        Intrinsics.checkNotNullParameter(r6, "arrow");
        Intrinsics.checkNotNullParameter(r7, "listener");
        if (this.b != null) goto L6;
        View r8 = gc(r3, r6);
        View r0 = r8.findViewById(R.id.seat_bubble);
        Intrinsics.checkNotNullExpressionValue(r0, "contentView.findViewById(R.id.seat_bubble)");
        k r1 = new k(r8, (BubbleLinearLayout) r0);
        this.b = r1;
        Intrinsics.e(r1);
        r1.setOnDismissListener(r7);
        k r9 = this.b;
        Intrinsics.e(r9);
        r9.Ac(r4, r5, r6);
        return;
    }
}
