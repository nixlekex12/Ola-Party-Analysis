package com.yy.hiyo.channel.plugins.general.seat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d extends RecyclerView.Adapter<a> {
    private Context i;
    private List<SeatItem> j;

    class a extends RecyclerView.a0 {
        private CircleImageView b;
        final /* synthetic */ d c;

        public a(@NonNull d r1, View r2) {
            this.c = r1;
            super(r2);
            this.b = (CircleImageView) r2.findViewById(R.id.avatarIv);
        }

        static /* synthetic */ CircleImageView s(a r0) {
            return r0.b;
        }
    }

    public d(Context r1, List<SeatItem> r2) {
        this.i = r1;
        this.j = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SeatItem> r0 = this.j;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull a r3, int r4) {
        com.yy.base.imageloader.g.R(a.s(r3), this.j.get(r4).userInfo.avatar + x1.s(75), R.drawable.icon_avatar_default_male);
    }

    @NonNull
    public a s(@NonNull ViewGroup r4, int r5) {
        return new a(this, LayoutInflater.from(this.i).inflate(R.layout.item_voice_call_fold_avatar, r4, false));
    }
}
