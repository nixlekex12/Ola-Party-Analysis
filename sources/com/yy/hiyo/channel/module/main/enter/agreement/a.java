package com.yy.hiyo.channel.module.main.enter.agreement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends RecyclerView.Adapter<C1411a> {
    private Context i;
    private List<String> j;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.agreement.a$a, reason: collision with other inner class name */
    class C1411a extends RecyclerView.a0 {
        private YYTextView b;
        final /* synthetic */ a c;

        public C1411a(a r1, View r2) {
            this.c = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_content);
        }

        static /* synthetic */ YYTextView s(C1411a r0) {
            return r0.b;
        }
    }

    public a(Context r1, List<String> r2) {
        this.i = r1;
        this.j = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((C1411a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull C1411a r2, int r3) {
        C1411a.s(r2).setText(this.j.get(r3));
    }

    @NonNull
    public C1411a s(@NonNull ViewGroup r4, int r5) {
        return new C1411a(this, LayoutInflater.from(this.i).inflate(R.layout.item_agreement_channel, r4, false));
    }
}
