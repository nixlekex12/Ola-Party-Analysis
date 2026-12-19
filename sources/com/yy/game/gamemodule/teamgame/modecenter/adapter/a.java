package com.yy.game.gamemodule.teamgame.modecenter.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.c;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.e;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.h;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<e> {
    private List<com.yy.game.gamemodule.teamgame.modecenter.model.e> i;

    public a() {
        this.i = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (r2 >= 0) goto L4;
        return -1;
    L4:
        if (r2 < this.i.size()) goto L6;
        return -1;
    L6:
        return this.i.get(r2).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((e) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull e r2, int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.i.size()) goto L9;
        r2.s(this.i.get(r3));
        return;
    }

    @NonNull
    public e s(@NonNull ViewGroup r2, int r3) {
        if (r3 != 0) goto L6;
        return i.w(r2);
    L6:
        if (r3 != 2) goto L10;
        return h.w(r2);
    L10:
        return c.w(r2);
    }

    public void setData(List<com.yy.game.gamemodule.teamgame.modecenter.model.e> r2) {
        this.i.clear();
        if (r2 == null) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }
}
