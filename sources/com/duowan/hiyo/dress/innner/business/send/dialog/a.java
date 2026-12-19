package com.duowan.hiyo.dress.innner.business.send.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.base.bean.h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.utils.FontUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class a extends BaseItemBinder.ViewHolder<h> {

    @NotNull
    private final com.duowan.hiyo.dress.databinding.b b;

    public a(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.databinding.b r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        r3.f.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public /* synthetic */ a(ViewGroup r1, com.duowan.hiyo.dress.databinding.b r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = com.duowan.hiyo.dress.databinding.b.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.b.f.setText(String.valueOf(r4.b()));
        g.C(this.b.b, r4.a().getIcon(), 65, 65);
        this.b.c.setText(r4.a().getCommodityName());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(h r1) {
        s(r1);
    }
}
