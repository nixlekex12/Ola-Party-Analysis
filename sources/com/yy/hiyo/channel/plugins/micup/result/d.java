package com.yy.hiyo.channel.plugins.micup.result;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends RecyclerView.Adapter<a> {
    private List<com.yy.hiyo.channel.plugins.micup.bean.d> i;

    static class a extends RecyclerView.a0 {
        YYTextView b;
        RecycleImageView c;
        CircleImageView d;
        YYTextView f;
        YYTextView g;
        YYTextView h;
        YYTextView i;
        YYTextView j;
        View k;

        a(View r5) {
            super(r5);
            this.b = (YYTextView) r5.findViewById(R.id.tv_rank);
            this.c = (RecycleImageView) r5.findViewById(R.id.iv_crown);
            this.d = (CircleImageView) r5.findViewById(R.id.iv_avatar);
            YYTextView r0 = (YYTextView) r5.findViewById(R.id.tv_user_name);
            this.f = r0;
            r0.setTextColor(x0.b(R.color.common_title_color));
            YYTextView r1 = (YYTextView) r5.findViewById(R.id.tv_mic_num);
            this.g = r1;
            r1.setTextColor(x0.b(R.color.common_title_color));
            YYTextView r2 = (YYTextView) r5.findViewById(R.id.tv_mic_num_tip);
            this.h = r2;
            r2.setTextColor(x0.b(R.color.color_979797));
            YYTextView r3 = (YYTextView) r5.findViewById(R.id.tv_score);
            this.i = r3;
            r3.setTextColor(x0.b(R.color.common_title_color));
            YYTextView r4 = (YYTextView) r5.findViewById(R.id.tv_score_tip);
            this.j = r4;
            r4.setTextColor(x0.b(R.color.color_979797));
            r5.findViewById(R.id.line).setBackgroundColor(x0.b(R.color.color_979797));
            View r6 = r5.findViewById(R.id.view_divider);
            this.k = r6;
            r6.setBackgroundColor(x0.b(R.color.color_ebebeb));
        }

        void s(@NonNull com.yy.hiyo.channel.plugins.micup.bean.d r5, boolean r6) {
            if (r6 == false) goto L5;
            this.k.setVisibility(8);
        L6:
            int r7 = r5.b;
            this.b.setText(String.valueOf(r7));
            if (r7 != 1) goto L11;
            this.b.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_first));
            this.c.setVisibility(0);
            RecycleImageView r8 = this.c;
            int r0 = R.drawable.icon_mic_up_result_rank_first_crown;
        L9:
            r8.setBackgroundDrawable(x0.e(r0));
        L17:
            com.yy.base.imageloader.g.S(this.d, r5.c, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
            this.f.setText(r5.d);
            this.g.setText(String.valueOf(r5.e));
            this.i.setText(String.valueOf(r5.f));
            return;
        L11:
            if (r7 != 2) goto L14;
            this.b.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_second));
            this.c.setVisibility(0);
            r8 = this.c;
            r0 = R.drawable.icon_mic_up_result_rank_second_crown;
            goto L9
        L14:
            if (r7 != 3) goto L16;
            this.b.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_third));
            this.c.setVisibility(0);
            r8 = this.c;
            r0 = R.drawable.icon_mic_up_result_rank_third_crown;
            goto L9
        L16:
            this.c.setVisibility(8);
            this.b.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_normal));
            goto L17
        L5:
            this.k.setVisibility(0);
            goto L6
        }
    }

    public d() {
        this.i = Collections.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.i) == false) goto L6;
        return 0;
    L6:
        return this.i.size();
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

    public void r(@NonNull a r4, int r5) {
        if (r.f(this.i) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.micup.bean.d r0 = this.i.get(r5);
        if (r0 != null) goto L8;
        return;
    L8:
        boolean r2 = true;
        if ((this.i.size() - 1) == r5) goto L12;
        r2 = false;
    L12:
        r4.s(r0, r2);
    }

    @NonNull
    public a s(@NonNull ViewGroup r3, int r4) {
        return new a(LayoutInflater.from(r3.getContext()).inflate(R.layout.item_mic_up_result_rank_channel, r3, false));
    }

    public void setData(@NonNull List<com.yy.hiyo.channel.plugins.micup.bean.d> r3) {
        androidx.recyclerview.widget.h.c(new f(this.i, r3), true).c(this);
        this.i = r3;
    }
}
