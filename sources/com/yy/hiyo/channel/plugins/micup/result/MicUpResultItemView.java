package com.yy.hiyo.channel.plugins.micup.result;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpResultItemView extends YYConstraintLayout {
    private YYTextView d;
    private RecycleImageView f;
    private CircleImageView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private View k;

    public MicUpResultItemView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r3(r1);
    }

    public MicUpResultItemView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3(r1);
    }

    private void r3(Context r5) {
        View r6 = LayoutInflater.from(r5).inflate(R.layout.item_mic_up_result_rank_channel, this);
        this.d = (YYTextView) r6.findViewById(R.id.tv_rank);
        this.f = (RecycleImageView) r6.findViewById(R.id.iv_crown);
        this.g = (CircleImageView) r6.findViewById(R.id.iv_avatar);
        YYTextView r0 = (YYTextView) r6.findViewById(R.id.tv_user_name);
        this.h = r0;
        r0.setTextColor(x0.b(R.color.white));
        YYTextView r1 = (YYTextView) r6.findViewById(R.id.tv_mic_num);
        this.i = r1;
        r1.setTextColor(x0.b(R.color.white));
        ((YYTextView) r6.findViewById(R.id.tv_mic_num_tip)).setTextColor(x0.b(R.color.live_common_color_9_transparent_50));
        YYTextView r2 = (YYTextView) r6.findViewById(R.id.tv_score);
        this.j = r2;
        r2.setTextColor(x0.b(R.color.white));
        ((YYTextView) r6.findViewById(R.id.tv_score_tip)).setTextColor(x0.b(R.color.live_common_color_9_transparent_50));
        r6.findViewById(R.id.line).setBackgroundColor(x0.b(R.color.live_common_color_9_transparent_50));
        View r7 = r6.findViewById(R.id.view_divider);
        this.k = r7;
        r7.setBackgroundColor(x0.b(R.color.color_1aebebeb));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @UiThread
    public void s3() {
        View r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @UiThread
    public void t3(@NonNull com.yy.hiyo.channel.plugins.micup.bean.d r4) {
        int r0 = r4.b;
        this.d.setText(String.valueOf(r0));
        if (r0 != 1) goto L7;
        this.d.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_first));
        this.f.setVisibility(0);
        RecycleImageView r1 = this.f;
        int r2 = R.drawable.icon_mic_up_result_rank_first_crown;
    L5:
        r1.setBackgroundDrawable(x0.e(r2));
    L13:
        com.yy.base.imageloader.g.S(this.g, r4.c, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
        this.h.setText(r4.d);
        this.i.setText(String.valueOf(r4.e));
        this.j.setText(String.valueOf(r4.f));
        return;
    L7:
        if (r0 != 2) goto L10;
        this.d.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_second));
        this.f.setVisibility(0);
        r1 = this.f;
        r2 = R.drawable.icon_mic_up_result_rank_second_crown;
        goto L5
    L10:
        if (r0 != 3) goto L12;
        this.d.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_third));
        this.f.setVisibility(0);
        r1 = this.f;
        r2 = R.drawable.icon_mic_up_result_rank_third_crown;
        goto L5
    L12:
        this.f.setVisibility(8);
        this.d.setBackgroundDrawable(x0.e(R.drawable.icon_mic_up_result_rank_normal));
        goto L13
    }
}
