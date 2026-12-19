package com.yy.hiyo.channel.component.play.game;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class f extends RecyclerView.Adapter<RecyclerView.a0> {
    private final List<GameInfo> i;
    private com.yy.hiyo.channel.base.play.game.b j;
    private String k;
    private int l;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ f b;

        a(f r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.r(this.b, this.a);
        }
    }

    public f() {
        this.i = new ArrayList();
        this.l = -1;
    }

    static /* synthetic */ void r(f r0, List r1) {
        r0.v(r1);
    }

    private void t() {
        if (p1.G(this.k) == true) goto L5;
        return;
    L5:
        if (r.f(this.i) == true) goto L21;
        StringBuilder r0 = new StringBuilder();
        Iterator<GameInfo> r1 = this.i.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        GameInfo r2 = r1.next();
        if (r2 == null) goto L8;
        r0.append(r2.gid);
        r0.append("#");
        goto L8
    L13:
        RoomTrack.INSTANCE.reportRoomPanelShow(this.k, r0.toString());
        return;
    }

    private void v(List<GameInfo> r2) {
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (this.i.get(r2).getGameType() != (-3)) goto L5;
        return 1;
    L5:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r2, int r3) {
        if ((r2 instanceof h) == false) goto L8;
        h r4 = (h) r2;
        if (r3 >= this.i.size()) goto L11;
        r4.t(this.i.get(r3));
        t();
        return;
    L11:
        return;
    L8:
        if ((r2 instanceof com.yy.hiyo.channel.component.play.game.a) == false) goto L13;
        ((com.yy.hiyo.channel.component.play.game.a) r2).s(this.i.get(r3));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r3, int r4) {
        if (r4 == 1) goto L5;
        h r5 = new h(LayoutInflater.from(r3.getContext()).inflate(R.layout.voice_room_game_list_new_item_channel, r3, false), this.l);
        r5.u(this.j);
        return r5;
    L5:
        return new com.yy.hiyo.channel.component.play.game.a(LayoutInflater.from(r3.getContext()).inflate(R.layout.voice_room_game_list_category_title_item, r3, false));
    }

    @Nullable
    public GameInfo s(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.i.size()) goto L6;
        return null;
    L6:
        return this.i.get(r2);
    }

    public void setData(List<GameInfo> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        u.W(new a(this, r2));
    }

    public void u(int r1) {
        this.l = r1;
    }

    public void w(com.yy.hiyo.channel.base.play.game.b r1) {
        this.j = r1;
    }

    public void x(String r1) {
        this.k = r1;
    }
}
