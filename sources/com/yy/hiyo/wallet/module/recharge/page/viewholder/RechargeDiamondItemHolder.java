package com.yy.hiyo.wallet.module.recharge.page.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeDiamondItemHolder extends b {

    @NotNull
    public static final a x = null;

    @NotNull
    private final int[] q;

    @NotNull
    private String r;
    private boolean s;

    @NotNull
    private final j t;

    @NotNull
    private final j u;

    @NotNull
    private final j v;

    @NotNull
    private final j w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        x = new a(null);
    }

    public RechargeDiamondItemHolder(@NotNull final View r2, int r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r4);
        this.q = new int[]{R.drawable.icon_diamond_01, R.drawable.icon_diamond_02, R.drawable.icon_diamond_03, R.drawable.icon_diamond_04, R.drawable.icon_diamond_05, R.drawable.icon_diamond_06};
        this.r = "";
        this.t = k.b(new RechargeDiamondItemHolder$tvOffersRate$2(r2));
        this.u = k.b(new RechargeDiamondItemHolder$tvAdd$2(r2));
        this.v = k.b(new RechargeDiamondItemHolder$labelImg$2(r2));
        this.w = k.b(new RechargeDiamondItemHolder$tvLabel$2(r2));
        this.b.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        ViewGroup.LayoutParams r5 = this.m.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        if (r3 != 6) goto L6;
        r6.B = "34:5";
        this.m.setLayoutParams(r6);
        this.b.setTextSize(19.0f);
        return;
    }

    private final YYTextView A() {
        return (YYTextView) this.u.getValue();
    }

    private final YYTextView B() {
        return (YYTextView) this.w.getValue();
    }

    private final YYTextView C() {
        return (YYTextView) this.t.getValue();
    }

    private final RecycleImageView z() {
        return (RecycleImageView) this.v.getValue();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.viewholder.b
    public void t(int r7, @Nullable ProductItemInfo r8) {
        super.t(r7, r8);
        if (r8 == null) goto L7;
        com.yy.hiyo.wallet.base.pay.bean.b r0 = r8.getProductItemExpand();
        if (r0 == null) goto L7;
        String r1 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r1, "it.flatCornerIcon");
        this.r = r1;
        this.s = r0.h();
    L7:
        Integer r2 = null;
        if (TextUtils.isEmpty(this.r) == true) goto L15;
        g.R(z(), this.r, -1);
        z().setVisibility(0);
        YYTextView r3 = B();
        if (r8 == null) goto L14;
        com.yy.hiyo.wallet.base.pay.bean.b r4 = r8.getProductItemExpand();
        if (r4 == null) goto L14;
        String r5 = r4.c();
    L16:
        r3.setText(r5);
        if (r7 >= 0) goto L19;
    L21:
        boolean r6 = false;
    L22:
        if (r6 == false) goto L25;
        this.c.setImageResource(this.q[r7]);
    L25:
        if (this.s == true) goto L27;
    L29:
        if (r8 == null) goto L31;
        int r9 = r8.offersType;
    L32:
        if (r9 != 1) goto L34;
        C().setVisibility(0);
        A().setVisibility(0);
        if (r8 == null) goto L46;
        C().setText(String.valueOf(Math.abs(((long) r8.offersRate) * r8.destAmount)));
        return;
    L46:
        return;
    L34:
        if (r9 != 2) goto L28;
        C().setVisibility(0);
        A().setVisibility(0);
        YYTextView r10 = C();
        if (r8 == null) goto L39;
        r2 = Integer.valueOf(r8.offersRate);
    L39:
        r10.setText(String.valueOf(r2));
        return;
    L28:
        C().setVisibility(8);
        A().setVisibility(8);
        return;
    L31:
        r9 = 0;
        goto L32
    L27:
        if (u(r8) == false) goto L29;
    L19:
        if (r7 >= 6) goto L21;
        r6 = true;
    L14:
        r5 = null;
        goto L16
    L15:
        z().setVisibility(8);
        r3 = B();
        r5 = "";
        goto L16
    }
}
