package com.yy.hiyo.channel.plugins.micup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.plugins.micup.bean.SeatUser;
import com.yy.hiyo.channel.plugins.micup.impl.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class l extends RecyclerView.Adapter<m> {
    private List<SeatUser> i;
    private Set<m> j;
    private o.e k;

    public l() {
        this.i = new ArrayList();
        this.j = new HashSet();
    }

    public static /* synthetic */ void r(l r0, int r1, View r2) {
        r0.t(r1, r2);
    }

    private void s(int r2) {
        if (r.f(this.i) == false) goto L5;
        return;
    L5:
        SeatUser r3 = this.i.get(r2);
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.userInfoKS == null) goto L16;
        o.e r0 = this.k;
        if (r0 == null) goto L15;
        r0.a(r3);
        return;
    L15:
        return;
    }

    private /* synthetic */ void t(int r1, View r2) {
        s(r1);
    }

    public void destroy() {
        Iterator<m> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().x();
        goto L4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        u((m) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public void u(@NonNull m r3, final int r4) {
        View r0 = r3.itemView;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new k(this, r4));
    L5:
        r3.u(this.i.get(r4));
        this.j.add(r3);
    }

    @NonNull
    public m v(@NonNull ViewGroup r4, int r5) {
        return new m(LayoutInflater.from(r4.getContext()).inflate(R.layout.item_micup_seatuser_channel, r4, false));
    }

    public void w(o.e r1) {
        this.k = r1;
    }

    public void x(List<SeatUser> r2) {
        this.i.clear();
        if (r2 != null) goto L5;
    L7:
        notifyDataSetChanged();
        return;
    L5:
        if (r2.isEmpty() == true) goto L7;
        this.i.addAll(r2);
        goto L7
    }
}
