package com.yy.hiyo.gamelist.home.adapter.item.operategame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yy.base.utils.a1;
import com.yy.framework.extension.c;
import com.yy.hiyo.gamelist.databinding.s;
import com.yy.hiyo.gamelist.home.adapter.item.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<OperateGameVH> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public OperateGameVH h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Context r6 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        s r7 = s.c(r0);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…rateGameBinding::inflate)");
        int r8 = (a1.f().j() * 330) / 360;
        r7.b().setLayoutParams(new ViewGroup.LayoutParams(r8, (r8 * 173) / 330));
        return new OperateGameVH(r7);
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = s.c(r9);
        goto L7
    }
}
