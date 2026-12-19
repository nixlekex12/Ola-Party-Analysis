package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class h extends m<com.yy.hiyo.newchannellist.a> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.g c;

    public h(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r3, @NotNull com.yy.hiyo.newchannellist.databinding.g r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
        YYTextView r6 = r4.g;
        FontUtils.FontType r7 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r6, FontUtils.b(r7));
        FontUtils.d(r4.f, FontUtils.b(r7));
    }

    public /* synthetic */ h(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.g r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.g.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public void D(@NotNull com.yy.hiyo.newchannellist.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (r7.H().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYTextView r1 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvJump");
        com.yy.weight.extensions.k.E(r1);
        YYView r2 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.btnBg");
        com.yy.weight.extensions.k.E(r2);
        RecycleImageView r3 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.imgArrow");
        com.yy.weight.extensions.k.E(r3);
    L10:
        this.c.g.setText(r7.J());
        this.c.f.setText(r7.H());
        com.yy.base.imageloader.g.s0(this.c.c, r7.I()).y(com.yy.base.imageloader.o.s((int) (((double) a1.f().m()) * 0.5d), true), com.yy.base.imageloader.o.s((int) (((double) a1.f().m()) * 0.74d), true)).p(R.drawable.shape_bg_e2e5eb).m();
        return;
    L9:
        YYTextView r4 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvJump");
        com.yy.weight.extensions.k.Y(r4);
        YYView r5 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.btnBg");
        com.yy.weight.extensions.k.Y(r5);
        RecycleImageView r6 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.imgArrow");
        com.yy.weight.extensions.k.Y(r6);
        goto L10
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.newchannellist.a) r1);
    }
}
