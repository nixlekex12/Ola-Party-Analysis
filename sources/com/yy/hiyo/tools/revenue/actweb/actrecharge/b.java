package com.yy.hiyo.tools.revenue.actweb.actrecharge;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.data.o;
import com.yy.hiyo.tools.revenue.actweb.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends g {
    public b(@NotNull List<? extends o> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        super(r2);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.g, com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Context r5 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
        com.yy.hiyo.tools.revenue.actweb.actrecharge.ui.b r0 = new com.yy.hiyo.tools.revenue.actweb.actrecharge.ui.b(r5);
        e().add(r0);
        r0.r3(f().get(r4), r4);
        return r0;
    }
}
