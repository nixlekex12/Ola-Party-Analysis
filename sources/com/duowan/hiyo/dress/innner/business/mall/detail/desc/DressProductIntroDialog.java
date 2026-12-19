package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.d;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressProductIntroDialog extends com.yy.framework.core.ui.dialog.frame.b<d> {

    @NotNull
    private List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> n;

    @Nullable
    private Function1<? super CommodityItem, Unit> o;

    @Nullable
    private CommodityItem p;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<DressProductIntroDialog, d> {

        @NotNull
        private final Context l;

        @Nullable
        private Function1<? super CommodityItem, Unit> m;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ DressProductIntroDialog a() {
            return l();
        }

        @NotNull
        public DressProductIntroDialog l() {
            DressProductIntroDialog r0 = new DressProductIntroDialog();
            f(-2);
            j(R.style.normal_yydialog);
            d(17);
            d r1 = d.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull DressProductIntroDialog r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.z(this.m);
        }

        @NotNull
        public final a n(@NotNull Function1<? super CommodityItem, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    public DressProductIntroDialog() {
        super(g.D1);
        this.n = new ArrayList();
    }

    public static final /* synthetic */ CommodityItem w(DressProductIntroDialog r0) {
        return r0.p;
    }

    public static final /* synthetic */ Function1 x(DressProductIntroDialog r0) {
        return r0.o;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r8) {
        super.init(r8);
        if (r8 != null) goto L5;
        return;
    L5:
        r8.setCanceledOnTouchOutside(true);
        r8.setCancelable(true);
        d r0 = h();
        if (r0 == null) goto L11;
        YYTextView r1 = r0.f;
        if (r1 == null) goto L12;
        k.k(r1, 0, new AnonymousClass1(this, r8), 1, null);
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        d r0 = h();
        if (r0 == null) goto L8;
        DressProductIntroBanner r1 = r0.b;
        if (r1 == null) goto L9;
        r1.destroy();
        return;
    L9:
        return;
    }

    public final void y(long r6, @NotNull CommodityItem r8) {
        Intrinsics.checkNotNullParameter(r8, "commodity");
        this.p = r8;
        int r0 = w0.d(250.0f);
        this.n.addAll(com.duowan.hiyo.dress.innner.business.mall.detail.desc.a.a.a(r8, r0, (int) ((r0 * 17) / 33)));
        d r1 = h();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r6 <= 86400) goto L7;
        long r7 = r6 / ((long) 86400);
    L8:
        r1.c.setText(x0.l(R.string.dress_product_intro_desc, new Object[]{Long.valueOf(r7), r8.getCommodityName()}));
        r1.b.Bc(this.n, true);
        return;
    L7:
        r7 = 1;
        goto L8
    }

    public final void z(@Nullable Function1<? super CommodityItem, Unit> r1) {
        this.o = r1;
    }
}
