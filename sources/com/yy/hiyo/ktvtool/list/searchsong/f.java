package com.yy.hiyo.ktvtool.list.searchsong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f extends RecyclerView.Adapter<b> {
    private Context i;
    private List<String> j;
    private c k;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ f b;

        a(f r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (f.r(this.b) == null) goto L6;
            f.r(this.b).n((String) f.s(this.b).get(this.a));
            return;
        }
    }

    public class b extends RecyclerView.a0 {
        public YYTextView b;
        final /* synthetic */ f c;

        public b(f r1, View r2) {
            this.c = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_item_view);
        }
    }

    public interface c {
        void n(String r1);
    }

    public f(Context r2) {
        this.i = r2;
        this.j = new ArrayList(10);
    }

    static /* synthetic */ c r(f r0) {
        return r0.k;
    }

    static /* synthetic */ List s(f r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void setData(List<String> r2) {
        this.j.clear();
        if (r.f(r2) == true) goto L5;
        this.j.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public void t(@NonNull b r4, int r5) {
        String r0 = this.j.get(r5);
        r4.b.setText(this.j.get(r5));
        ViewGroup.LayoutParams r1 = r4.b.getLayoutParams();
        if ((r1 instanceof FlexboxLayoutManager.LayoutParams) == false) goto L5;
        FlexboxLayoutManager.LayoutParams r2 = (FlexboxLayoutManager.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r2).leftMargin = w0.d(10.0f);
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = w0.d(10.0f);
    L5:
        r4.b.setOnClickListener(new a(this, r5));
    }

    @NonNull
    public b u(@NonNull ViewGroup r3, int r4) {
        return new b(this, LayoutInflater.from(this.i).inflate(R.layout.item_search_history_channel, r3, false));
    }

    public void v(c r1) {
        this.k = r1;
    }
}
