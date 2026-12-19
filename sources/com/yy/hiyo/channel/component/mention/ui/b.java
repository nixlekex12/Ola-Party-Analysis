package com.yy.hiyo.channel.component.mention.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends RecyclerView.Adapter<c> {
    private List<com.yy.hiyo.channel.component.mention.bean.a> i;
    private InterfaceC1323b j;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.channel.component.mention.bean.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.channel.component.mention.bean.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            if (b.r(this.b) == null) goto L6;
            b.r(this.b).a(this.a.d(), this.a.g(), this.a.h(), this.a.e());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.mention.ui.b$b, reason: collision with other inner class name */
    public interface InterfaceC1323b {
        void a(String r1, long r2, boolean r4, String r5);
    }

    static class c extends RecyclerView.a0 {
        CircleImageView b;
        TextView c;
        RecycleImageView d;
        LinearLayout f;

        public c(@NonNull View r2) {
            super(r2);
            this.b = (CircleImageView) r2.findViewById(R.id.avatar);
            this.c = (TextView) r2.findViewById(R.id.nick_name);
            this.d = (RecycleImageView) r2.findViewById(R.id.iv_role);
            this.f = (LinearLayout) r2.findViewById(R.id.ll_mention_list);
        }
    }

    public b() {
        this.i = new ArrayList();
    }

    static /* synthetic */ InterfaceC1323b r(b r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull c r4, int r5) {
        com.yy.hiyo.channel.component.mention.bean.a r6 = this.i.get(r5);
        r4.c.setText(r6.d());
        g.R(r4.b, r6.c(), R.drawable.icon_avatar_default_male);
        if (15 != r6.f()) goto L7;
        r4.d.setVisibility(0);
        RecycleImageView r0 = r4.d;
        int r1 = R.drawable.icon_group_host;
    L5:
        r0.setImageResource(r1);
    L13:
        r4.f.setOnClickListener(new a(this, r6));
        return;
    L7:
        if (10 != r6.f()) goto L10;
        r4.d.setVisibility(0);
        r0 = r4.d;
        r1 = R.drawable.icon_group_administrator;
        goto L5
    L10:
        if (5 != r6.f()) goto L12;
        r4.d.setVisibility(0);
        r0 = r4.d;
        r1 = R.drawable.icon_group_member;
        goto L5
    L12:
        r4.d.setVisibility(8);
        goto L13
    }

    public void setData(List<com.yy.hiyo.channel.component.mention.bean.a> r2) {
        if (r2 != null) goto L4;
    L6:
        notifyDataSetChanged();
        return;
    L4:
        if (r2.size() <= 0) goto L6;
        this.i.clear();
        this.i.addAll(r2);
        goto L6
    }

    @NonNull
    public c t(@NonNull ViewGroup r2, int r3) {
        return new c(View.inflate(r2.getContext(), R.layout.item_mention_list, null));
    }

    public void u(InterfaceC1323b r1) {
        this.j = r1;
    }
}
