package com.yy.hiyo.game.framework.wight.feedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends RecyclerView.Adapter<e> {

    @NotNull
    private final List<c> i;

    @Nullable
    private b j;

    public a() {
        this.i = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((e) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull e r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.u(r3, this.i.get(r3));
    }

    @NotNull
    public e s(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_feedback_type_item, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "view");
        e r6 = new e(r5);
        b r7 = this.j;
        if (r7 == null) goto L5;
        r6.w(r7);
    L5:
        return r6;
    }

    public final void setData(@Nullable List<? extends c> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        this.i.clear();
        List<c> r0 = this.i;
        Intrinsics.e(r2);
        r0.addAll(r2);
        notifyDataSetChanged();
    }

    public final void t(@Nullable b r1) {
        this.j = r1;
    }
}
