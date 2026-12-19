package com.yy.hiyo.user.profile.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends RecyclerView.Adapter<C2396a> {
    private List<com.yy.hiyo.user.profile.bean.d> i;

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.adapter.a$a, reason: collision with other inner class name */
    public class C2396a extends RecyclerView.a0 {
        private YYTextView b;
        private RecycleImageView c;
        final /* synthetic */ a d;

        public C2396a(a r1, View r2) {
            this.d = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.gift_num_tv);
            this.c = (RecycleImageView) r2.findViewById(R.id.gift_Img);
        }

        static /* synthetic */ RecycleImageView s(C2396a r0) {
            return r0.c;
        }

        static /* synthetic */ YYTextView t(C2396a r0) {
            return r0.b;
        }
    }

    public a() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.yy.hiyo.user.profile.bean.d> r0 = this.i;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((C2396a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull C2396a r3, int r4) {
        com.yy.base.imageloader.g.Q(C2396a.s(r3), this.i.get(r4).b());
        String r0 = p1.t(this.i.get(r4).a(), 1);
        C2396a.t(r3).setText(x0.l(R.string.short_tips_gift_combo, new Object[]{r0}));
    }

    @NonNull
    public C2396a s(@NonNull ViewGroup r4, int r5) {
        return new C2396a(this, LayoutInflater.from(r4.getContext()).inflate(R.layout.item_profile_gift, r4, false));
    }

    public void setData(List<com.yy.hiyo.user.profile.bean.d> r1) {
        this.i = r1;
        notifyDataSetChanged();
    }
}
