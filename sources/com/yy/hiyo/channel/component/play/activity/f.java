package com.yy.hiyo.channel.component.play.activity;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class f extends RecyclerView.Adapter<a> {
    private final List<ActivityAction> i;
    private b j;
    private int k;

    public f() {
        this.i = new ArrayList();
        this.k = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if ((this.i.get(r2) instanceof PrivilegeActData) == false) goto L6;
        return 1;
    L6:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public List<ActivityAction> r() {
        return this.i;
    }

    public void s(@NonNull a r2, int r3) {
        r2.s(this.i.get(r3));
    }

    public void setData(List<ActivityAction> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    @NonNull
    public a t(@NonNull ViewGroup r3, int r4) {
        if (r4 == 1) goto L5;
        e r5 = new e(LayoutInflater.from(r3.getContext()).inflate(R.layout.voice_room_activity_list_item_channel, r3, false), this.k);
        r5.v(this.j);
        return r5;
    L5:
        return new c(LayoutInflater.from(r3.getContext()).inflate(R.layout.voice_room_privilege_item_channel, r3, false));
    }

    public void u(int r1) {
        this.k = r1;
    }

    public void v(b r1) {
        this.j = r1;
    }
}
