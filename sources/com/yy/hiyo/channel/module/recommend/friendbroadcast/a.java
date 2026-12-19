package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.module.recommend.databinding.o1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends RecyclerView.Adapter<d> {

    @Nullable
    private final com.yy.appbase.common.event.c i;

    @NotNull
    private final List<PublishedItem> j;

    public a(@Nullable com.yy.appbase.common.event.c r2, @NotNull List<PublishedItem> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.i = r2;
        this.j = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.j.size() <= 2) goto L6;
        return Integer.MAX_VALUE;
    L6:
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((d) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull d r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        List<PublishedItem> r0 = this.j;
        r3.A(r0.get(r4 % r0.size()));
    }

    @NotNull
    public d s(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        o1 r7 = o1.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …ng::inflate\n            )");
        d r8 = new d(r7);
        r8.v(this.i);
        return r8;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = o1.c(r1, r5, false);
        goto L7
    }
}
