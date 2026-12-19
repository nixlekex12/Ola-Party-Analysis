package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends com.yy.hiyo.gamelist.home.adapter.item.a<a> {
    public i() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public a h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        if (r5 != 20045) goto L5;
        Context r6 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "parent.context");
        AbsChannelSpecialView r7 = new LiveChannelSpecialView(r6);
    L7:
        return new a(r7);
    L5:
        Context r8 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "parent.context");
        r7 = new l(r8);
        goto L7
    }
}
