package com.yy.hiyo.gamelist.home.adapter.item.withfriends;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yy.hiyo.gamelist.databinding.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.gamelist.home.adapter.item.a<c> {
    public d() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public c h(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        u r7 = u.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…endsItemBinding::inflate)");
        return new c(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = u.c(r1, r5, false);
        goto L7
    }
}
