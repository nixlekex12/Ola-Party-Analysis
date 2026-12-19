package com.yy.hiyo.channel.creator.page.partypage;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b extends RecyclerView.Adapter<com.yy.hiyo.channel.creator.page.partypage.item.c> {
    private final List<GameInfo> i;
    private com.yy.hiyo.channel.base.play.game.b j;
    private int k;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ b b;

        a(b r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.s(this.b, this.a);
        }
    }

    public b() {
        this.i = new ArrayList();
        this.k = 0;
    }

    public static /* synthetic */ void r(b r0, int r1, View r2) {
        r0.u(r1, r2);
    }

    static /* synthetic */ void s(b r0, List r1) {
        r0.x(r1);
    }

    private /* synthetic */ void u(int r2, View r3) {
        int r4 = this.k;
        this.k = r2;
        notifyItemChanged(r4);
        notifyItemChanged(r2);
        this.j.y1(this.i.get(r2));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E(this.i.get(r2).gid);
    }

    private void x(List<GameInfo> r4) {
        this.i.clear();
        this.i.addAll(r4);
        String r5 = d1.p("key_deeplink_to_start_page_gid" + com.yy.appbase.account.b.n(), "");
        if (TextUtils.isEmpty(r5) == false) goto L6;
        r5 = d1.p("key_last_play_game_gid" + com.yy.appbase.account.b.n(), "");
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.i.size()) goto L13;
        if (p1.k(this.i.get(r0).gid, r5) == false) goto L12;
        this.k = r0;
    L12:
        r0 = r0 + 1;
        goto L8
    L13:
        this.j.y1(this.i.get(this.k));
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        v((com.yy.hiyo.channel.creator.page.partypage.item.c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return w(r1, r2);
    }

    public void setData(List<GameInfo> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        u.W(new a(this, r2));
    }

    public int t() {
        return this.k;
    }

    public void v(@NonNull com.yy.hiyo.channel.creator.page.partypage.item.c r3, final int r4) {
        if (r4 >= this.i.size()) goto L10;
        GameInfo r0 = this.i.get(r4);
        if (this.k != r4) goto L7;
        boolean r1 = true;
    L8:
        r3.t(r0, r1);
        r3.itemView.setOnClickListener(new com.yy.hiyo.channel.creator.page.partypage.a(this, r4));
        return;
    L7:
        r1 = false;
        goto L8
    }

    @NonNull
    public com.yy.hiyo.channel.creator.page.partypage.item.c w(@NonNull ViewGroup r3, int r4) {
        return new com.yy.hiyo.channel.creator.page.partypage.item.c(LayoutInflater.from(r3.getContext()).inflate(R.layout.item_create_room_game_choose, r3, false));
    }

    public void y(com.yy.hiyo.channel.base.play.game.b r1) {
        this.j = r1;
    }
}
