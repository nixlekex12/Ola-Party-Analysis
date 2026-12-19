package com.hago.android.discover.modules.ranklist.v2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.hago.android.discover.data.h;
import com.hago.android.discover.databinding.y;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    private final y d;

    public a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y r6 = y.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…nkListV2Binding::inflate)");
        this.d = r6;
        r3();
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = y.b(r7, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r3() {
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(-1, -2);
        r0.topMargin = w0.d(5.0f);
        setLayoutParams(r0);
    }

    public void setData(@NotNull List<h> r4) {
        Intrinsics.checkNotNullParameter(r4, "rankLists");
        h r0 = (h) r.k0(r4, 0);
        if (r0 == null) goto L5;
        DiscoverRankListItemViewV2 r2 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.firstItemView");
        k.Y(r2);
        this.d.b.setData(r0);
    L6:
        h r5 = (h) r.k0(r4, 1);
        if (r5 == null) goto L9;
        DiscoverRankListItemViewV2 r1 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.secondItemView");
        k.Y(r1);
        this.d.c.setData(r5);
        return;
    L9:
        DiscoverRankListItemViewV2 r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "viewBinding.secondItemView");
        k.J(r6);
        return;
    L5:
        DiscoverRankListItemViewV2 r3 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.firstItemView");
        k.J(r3);
        goto L6
    }
}
