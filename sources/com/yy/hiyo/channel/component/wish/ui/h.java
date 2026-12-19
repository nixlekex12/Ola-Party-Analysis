package com.yy.hiyo.channel.component.wish.ui;

import android.content.Context;
import android.view.LayoutInflater;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.f5;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h extends WishItemView {

    @NotNull
    private final f5 i;
    private final long j;

    public h(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        f5 r7 = f5.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…UserViewBinding::inflate)");
        this.i = r7;
        this.j = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvWishContent");
        k.D(r8, FontUtils.FontType.HagoNumber);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = f5.c(r9, this, true);
        goto L7
    }

    @NotNull
    public final f5 getBinding() {
        return this.i;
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
    public void setData(@NotNull com.yy.hiyo.channel.component.wish.data.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        RecycleImageView r0 = this.i.d;
        GiftItemInfo r1 = r7.b();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getStaticIcon();
    L6:
        float r4 = 30;
        com.yy.base.imageloader.g.C(r0, r3, w0.d(r4), w0.d(r4));
        YYTextView r5 = this.i.g;
        UserInfo r6 = r7.c().getUser();
        if (r6 == null) goto L11;
        String r8 = r6.nick;
        if (r8 == null) goto L11;
    L12:
        r5.setText(r8);
        CircleImageView r9 = this.i.b;
        UserInfo r10 = r7.c().getUser();
        if (r10 == null) goto L15;
        r2 = r10.avatar;
    L15:
        com.yy.base.imageloader.g.C(r9, r2, w0.d(r4), w0.d(r4));
        return;
    L11:
        r8 = "";
        goto L12
    L5:
        r3 = null;
        goto L6
    }
}
