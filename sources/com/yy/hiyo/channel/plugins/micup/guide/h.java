package com.yy.hiyo.channel.plugins.micup.guide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class h extends PagerAdapter {
    private List<com.yy.hiyo.channel.cbase.model.bean.b> h;

    public h() {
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
    public Object instantiateItem(@NonNull ViewGroup r5, int r6) {
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.view_mic_up_rule_card_channel, r5, false);
        if (r6 >= 0) goto L5;
    L7:
        r5.addView(r0);
        return r0;
    L5:
        if (r6 >= this.h.size()) goto L7;
        com.yy.hiyo.channel.cbase.model.bean.b r7 = this.h.get(r6);
        YYImageView r1 = (YYImageView) r0.findViewById(R.id.iv_rule_img);
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_rule_tips);
        r1.setBackgroundResource(r7.b());
        r2.setText(r7.c());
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
