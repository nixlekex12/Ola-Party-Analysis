package com.yy.hiyo.channel.module.myjoined.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.o0;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b extends RecyclerView.Adapter<a> implements com.yy.hiyo.channel.base.callback.a {
    private List<o0> i;
    private InterfaceC1422b j;

    static class a extends RecyclerView.a0 {
        private RoundImageView b;
        private TextView c;
        private TextView d;

        public a(View r2) {
            super(r2);
            this.b = (RoundImageView) r2.findViewById(R.id.iv_avatar);
            this.c = (TextView) r2.findViewById(R.id.tv_name);
            this.d = (TextView) r2.findViewById(R.id.view_red_point);
        }

        public void s(o0 r7) {
            this.c.setText(r7.name);
            long r0 = r7.b;
            TextView r1 = this.d;
            if (r0 <= 0) goto L8;
            r1.setVisibility(0);
            long r2 = r7.b;
            if (r2 > 99) goto L7;
            this.d.setText(String.valueOf(r2));
        L9:
            g.S(this.b, r7.a + x1.s(45), 0, com.yy.appbase.ui.utils.b.a(0));
            return;
        L7:
            this.d.setText("99+");
            goto L9
        L8:
            r1.setVisibility(4);
            goto L9
        }

        public void t(View.OnClickListener r2) {
            this.itemView.setOnClickListener(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.myjoined.ui.adapter.b$b, reason: collision with other inner class name */
    public interface InterfaceC1422b {
        void q0(o0 r1);
    }

    public b() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(b r0, o0 r1, View r2) {
        r0.s(r1, r2);
    }

    private /* synthetic */ void s(o0 r1, View r2) {
        InterfaceC1422b r3 = this.j;
        if (r3 == null) goto L6;
        r3.q0(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.a
    public void q(int r2) {
        if (r2 >= getItemCount()) goto L6;
        notifyItemChanged(r2);
        return;
    }

    public void setData(List<o0> r2) {
        this.i.clear();
        if (r2 == null) goto L6;
        this.i.addAll(r2);
        return;
    }

    public void t(@NonNull a r2, int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.i.size()) goto L9;
        final o0 r4 = this.i.get(r3);
        r2.s(r4);
        r2.t(new com.yy.hiyo.channel.module.myjoined.ui.adapter.a(this, r4));
        return;
    }

    @NonNull
    public a u(@NonNull ViewGroup r3, int r4) {
        return new a(LayoutInflater.from(r3.getContext()).inflate(R.layout.item_joined_group_channel, r3, false));
    }

    public void v(InterfaceC1422b r1) {
        this.j = r1;
    }
}
