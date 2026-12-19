package com.yy.game.main.moudle.source;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends RecyclerView.Adapter<j> {

    @Nullable
    private final r i;

    @Nullable
    private List<GameSourceInfo> j;

    @NotNull
    private SourceFilterType k;

    public k(@Nullable r r1) {
        this.i = r1;
        this.k = SourceFilterType.SIZE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GameSourceInfo> r0 = this.j;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((j) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull j r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        SourceFilterType r0 = this.k;
        List<GameSourceInfo> r1 = this.j;
        Intrinsics.e(r1);
        r3.w(r0, r1.get(r4));
    }

    @NotNull
    public j s(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        r r0 = this.i;
        View r7 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_game_source_holder, r5, false);
        Intrinsics.checkNotNullExpressionValue(r7, "from(parent.context).inf…rent, false\n            )");
        return new j(r0, r7);
    }

    public final void t(@NotNull SourceFilterType r2, @NotNull List<GameSourceInfo> r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "list");
        this.k = r2;
        if (this.j != null) goto L5;
        this.j = new ArrayList();
    L5:
        List<GameSourceInfo> r4 = this.j;
        if (r4 == null) goto L8;
        r4.clear();
        r4.addAll(r3);
    L8:
        notifyDataSetChanged();
    }
}
