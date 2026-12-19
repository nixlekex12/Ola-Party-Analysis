package com.duowan.hago.virtualscene.list.module.view;

import android.graphics.drawable.GradientDrawable;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends RecyclerView.a0 {

    @NotNull
    private final com.duowan.hago.virtualscene.list.databinding.b b;

    public g(@NotNull com.duowan.hago.virtualscene.list.databinding.b r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    public final void s(@NotNull com.duowan.hago.virtualscenelist.base.bean.c r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.b.c.setText(r5.b());
        GradientDrawable r2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{com.yy.base.utils.i.e(r5.c()), com.yy.base.utils.i.e(r5.d())});
        r2.setCornerRadius(CommonExtensionsKt.d(2).floatValue());
        this.b.b().setBackground(r2);
        if (r5.a() != 0) goto L5;
        YYImageView r6 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.iconLabel");
        com.yy.weight.extensions.k.E(r6);
        return;
    L5:
        YYImageView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.iconLabel");
        com.yy.weight.extensions.k.Y(r0);
        this.b.b.setImageResource(r5.a());
    }
}
