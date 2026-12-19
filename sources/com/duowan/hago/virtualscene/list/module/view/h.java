package com.duowan.hago.virtualscene.list.module.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class h extends me.drakeet.multitype.d<com.duowan.hago.virtualscenelist.base.bean.c, g> {
    public h() {
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, com.duowan.hago.virtualscenelist.base.bean.c r2) {
        k((g) r1, r2);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return l(r1, r2);
    }

    protected void k(@NotNull g r2, @NotNull com.duowan.hago.virtualscenelist.base.bean.c r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        r2.s(r3);
    }

    @NotNull
    protected g l(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r5, "inflater");
        Intrinsics.checkNotNullParameter(r6, "parent");
        Context r7 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.duowan.hago.virtualscene.list.databinding.b r8 = com.duowan.hago.virtualscene.list.databinding.b.c(r2, r6, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        return new g(r8);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.duowan.hago.virtualscene.list.databinding.b.c(r9, r6, false);
        goto L7
    }
}
