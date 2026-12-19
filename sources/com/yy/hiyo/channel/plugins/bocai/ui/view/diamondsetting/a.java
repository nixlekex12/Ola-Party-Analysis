package com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends RecyclerView.Adapter<b> {
    private List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> i;
    private List<Boolean> j;
    private int k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1558a implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ b b;
        final /* synthetic */ a c;

        ViewOnClickListenerC1558a(a r1, int r2, b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            int r5 = a.r(this.c).size();
            int r0 = 0;
        L3:
            if (r0 >= r5) goto L5;
            a.s(this.c).set(r0, Boolean.FALSE);
            r0 = r0 + 1;
            goto L3
        L5:
            a.s(this.c).set(this.a, Boolean.TRUE);
            this.b.c.setBackgroundResource(R.drawable.shape_1affffff_4dp_press);
            this.c.notifyDataSetChanged();
            a.t(this.c, this.a);
            d1.w("key_wealth_config_select", this.a);
        }
    }

    public class b extends RecyclerView.a0 {
        TextView b;
        FrameLayout c;
        final /* synthetic */ a d;

        public b(a r1, View r2) {
            this.d = r1;
            super(r2);
            this.b = (TextView) r2.findViewById(R.id.tv_diamond);
            this.c = (FrameLayout) r2.findViewById(R.id.fl_diamond);
        }
    }

    public a(List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> r3) {
        ArrayList r0 = new ArrayList();
        this.i = r0;
        this.k = 0;
        r0.clear();
        this.i.addAll(r3);
        this.j = new ArrayList();
    }

    static /* synthetic */ List r(a r0) {
        return r0.i;
    }

    static /* synthetic */ List s(a r0) {
        return r0.j;
    }

    static /* synthetic */ int t(a r0, int r1) {
        r0.k = r1;
        return r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        w((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return x(r1, r2);
    }

    public com.yy.hiyo.channel.plugins.bocai.data.bean.d u(int r3) {
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> r0 = this.i;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.size() > r3) goto L9;
        return null;
    L9:
        return this.i.get(r3);
    }

    public int v() {
        return this.k;
    }

    public void w(@NonNull b r6, int r7) {
        com.yy.hiyo.channel.plugins.bocai.data.bean.d r0 = this.i.get(r7);
        if (r0 == null) goto L11;
        Drawable r1 = x0.e(R.drawable.icon_diamond_36);
        r1.setBounds(0, 0, w0.d(18.0f), w0.d(18.0f));
        r6.b.setCompoundDrawables(null, null, r1, null);
        r6.b.setText(r0.d() + "");
        r6.b.setCompoundDrawablePadding(w0.d(5.0f));
        FontUtils.d(r6.b, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        r6.c.setBackgroundResource(R.drawable.shape_1affffff_4dp);
        if (this.j.size() > r7) goto L7;
    L9:
        r6.c.setOnClickListener(new ViewOnClickListenerC1558a(this, r7, r6));
        return;
    L7:
        if (this.j.get(r7).booleanValue() == false) goto L9;
        r6.c.setBackgroundResource(R.drawable.shape_1affffff_4dp_press);
        goto L9
    }

    @NonNull
    public b x(@NonNull ViewGroup r3, int r4) {
        return new b(this, LayoutInflater.from(r3.getContext()).inflate(R.layout.item_diamond_setting_channel, r3, false));
    }

    public void y(int r4) {
        this.k = r4;
        int r5 = this.i.size();
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L9;
        if (r0 != this.k) goto L7;
        List<Boolean> r1 = this.j;
        Boolean r2 = Boolean.TRUE;
    L8:
        r1.add(r2);
        r0 = r0 + 1;
        goto L3
    L7:
        r1 = this.j;
        r2 = Boolean.FALSE;
        goto L8
    }
}
