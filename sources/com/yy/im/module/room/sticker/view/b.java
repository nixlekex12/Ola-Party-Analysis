package com.yy.im.module.room.sticker.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.r;
import com.yy.im.module.room.sticker.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<c> {
    private List<g> i;
    private Context j;
    private com.yy.im.module.room.sticker.b k;

    public b(Context r2) {
        this.i = new ArrayList();
        this.j = r2;
    }

    public static /* synthetic */ void r(b r0, View r1) {
        r0.t(r1);
    }

    private /* synthetic */ void t(View r2) {
        if ((r2.getTag() instanceof g) == false) goto L8;
        com.yy.im.module.room.sticker.b r0 = this.k;
        if (r0 == null) goto L9;
        r0.a((g) r2.getTag());
        return;
    L9:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return r.t(this.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        u((c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public void s(List<g> r2) {
        this.i.clear();
        if (r.f(r2) == true) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public void u(@NonNull c r2, int r3) {
        r2.s(this.i.get(r3));
    }

    @NonNull
    public c v(@NonNull ViewGroup r2, int r3) {
        c r4 = new c(new d(this.j));
        r4.itemView.setOnClickListener(new a(this));
        return r4;
    }

    public void w(com.yy.im.module.room.sticker.b r1) {
        this.k = r1;
    }
}
