package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f extends PagerAdapter {
    private List<com.yy.hiyo.channel.cbase.model.bean.b> h;

    public f() {
        this.h = new ArrayList();
    }

    public void b(List<com.yy.hiyo.channel.cbase.model.bean.b> r2) {
        this.h.clear();
        if (r2 == null) goto L5;
        this.h.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        if ((r3 instanceof View) == false) goto L6;
        r1.removeView((View) r3);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r6, int r7) {
        View r0 = LayoutInflater.from(r6.getContext()).inflate(R.layout.view_game_rule_card_channel, r6, false);
        if (r7 >= 0) goto L5;
    L7:
        r6.addView(r0);
        return r0;
    L5:
        if (r7 >= this.h.size()) goto L7;
        com.yy.hiyo.channel.cbase.model.bean.b r8 = this.h.get(r7);
        RecycleImageView r1 = (RecycleImageView) r0.findViewById(R.id.iv_rule_img);
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_rule_tips_title);
        YYTextView r3 = (YYTextView) r0.findViewById(R.id.tv_rule_tips);
        g.Q(r1, r8.a());
        r3.setText(r8.c());
        r2.setText(r8.d());
        goto L7
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
