package com.duowan.hiyo.dress.innner.business.collect.dialog.list;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.d2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends BaseItemBinder.ViewHolder<WishTabItem> {

    @NotNull
    private final d2 b;

    public b(@NotNull ViewGroup r2, @NotNull d2 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
    }

    public /* synthetic */ b(ViewGroup r1, d2 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = d2.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull WishTabItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.b.setText(r2.getTabName());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(WishTabItem r1) {
        s(r1);
    }
}
