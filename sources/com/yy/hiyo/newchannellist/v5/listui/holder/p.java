package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.b0;
import com.yy.weight.image.RoundedImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class p extends m<com.yy.hiyo.newchannellist.n> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.l c;
    private final int d;

    public p(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r4, @NotNull com.yy.hiyo.newchannellist.databinding.l r5) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r6 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.root");
        super(r6, r4);
        this.c = r5;
        this.d = com.yy.base.imageloader.o.s((int) (((double) (a1.f().m() - w0.d(40))) * 0.5d), true);
        FontUtils.d(r5.t, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r5.r, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r5.s, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
    }

    public /* synthetic */ p(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.l r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.l.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2, r3);
    }

    private final void E(List<String> r13) {
        RoundedImageView r0 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivHeaderBig");
        com.yy.weight.extensions.k.J(r0);
        RoundedImageView r1 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivHeaderBigOne");
        com.yy.weight.extensions.k.J(r1);
        RoundedImageView r2 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.ivHeaderBigTwo");
        com.yy.weight.extensions.k.J(r2);
        RoundedImageView r3 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivHeaderSmallThree");
        com.yy.weight.extensions.k.J(r3);
        RoundedImageView r4 = this.c.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivHeaderSmallFour");
        com.yy.weight.extensions.k.J(r4);
        RoundedImageView r5 = this.c.m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivHeaderSmallOne");
        com.yy.weight.extensions.k.J(r5);
        RoundedImageView r6 = this.c.o;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivHeaderSmallTwo");
        com.yy.weight.extensions.k.J(r6);
        if (r13.isEmpty() == false) goto L5;
        return;
    L5:
        int r7 = com.yy.base.imageloader.o.s(330, true);
        int r9 = com.yy.base.imageloader.o.s(155, true);
        int r10 = r13.size();
        if (r10 != 1) goto L8;
        com.yy.base.imageloader.g.C(this.c.i, r13.get(0), com.yy.base.imageloader.o.s(500, true), com.yy.base.imageloader.o.s(600, true));
        RoundedImageView r14 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivHeaderBig");
    L16:
        com.yy.weight.extensions.k.Y(r14);
        return;
    L8:
        if (r10 != 2) goto L10;
        com.yy.base.imageloader.g.C(this.c.j, r13.get(0), r9, r7);
        com.yy.base.imageloader.g.C(this.c.k, r13.get(1), r9, r7);
        RoundedImageView r15 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivHeaderBigOne");
        com.yy.weight.extensions.k.Y(r15);
        r14 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivHeaderBigTwo");
        goto L16
    L10:
        if (r10 == 3) goto L12;
        com.yy.base.imageloader.g.C(this.c.m, r13.get(0), r9, r9);
        com.yy.base.imageloader.g.C(this.c.o, r13.get(1), r9, r9);
        com.yy.base.imageloader.g.C(this.c.n, r13.get(2), r9, r9);
        com.yy.base.imageloader.g.C(this.c.l, r13.get(3), r9, r9);
        RoundedImageView r16 = this.c.m;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.ivHeaderSmallOne");
        com.yy.weight.extensions.k.Y(r16);
        RoundedImageView r17 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.ivHeaderSmallThree");
    L13:
        com.yy.weight.extensions.k.Y(r17);
        RoundedImageView r18 = this.c.o;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.ivHeaderSmallTwo");
        com.yy.weight.extensions.k.Y(r18);
        r14 = this.c.l;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivHeaderSmallFour");
        goto L16
    L12:
        com.yy.base.imageloader.g.C(this.c.j, r13.get(0), r9, r7);
        com.yy.base.imageloader.g.C(this.c.o, r13.get(1), r9, r9);
        com.yy.base.imageloader.g.C(this.c.l, r13.get(2), r9, r9);
        r17 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.ivHeaderBigOne");
        goto L13
    }

    private final void F(b0 r6, boolean r7) {
        GradientDrawable r0 = null;
        boolean r1 = true;
        if (r7 == true) goto L5;
        Drawable r8 = this.c.q.getBackground();
        if ((r8 instanceof GradientDrawable) == false) goto L30;
        r0 = (GradientDrawable) r8;
    L30:
        if (r0 == null) goto L33;
        r0.setColor(0);
    L33:
        if (r6.c().length() == 0) goto L36;
        r1 = false;
    L36:
        YYTextView r9 = this.c.s;
        int r10 = this.d;
        if (r1 == true) goto L40;
        r10 = r10 - w0.d(14.0f);
    L40:
        r9.setMaxWidth(r10);
        return;
    L5:
        if (r6.g().length() <= 0) goto L7;
        boolean r11 = true;
    L8:
        int r3 = -1073741825;
        if (r11 == false) goto L14;
        r3 = com.yy.base.utils.i.e(r6.g());     // Catch: Exception -> L12
    L14:
        if (r6.f().length() <= 0) goto L16;
        boolean r12 = true;
    L17:
        if (r12 == true) goto L42;
    L21:
        int r13 = 0;
    L22:
        this.c.s.setTextColor(r3);
        Drawable r4 = this.c.q.getBackground();
        if ((r4 instanceof GradientDrawable) == false) goto L25;
        r0 = (GradientDrawable) r4;
    L25:
        if (r0 == null) goto L33;
        r0.setColor(r13);
        goto L33
    L42:
        r13 = com.yy.base.utils.i.e(r6.f());     // Catch: Exception -> L20
    L16:
        r12 = false;
        goto L17
    L7:
        r11 = false;
        goto L8
    }

    public void D(@NotNull com.yy.hiyo.newchannellist.n r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        RecycleImageView r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        A(r0, r10.K());
        this.c.b.setData(r10.M());
        this.c.r.setText(String.valueOf(r10.J()));
        this.c.t.setText(r10.L());
        ArrayList r1 = new ArrayList();
        r1.addAll(r10.I());
        r1.addAll(r10.G());
        E(r1);
        if (r10.a().d().length() != 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L15;
        if (r10.a().c().length() != 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L15;
        YYConstraintLayout r4 = this.c.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.reasonLy");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.c.s;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvReasion");
        com.yy.weight.extensions.k.E(r5);
        RecycleImageView r6 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.imgReasion");
        com.yy.weight.extensions.k.E(r6);
    L21:
        F(r10.a(), false);
    L30:
        this.c.d.b(r10, false);
        return;
    L11:
        r3 = false;
    L15:
        if (r10.a().d().length() != 0) goto L17;
        boolean r7 = true;
    L19:
        if (r7 == false) goto L23;
        YYConstraintLayout r8 = this.c.q;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r8);
        YYTextView r9 = this.c.s;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvReasion");
        com.yy.weight.extensions.k.E(r9);
        RecycleImageView r11 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.imgReasion");
        com.yy.weight.extensions.k.Y(r11);
        com.yy.base.imageloader.g.C(this.c.g, r10.a().c(), 12, 14);
        goto L21
    L23:
        if (r10.a().c().length() != 0) goto L25;
        boolean r12 = true;
    L26:
        if (r12 == false) goto L28;
        YYConstraintLayout r13 = this.c.q;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r13);
        RecycleImageView r14 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.imgReasion");
        com.yy.weight.extensions.k.E(r14);
        this.c.s.setText(r10.a().d());
        YYTextView r15 = this.c.s;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvReasion");
        com.yy.weight.extensions.k.Y(r15);
    L29:
        F(r10.a(), true);
        goto L30
    L28:
        this.c.s.setText(r10.a().d());
        YYTextView r16 = this.c.s;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvReasion");
        com.yy.weight.extensions.k.Y(r16);
        RecycleImageView r17 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.imgReasion");
        com.yy.weight.extensions.k.Y(r17);
        YYConstraintLayout r18 = this.c.q;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r18);
        com.yy.base.imageloader.g.C(this.c.g, r10.a().c(), 12, 14);
        goto L29
    L25:
        r12 = false;
        goto L26
    L17:
        r7 = false;
        goto L19
    L5:
        r2 = false;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.newchannellist.n) r1);
    }
}
