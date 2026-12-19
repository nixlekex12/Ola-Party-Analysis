package com.yy.hiyo.gamelist.home.adapter.item.gamegrowth;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.gamegrowth.GameGrowthLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.gamelist.home.adapter.item.a<a> {
    public b() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public a h(@NotNull ViewGroup r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Context r1 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
        GameGrowthLayout r9 = new GameGrowthLayout(r1, null, 0, 6, null);
        ViewGroup.MarginLayoutParams r10 = new ViewGroup.MarginLayoutParams(-1, -2);
        r10.setMarginStart(w0.d(15));
        r10.setMarginEnd(r10.getMarginStart());
        r10.topMargin = w0.d(2);
        r10.bottomMargin = 0;
        r9.setLayoutParams(r10);
        return new a(r9);
    }
}
