package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class o extends m<com.yy.hiyo.newchannellist.m> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.k c;
    private final int d;

    public o(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r4, @NotNull com.yy.hiyo.newchannellist.databinding.k r5) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r6 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.root");
        super(r6, r4);
        this.c = r5;
        this.d = com.yy.base.imageloader.o.s((int) (((double) (a1.f().m() - w0.d(40))) * 0.5d), true);
        FontUtils.d(r5.o, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r5.m, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r5.n, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
    }

    public /* synthetic */ o(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.k r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.k.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    private final void E(b0 r6, boolean r7) {
        GradientDrawable r0 = null;
        boolean r1 = true;
        if (r7 == true) goto L5;
        Drawable r8 = this.c.k.getBackground();
        if ((r8 instanceof GradientDrawable) == false) goto L30;
        r0 = (GradientDrawable) r8;
    L30:
        if (r0 == null) goto L33;
        r0.setColor(0);
    L33:
        if (r6.c().length() == 0) goto L36;
        r1 = false;
    L36:
        YYTextView r9 = this.c.n;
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
        this.c.n.setTextColor(r3);
        Drawable r4 = this.c.k.getBackground();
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

    public void D(@NotNull com.yy.hiyo.newchannellist.m r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        RecycleImageView r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        A(r0, r10.L());
        ImageData.c r1 = com.yy.base.imageloader.g.s0(this.c.c, r10.H());
        int r2 = this.d;
        r1.y(r2, (int) (r2 * 1.46f)).h(R.drawable.shape_bg_e2e5eb).m();
        this.c.m.setText(String.valueOf(r10.I()));
        this.c.o.setText(r10.N());
        this.c.b.setData(r10.O());
        this.c.l.setData(r10.w());
        if (r10.a().d().length() != 0) goto L5;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L15;
        if (r10.a().c().length() != 0) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L15;
        YYConstraintLayout r5 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.reasonLy");
        com.yy.weight.extensions.k.E(r5);
        YYTextView r6 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvReasion");
        com.yy.weight.extensions.k.E(r6);
        RecycleImageView r7 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.imgReasion");
        com.yy.weight.extensions.k.E(r7);
    L21:
        E(r10.a(), false);
    L30:
        this.c.f.b(r10, false);
        return;
    L11:
        r4 = false;
    L15:
        if (r10.a().d().length() != 0) goto L17;
        boolean r8 = true;
    L19:
        if (r8 == false) goto L23;
        YYConstraintLayout r9 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r9);
        YYTextView r11 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvReasion");
        com.yy.weight.extensions.k.E(r11);
        RecycleImageView r12 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.imgReasion");
        com.yy.weight.extensions.k.Y(r12);
        com.yy.base.imageloader.g.C(this.c.g, r10.a().c(), 12, 14);
        goto L21
    L23:
        if (r10.a().c().length() != 0) goto L25;
        boolean r13 = true;
    L26:
        if (r13 == false) goto L28;
        YYConstraintLayout r14 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r14);
        RecycleImageView r15 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.imgReasion");
        com.yy.weight.extensions.k.E(r15);
        this.c.n.setText(r10.a().d());
        YYTextView r16 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvReasion");
        com.yy.weight.extensions.k.Y(r16);
    L29:
        E(r10.a(), true);
        goto L30
    L28:
        this.c.n.setText(r10.a().d());
        YYTextView r17 = this.c.n;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.tvReasion");
        com.yy.weight.extensions.k.Y(r17);
        RecycleImageView r18 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.imgReasion");
        com.yy.weight.extensions.k.Y(r18);
        YYConstraintLayout r19 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.reasonLy");
        com.yy.weight.extensions.k.Y(r19);
        com.yy.base.imageloader.g.C(this.c.g, r10.a().c(), 12, 14);
        goto L29
    L25:
        r13 = false;
        goto L26
    L17:
        r8 = false;
        goto L19
    L5:
        r3 = false;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.newchannellist.m) r1);
    }
}
