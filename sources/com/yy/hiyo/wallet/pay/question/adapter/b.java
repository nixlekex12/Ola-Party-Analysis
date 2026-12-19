package com.yy.hiyo.wallet.pay.question.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<C2495b> {
    private List<com.yy.hiyo.wallet.pay.question.bean.a> i;
    private Context j;
    private com.yy.hiyo.wallet.pay.question.adapter.a k;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.wallet.pay.question.bean.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.wallet.pay.question.bean.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            b.r(this.b).a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.question.adapter.b$b, reason: collision with other inner class name */
    public class C2495b extends RecyclerView.a0 {
        YYTextView b;
        final /* synthetic */ b c;

        public C2495b(b r1, View r2) {
            this.c = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.question_tv);
        }
    }

    public b(Context r1) {
        this.j = r1;
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.question.adapter.a r(b r0) {
        return r0.k;
    }

    private String s(com.yy.hiyo.wallet.pay.question.bean.a r3) {
        if (r3.a() != 0) goto L8;
        int r4 = R.string.short_tips_sim_card;
    L6:
        return x0.k(r4);
    L8:
        if (r3.a() != 6) goto L11;
        r4 = R.string.title_help_center;
        goto L6
    L11:
        if (r3.a() != 2) goto L14;
        r4 = R.string.short_tips_other_problems;
        goto L6
    L14:
        if (r3.a() != 5) goto L17;
        r4 = R.string.short_tips_credit;
        goto L6
    L17:
        if (r3.a() != 1) goto L19;
        r4 = R.string.short_tip_no_payment_method;
        goto L6
    L19:
        return "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.yy.hiyo.wallet.pay.question.bean.a> r0 = this.i;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((C2495b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void t(@NonNull C2495b r3, int r4) {
        List<com.yy.hiyo.wallet.pay.question.bean.a> r0 = this.i;
        if (r0 == null) goto L9;
        com.yy.hiyo.wallet.pay.question.bean.a r5 = r0.get(r4);
        if (r5 == null) goto L7;
        r3.b.setText(s(r5));
    L7:
        r3.b.setOnClickListener(new a(this, r5));
        return;
    }

    @NonNull
    public C2495b u(@NonNull ViewGroup r2, int r3) {
        return new C2495b(this, View.inflate(this.j, R.layout.layout_question_item, null));
    }

    public void v(List<com.yy.hiyo.wallet.pay.question.bean.a> r1) {
        this.i = r1;
        notifyDataSetChanged();
    }

    public void w(com.yy.hiyo.wallet.pay.question.adapter.a r1) {
        this.k = r1;
    }
}
