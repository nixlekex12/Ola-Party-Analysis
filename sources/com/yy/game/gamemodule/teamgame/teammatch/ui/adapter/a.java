package com.yy.game.gamemodule.teamgame.teammatch.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<C0952a> implements View.OnClickListener {
    private List<GameModeInfo> i;
    private b j;
    private int k;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.a$a, reason: collision with other inner class name */
    public static class C0952a extends RecyclerView.a0 {
        private TextView b;

        public C0952a(View r2) {
            super(r2);
            this.b = (TextView) r2.findViewById(R.id.tv_name);
        }

        public void s(GameModeInfo r3, int r4) {
            this.b.setText(r3.getName());
            if (r4 <= r3.getPlayerCount()) goto L6;
        L4:
            this.b.setTextColor(-6710887);
            return;
        L6:
            if (r3.isAvail() == false) goto L4;
            this.b.setTextColor(-16055035);
        }
    }

    public interface b {
        void a(GameModeInfo r1);
    }

    public a() {
        this.i = new ArrayList();
        this.k = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((C0952a) r1, r2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3.getTag() instanceof Integer) == false) goto L13;
        Integer r4 = (Integer) r3.getTag();
        if (r4.intValue() >= 0) goto L7;
        return;
    L7:
        if (r4.intValue() < this.i.size()) goto L10;
        return;
    L10:
        if (this.j == null) goto L15;
        GameModeInfo r5 = this.i.get(r4.intValue());
        this.j.a(r5);
        return;
    L15:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull C0952a r3, int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 >= this.i.size()) goto L9;
        r3.s(this.i.get(r4), this.k);
        r3.itemView.setTag(Integer.valueOf(r4));
        r3.itemView.setOnClickListener(this);
        return;
    }

    @NonNull
    public C0952a s(@NonNull ViewGroup r3, int r4) {
        return new C0952a(LayoutInflater.from(r3.getContext()).inflate(R.layout.view_mode_change_list_item, r3, false));
    }

    public void setData(List<GameModeInfo> r2) {
        this.i.clear();
        if (r2 == null) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public void t(int r1) {
        this.k = r1;
    }

    public void u(b r1) {
        this.j = r1;
    }
}
