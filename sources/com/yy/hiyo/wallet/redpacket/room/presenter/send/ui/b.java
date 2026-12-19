package com.yy.hiyo.wallet.redpacket.room.presenter.send.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;
import net.ihago.money.api.redpacket.SendGear;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<c> {
    private final List<SendGear> i;
    private com.yy.hiyo.wallet.redpacket.room.presenter.send.a j;
    private c k;

    class a implements View.OnClickListener {
        final /* synthetic */ SendGear a;
        final /* synthetic */ c b;
        final /* synthetic */ b c;

        a(b r1, SendGear r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (b.r(this.c) == null) goto L5;
            b.r(this.c).d(this.a);
        L5:
            b.s(this.c, this.b);
        }
    }

    public b(com.yy.hiyo.wallet.redpacket.room.presenter.send.a r2) {
        this.i = new ArrayList();
        this.j = r2;
    }

    static /* synthetic */ com.yy.hiyo.wallet.redpacket.room.presenter.send.a r(b r0) {
        return r0.j;
    }

    static /* synthetic */ void s(b r0, c r1) {
        r0.v(r1);
    }

    private void v(@NonNull c r4) {
        c r0 = this.k;
        if (r0 != null) goto L5;
        this.k = r4;
        r4.itemView.setSelected(true);
        return;
    L5:
        if (r0 == r4) goto L9;
        r0.itemView.setSelected(false);
        r4.itemView.setSelected(true);
        this.k = r4;
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void setData(List<SendGear> r2) {
        if (r.f(r2) == true) goto L6;
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
        return;
    }

    public void t(@NonNull c r3, int r4) {
        SendGear r5 = this.i.get(r4);
        r3.s(r5);
        r3.itemView.setOnClickListener(new a(this, r5, r3));
        if (this.k != null) goto L8;
        this.k = r3;
        r3.itemView.setSelected(true);
        com.yy.hiyo.wallet.redpacket.room.presenter.send.a r6 = this.j;
        if (r6 == null) goto L9;
        r6.d(r5);
        return;
    L9:
        return;
    }

    @NonNull
    public c u(@NonNull ViewGroup r4, int r5) {
        return new c(LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_packet_item, r4, false));
    }
}
