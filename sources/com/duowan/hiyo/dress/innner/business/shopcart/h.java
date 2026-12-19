package com.duowan.hiyo.dress.innner.business.shopcart;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class h extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    private final RecycleImageView b;

    public h(@NotNull ViewGroup r3, @NotNull RecycleImageView r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "iconView");
        super(r4);
        this.b = r4;
        float r0 = 60;
        r4.setLayoutParams(new ViewGroup.LayoutParams(w0.d(r0), w0.d(r0)));
        r4.setScaleType(ImageView.ScaleType.CENTER);
    }

    public /* synthetic */ h(ViewGroup r1, RecycleImageView r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = new RecycleImageView(r1.getContext());
    L5:
        this(r1, r2);
    }

    public void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        com.yy.weight.extensions.k.s(this.b, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        s(r1);
    }
}
