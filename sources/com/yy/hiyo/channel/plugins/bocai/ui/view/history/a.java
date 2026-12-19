package com.yy.hiyo.channel.plugins.bocai.ui.view.history;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.weight.e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends RecyclerView.Adapter<C1561a> {
    private List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> i;
    private Context j;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.history.a$a, reason: collision with other inner class name */
    public class C1561a extends RecyclerView.a0 {
        TextView b;
        TextView c;
        LinearLayout d;
        final /* synthetic */ a f;

        public C1561a(a r1, View r2) {
            this.f = r1;
            super(r2);
            this.b = (TextView) r2.findViewById(R.id.tv_wealth_history_diamond);
            this.c = (TextView) r2.findViewById(R.id.tv_wealth_history_time);
            this.d = (LinearLayout) r2.findViewById(R.id.ll_wealth_content);
        }
    }

    public a(Context r1, List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2) {
        this.i = r2;
        this.j = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((C1561a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void r(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r3) {
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r0 = this.i;
        if (r0 == null) goto L5;
        r0.addAll(r3);
    L5:
        com.yy.base.featurelog.d.b("FTWealth", "addData, size:%s", new Object[]{Integer.valueOf(this.i.size())});
        notifyDataSetChanged();
    }

    public void s(@NonNull C1561a r10, int r11) {
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.bocai.data.bean.b r12 = r0.get(r11);
        r10.b.setText(r12.d() + "");
        FontUtils.d(r10.b, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        r10.c.setText(s1.o(r12.c() * 1000, "%04d-%02d-%02d %02d:%02d"));
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r13 = r12.b();
        r10.d.removeAllViews();
        if (r13 == null) goto L11;
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r14 = r13.iterator();
    L9:
        if (r14.hasNext() == false) goto L13;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r1 = r14.next();
        YYLinearLayout r2 = new YYLinearLayout(this.j);
        r2.setOrientation(1);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r3.topMargin = w0.d(11.0f);
        r3.leftMargin = w0.d(10.0f);
        e.e(r3);
        r2.setLayoutParams(r3);
        RecycleImageView r4 = new RecycleImageView(this.j);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(w0.d(28.0f), w0.d(28.0f));
        g.R(r4, r1.c(), R.drawable.default_history_gift);
        r4.setLayoutParams(r6);
        r2.addView(r4);
        YYTextView r5 = new YYTextView(this.j);
        r5.setText("x" + r1.b());
        FontUtils.d(r5, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        r5.setTextSize(10.0f);
        r5.setIncludeFontPadding(false);
        r5.setGravity(17);
        r5.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.topMargin = w0.d(3.0f);
        r7.gravity = 1;
        r5.setLayoutParams(r7);
        r2.addView(r5);
        r10.d.addView(r2);
        goto L9
    L13:
        return;
    }

    @NonNull
    public C1561a t(@NonNull ViewGroup r2, int r3) {
        return new C1561a(this, View.inflate(r2.getContext(), R.layout.layout_wealth_history_item_channel, null));
    }
}
