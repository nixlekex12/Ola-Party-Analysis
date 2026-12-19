package com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.k0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponGrantCardView extends YYConstraintLayout {

    @NotNull
    private final k0 d;

    @JvmOverloads
    public DressCouponGrantCardView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        k0 r7 = k0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…rantCardBinding::inflate)");
        this.d = r7;
        r7.d.setShowDesc(false);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = k0.b(r8, this);
        goto L7
    }

    public /* synthetic */ DressCouponGrantCardView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void r3(DressCouponItem r7) {
        if (r7.getExpireTs() > 0) goto L5;
    L7:
        YYTextView r8 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.expireSoon");
        k.E(r8);
        return;
    L5:
        if (r7.expireDays() > 1.0f) goto L7;
        YYTextView r9 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.expireSoon");
        k.Y(r9);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d.c.setData(r2);
        this.d.d.setData(r2);
        r3(r2);
    }
}
