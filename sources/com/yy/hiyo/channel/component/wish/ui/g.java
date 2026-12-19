package com.yy.hiyo.channel.component.wish.ui;

import android.content.Context;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.databinding.e5;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends WishItemView {

    @NotNull
    private final e5 i;
    private final long j;

    public g(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        e5 r7 = e5.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…anksViewBinding::inflate)");
        this.i = r7;
        this.j = 180000;
        YYTextView r8 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvWishContent");
        k.D(r8, FontUtils.FontType.HagoNumber);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = e5.c(r9, this, true);
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView
    public long getTime() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView
    public void setData(@NotNull com.yy.hiyo.channel.component.wish.data.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.i.b.setSelected(true);
        YYTextView r0 = this.i.b;
        com.yy.hiyo.channel.component.wish.data.a r4 = r3.e();
        if (r4 == null) goto L7;
        String r5 = r4.a();
        if (r5 == null) goto L7;
    L8:
        r0.setText(r5);
        return;
    L7:
        r5 = "";
        goto L8
    }
}
