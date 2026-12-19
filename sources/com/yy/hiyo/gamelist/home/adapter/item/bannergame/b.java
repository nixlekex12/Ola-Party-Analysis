package com.yy.hiyo.gamelist.home.adapter.item.bannergame;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.databinding.q;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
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
        View r9 = X2CUtils.inflate(r7.getContext(), R.layout.item_home_beta_game, r7, false);
        q r10 = q.a(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "bind(view)");
        int r0 = (k.d() * 310) / 360;
        int r1 = (r0 * 80) / 310;
        r10.c.getLayoutParams().height = r1;
        int r2 = r1 + CommonExtensionsKt.d(25).intValue();
        int r3 = (int) (((double) r0) * 0.29d);
        r10.i.getLayoutParams().width = r3;
        r10.i.getLayoutParams().height = r3;
        r9.setLayoutParams(new ViewGroup.LayoutParams(r0, r2));
        return new a(r10);
    }
}
