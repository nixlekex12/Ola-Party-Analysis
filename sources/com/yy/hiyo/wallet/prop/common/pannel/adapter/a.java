package com.yy.hiyo.wallet.prop.common.pannel.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends RecyclerView.Adapter<b> {
    private List<GiftItemInfo.Number> i;
    private c j;
    private String k;
    private int l;
    private int m;
    private int n;
    private int o;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.adapter.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2505a implements View.OnClickListener {
        final /* synthetic */ GiftItemInfo.Number a;
        final /* synthetic */ a b;

        ViewOnClickListenerC2505a(a r1, GiftItemInfo.Number r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.r(this.b) == null) goto L6;
            a.r(this.b).a(this.a);
            return;
        }
    }

    public class b extends RecyclerView.a0 {
        public YYTextView b;
        final /* synthetic */ a c;

        public b(a r1, View r2) {
            this.c = r1;
            super(r2);
            YYTextView r3 = (YYTextView) r2.findViewById(R.id.tv_gift_amount);
            this.b = r3;
            k.H(r3);
        }
    }

    public interface c {
        void a(GiftItemInfo.Number r1);
    }

    public a() {
        this.l = -1;
        this.m = 14;
        this.n = w0.d(100.0f);
        this.o = w0.d(38.0f);
        this.i = new ArrayList();
    }

    static /* synthetic */ c r(a r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.i) == false) goto L5;
        return 0;
    L5:
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull b r4, int r5) {
        GiftItemInfo.Number r6 = this.i.get(r5);
        if (r6 == null) goto L9;
        ViewGroup.LayoutParams r0 = r4.itemView.getLayoutParams();
        r0.width = this.n;
        r0.height = this.o;
        r4.b.setTextSize(2, this.m);
        r4.b.setText(r6.getNumber() + "");
        r4.b.setTextColor(this.l);
        if (p1.k(this.k, String.valueOf(r6.getNumber())) == false) goto L7;
        r4.b.setTextColor(-15867);
    L7:
        r4.b.setOnClickListener(new ViewOnClickListenerC2505a(this, r6));
        return;
    }

    public void setData(List<GiftItemInfo.Number> r2) {
        this.i.clear();
        if (r.f(r2) == true) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    @NonNull
    public b t(@NonNull ViewGroup r3, int r4) {
        return new b(this, LayoutInflater.from(r3.getContext()).inflate(R.layout.item_gift_amount, r3, false));
    }

    public void u(c r1) {
        this.j = r1;
    }

    public void v(String r1) {
        this.k = r1;
    }

    public void w(int r1, int r2, int r3, int r4) {
        this.l = r1;
        this.m = r2;
        this.n = r3;
        this.o = r4;
    }
}
