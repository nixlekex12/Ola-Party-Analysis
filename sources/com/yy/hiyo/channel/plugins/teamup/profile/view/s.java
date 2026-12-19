package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class s extends RecyclerView.Adapter<com.yy.hiyo.channel.plugins.teamup.profile.vh.c> {
    private final List<GameInfo> i;
    private com.yy.hiyo.channel.plugins.teamup.profile.vh.a j;
    private int k;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ List b;
        final /* synthetic */ s c;

        a(s r1, String r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.s(this.c, this.a, this.b);
        }
    }

    public s() {
        this.i = new ArrayList();
        this.k = 0;
    }

    public static /* synthetic */ void r(s r0, int r1, View r2) {
        r0.u(r1, r2);
    }

    static /* synthetic */ void s(s r0, String r1, List r2) {
        r0.y(r1, r2);
    }

    private /* synthetic */ void u(int r2, View r3) {
        int r4 = this.k;
        this.k = r2;
        notifyItemChanged(r4);
        notifyItemChanged(r2);
        this.j.y1(this.i.get(r2));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E(this.i.get(r2).gid);
    }

    private void y(String r4, List<GameInfo> r5) {
        this.i.clear();
        this.i.addAll(r5);
        this.k = 0;
        com.yy.base.logger.m.l("TeamUpGameAdapter", "mData size:" + this.i.size() + "selectedPos: " + this.k, new Object[0]);
        int r0 = 0;
    L4:
        if (r0 >= this.i.size()) goto L10;
        if (p1.k(this.i.get(r0).gid, r4) == false) goto L8;
        this.k = r0;
    L8:
        r0 = r0 + 1;
        goto L4
    L10:
        if (this.k < this.i.size()) goto L13;
        this.k = 0;
    L13:
        if (this.i.size() != 0) goto L15;
        return;
    L15:
        this.j.y1(this.i.get(this.k));
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        v((com.yy.hiyo.channel.plugins.teamup.profile.vh.c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return w(r1, r2);
    }

    public int t() {
        return this.k;
    }

    public void v(@NonNull com.yy.hiyo.channel.plugins.teamup.profile.vh.c r3, final int r4) {
        if (r4 >= this.i.size()) goto L10;
        GameInfo r0 = this.i.get(r4);
        if (this.k != r4) goto L7;
        boolean r1 = true;
    L8:
        r3.t(r0, r1);
        r3.itemView.setOnClickListener(new r(this, r4));
        return;
    L7:
        r1 = false;
        goto L8
    }

    @NonNull
    public com.yy.hiyo.channel.plugins.teamup.profile.vh.c w(@NonNull ViewGroup r3, int r4) {
        return new com.yy.hiyo.channel.plugins.teamup.profile.vh.c(LayoutInflater.from(r3.getContext()).inflate(R.layout.item_create_teamup_game_choose, r3, false));
    }

    public void x(String r2, List<GameInfo> r3) {
        if (com.yy.base.utils.r.f(r3) == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new a(this, r2, r3));
    }

    public void z(com.yy.hiyo.channel.plugins.teamup.profile.vh.a r1) {
        this.j = r1;
    }
}
