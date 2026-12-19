package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.newchannellist.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends m<x> {
    public q(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r3, @NotNull com.yy.hiyo.newchannellist.databinding.b r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYFrameLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
    }

    public /* synthetic */ q(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.b r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.b.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public void D(@NotNull x r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        ViewGroup.LayoutParams r3 = this.itemView.getLayoutParams();
        if ((r3 instanceof StaggeredGridLayoutManager.LayoutParams) == false) goto L5;
        StaggeredGridLayoutManager.LayoutParams r4 = (StaggeredGridLayoutManager.LayoutParams) r3;
    L6:
        if (r4 == null) goto L10;
        r4.e(true);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((x) r1);
    }
}
