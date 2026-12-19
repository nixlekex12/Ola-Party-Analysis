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
public final class d extends RecyclerView.Adapter<DownLoadGameHolder> {

    @Nullable
    private final p i;

    @Nullable
    private List<com.yy.game.main.moudle.gameinfo.data.a> j;

    @NotNull
    private String k;

    public d(@Nullable p r1) {
        this.i = r1;
        this.k = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.yy.game.main.moudle.gameinfo.data.a> r0 = this.j;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((DownLoadGameHolder) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull DownLoadGameHolder r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        List<com.yy.game.main.moudle.gameinfo.data.a> r0 = this.j;
        Intrinsics.e(r0);
        r2.R(r0.get(r3));
    }

    @NotNull
    public DownLoadGameHolder s(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        p r0 = this.i;
        View r7 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_download_game_holder, r5, false);
        Intrinsics.checkNotNullExpressionValue(r7, "from(parent.context).inf…rent, false\n            )");
        return new DownLoadGameHolder(r0, r7, this.k);
    }

    public final void setData(@NotNull List<com.yy.game.main.moudle.gameinfo.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (this.j != null) goto L5;
        this.j = new ArrayList();
    L5:
        List<com.yy.game.main.moudle.gameinfo.data.a> r0 = this.j;
        if (r0 == null) goto L8;
        r0.clear();
        r0.addAll(r2);
    L8:
        notifyDataSetChanged();
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.k = r2;
    }
}
