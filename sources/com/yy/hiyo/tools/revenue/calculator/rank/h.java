package com.yy.hiyo.tools.revenue.calculator.rank;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class h extends RecyclerView.Adapter<RecyclerView.a0> {
    private Context i;
    private c j;
    private List<com.yy.hiyo.tools.revenue.calculator.rank.a> k;

    class a extends RecyclerView.a0 {
        final /* synthetic */ h b;

        public a(h r1, View r2) {
            this.b = r1;
            super(r2);
        }
    }

    class b extends RecyclerView.a0 {
        private CircleImageView b;
        private YYImageView c;
        private YYImageView d;
        private YYTextView f;
        private YYTextView g;
        private YYTextView h;
        private YYTextView i;
        private com.yy.hiyo.tools.revenue.calculator.rank.a j;
        private int[] k;
        final /* synthetic */ h l;

        class a implements View.OnClickListener {
            final /* synthetic */ h a;
            final /* synthetic */ b b;

            a(b r1, h r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                if (h.r(this.b.l) != null) goto L5;
                return;
            L5:
                if (b.s(this.b) == null) goto L9;
                h.r(this.b.l).Ad(b.s(this.b).f());
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.rank.h$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC2369b implements View.OnClickListener {
            final /* synthetic */ h a;
            final /* synthetic */ b b;

            ViewOnClickListenerC2369b(b r1, h r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                if (h.r(this.b.l) == null) goto L6;
                h.r(this.b.l).a3((com.yy.hiyo.tools.revenue.calculator.rank.a) h.s(this.b.l).get(this.b.getAdapterPosition()));
                return;
            }
        }

        b(h r3, View r4) {
            this.l = r3;
            super(r4);
            this.k = new int[]{R.drawable.calculator_rank_1, R.drawable.calculator_rank_2, R.drawable.calculator_rank_3};
            this.b = (CircleImageView) r4.findViewById(R.id.iv_head);
            this.c = (YYImageView) r4.findViewById(R.id.iv_ranking);
            this.d = (YYImageView) r4.findViewById(R.id.iv_value);
            this.f = (YYTextView) r4.findViewById(R.id.tv_name);
            this.g = (YYTextView) r4.findViewById(R.id.tv_value);
            this.h = (YYTextView) r4.findViewById(R.id.tv_ranking);
            YYTextView r0 = (YYTextView) r4.findViewById(R.id.tv_join);
            this.i = r0;
            r0.setOnClickListener(new a(this, r3));
            r4.setOnClickListener(new ViewOnClickListenerC2369b(this, r3));
        }

        static /* synthetic */ com.yy.hiyo.tools.revenue.calculator.rank.a s(b r0) {
            return r0.j;
        }

        public void t(com.yy.hiyo.tools.revenue.calculator.rank.a r9, int r10) {
            this.j = r9;
            if (r9.d() <= 0) goto L8;
            int r0 = r9.d();
            int[] r3 = this.k;
            if (r0 > r3.length) goto L8;
            this.c.setImageResource(r3[r9.d() - 1]);
            this.c.setVisibility(0);
            this.h.setVisibility(8);
        L10:
            String r11 = r9.e();
            String r1 = r9.a();
            if (TextUtils.isEmpty(r11) == false) goto L13;
        L14:
            UserInfoKS r12 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9.f());
            String r2 = r12.nick;
            r1 = r12.avatar;
            r11 = r2;
        L15:
            this.f.setText(r11);
            YYTextView r13 = this.g;
            FontUtils.FontType r4 = FontUtils.FontType.DINMittelschriftAlternate;
            r13.setTypeface(FontUtils.b(r4));
            this.g.setText(String.valueOf(r9.c()));
            this.h.setTypeface(FontUtils.b(r4));
            com.yy.base.imageloader.g.Q(this.b, r1 + x1.s(75));
            return;
        L13:
            if (TextUtils.isEmpty(r1) == false) goto L15;
        L8:
            if (r9.b() != 2) goto L10;
            this.c.setVisibility(8);
            this.h.setVisibility(0);
            this.h.setText(String.valueOf(r10 + 1));
            goto L10
        }
    }

    public h(Context r2) {
        this.k = new ArrayList();
        this.i = r2;
    }

    static /* synthetic */ c r(h r0) {
        return r0.j;
    }

    static /* synthetic */ List s(h r0) {
        return r0.k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.k.size() < 100) goto L6;
        return 101;
    L6:
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (100 != r2) goto L5;
        return 1;
    L5:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r2, int r3) {
        if (getItemViewType(r3) == 0) goto L5;
        return;
    L5:
        if (this.k.size() <= r3) goto L9;
        b r4 = (b) r2;
        r4.t(this.k.get(r3), r3);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r4, int r5) {
        if (r5 != 1) goto L6;
        return new a(this, LayoutInflater.from(this.i).inflate(R.layout.footer_calculator_rank_channel, r4, false));
    L6:
        return new b(this, LayoutInflater.from(this.i).inflate(R.layout.item_calculator_rank_channel, r4, false));
    }

    public void setData(List<com.yy.hiyo.tools.revenue.calculator.rank.a> r2) {
        this.k.clear();
        this.k.addAll(r2);
        notifyDataSetChanged();
    }

    public void t(c r1) {
        this.j = r1;
    }
}
