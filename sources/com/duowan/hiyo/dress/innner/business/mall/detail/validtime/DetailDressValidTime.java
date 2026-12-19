package com.duowan.hiyo.dress.innner.business.mall.detail.validtime;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.duowan.hiyo.dress.databinding.m;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DetailDressValidTime extends YYLinearLayout {

    @NotNull
    private final m a;

    @JvmOverloads
    public DetailDressValidTime(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        m r7 = m.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Dre…alidTimeBinding::inflate)");
        this.a = r7;
        setOrientation(0);
        setGravity(16);
        setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(40)));
        YYTextView r8 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.productPrice");
        k.H(r8);
        YYTextView r9 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.productPriceTitle");
        k.T(r9);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = m.b(r10, this);
        goto L7
    }

    @NotNull
    public final m getVb() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull MallItem r7) {
        Intrinsics.checkNotNullParameter(r7, "mallItem");
        if (r7.getValidSeconds() <= 0) goto L5;
        long r0 = s1.f.a(r7.getValidSeconds());
        this.a.d.setText(x0.l(R.string.dress_product_downtime_stamp, new Object[]{Long.valueOf(r0)}));
    L6:
        this.a.b.setText(s0.a.c(r7.getPrice()));
        return;
    L5:
        this.a.d.setText(x0.k(R.string.dress_product_downtime_forever));
        goto L6
    }
}
