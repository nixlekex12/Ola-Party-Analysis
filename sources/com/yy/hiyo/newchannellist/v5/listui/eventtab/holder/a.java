package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.hiyo.newchannellist.v5.listui.n;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends m<com.yy.hiyo.newchannellist.a> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.h c;

    public a(@NotNull ViewGroup r2, @NotNull n r3, @NotNull com.yy.hiyo.newchannellist.databinding.h r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
    }

    public /* synthetic */ a(ViewGroup r1, n r2, com.yy.hiyo.newchannellist.databinding.h r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.h.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public void D(@NotNull com.yy.hiyo.newchannellist.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        RoundImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.q(r0, r4.I(), 340, 112);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.newchannellist.a) r1);
    }
}
