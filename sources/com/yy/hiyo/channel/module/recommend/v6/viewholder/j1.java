package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 extends RecyclerView.Adapter<l1> {

    @Nullable
    private final com.yy.appbase.common.event.c i;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> j;

    /* JADX WARN: Multi-variable type inference failed */
    public j1(@Nullable com.yy.appbase.common.event.c r2, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r3) {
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
        r((l1) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull l1 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        List<com.yy.appbase.recommend.bean.c> r0 = this.j;
        r3.y(r0.get(r4 % r0.size()));
    }

    @NotNull
    public l1 s(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        l1.a r5 = l1.f;
        LayoutInflater r0 = LayoutInflater.from(r3.getContext());
        Intrinsics.checkNotNullExpressionValue(r0, "from(parent.context)");
        return r5.a(r0, r3, this.i);
    }
}
