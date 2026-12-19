package com.yy.hiyo.mixmodule.feedback;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends RecyclerView.Adapter<c> {
    private final List<b> i;
    private com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a j;

    public a() {
        this.i = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull c r2, int r3) {
        r2.v(r3, this.i.get(r3));
    }

    @NonNull
    public c s(@NonNull ViewGroup r3, int r4) {
        c r5 = new c(LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_feedback_type_item, r3, false));
        com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a r6 = this.j;
        if (r6 == null) goto L5;
        r5.y(r6);
    L5:
        return r5;
    }

    public void setData(List<b> r2) {
        if (com.yy.base.utils.r.f(r2) == false) goto L5;
        return;
    L5:
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    public void t(com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a r1) {
        this.j = r1;
    }
}
